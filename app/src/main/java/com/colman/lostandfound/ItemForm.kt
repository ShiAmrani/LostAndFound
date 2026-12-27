package com.colman.lostandfound

import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.colman.lostandfound.model.LostItem

/**
 * The form used by both New item and Edit item.
 * [item] is null for a new item; for Edit it fills the fields with the current values.
 * [isIdTaken] says if another item already has the typed id; then SAVE is disabled.
 * [onDelete] is null on New item, so the DELETE button is shown only on Edit.
 * The fields use rememberSaveable, so typed text survives rotation.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemFormScreen(
    @StringRes screenTitle: Int,
    item: LostItem?,
    isIdTaken: (String) -> Boolean,
    onCancel: () -> Unit,
    onSave: (title: String, id: String, phone: String, location: String, isReturned: Boolean) -> Unit,
    onDelete: (() -> Unit)? = null
) {
    var title by rememberSaveable { mutableStateOf(item?.title ?: "") }
    var id by rememberSaveable { mutableStateOf(item?.id ?: "") }
    var phone by rememberSaveable { mutableStateOf(item?.phone ?: "") }
    var location by rememberSaveable { mutableStateOf(item?.location ?: "") }
    var isReturned by rememberSaveable { mutableStateOf(item?.isReturned ?: false) }

    // An item without a title or an id would show an empty row in the list.
    val hasTitleAndId = title.isNotBlank() && id.isNotBlank()
    // Trimmed, because SAVE trims too: "A-101 " is the same id as "A-101".
    val idTaken = isIdTaken(id.trim())

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(screenTitle)) }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.ic_item_placeholder),
                contentDescription = stringResource(R.string.item_picture),
                modifier = Modifier
                    .size(120.dp)
                    .align(Alignment.CenterHorizontally)
            )
            FormField(R.string.label_title, title, { title = it })
            FormField(
                R.string.label_id,
                id,
                { id = it },
                error = if (idTaken) R.string.id_already_exists else null
            )
            FormField(R.string.label_phone, phone, { phone = it }, KeyboardType.Phone)
            FormField(R.string.label_location, location, { location = it })
            // The whole row is one checkbox, so tapping the label also changes it.
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .toggleable(value = isReturned, role = Role.Checkbox, onValueChange = { isReturned = it }),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(checked = isReturned, onCheckedChange = null)
                Text(stringResource(R.string.returned), modifier = Modifier.padding(start = 8.dp))
            }
            if (!hasTitleAndId) {
                Text(
                    stringResource(R.string.title_and_id_required),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            // One button per line, full width: three buttons side by side do not fit
            // a narrow phone with a large font.
            Button(
                onClick = { onSave(title.trim(), id.trim(), phone.trim(), location.trim(), isReturned) },
                enabled = hasTitleAndId && !idTaken,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.save))
            }
            OutlinedButton(onClick = onCancel, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.cancel))
            }
            if (onDelete != null) {
                Button(
                    onClick = onDelete,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    )
                ) {
                    Text(stringResource(R.string.delete))
                }
            }
        }
    }
}

@Composable
private fun FormField(
    @StringRes label: Int,
    value: String,
    onValueChange: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
    @StringRes error: Int? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(stringResource(label)) },
        isError = error != null,
        supportingText = error?.let { { Text(stringResource(it)) } },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = Modifier.fillMaxWidth()
    )
}
