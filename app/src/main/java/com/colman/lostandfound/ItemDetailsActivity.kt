package com.colman.lostandfound

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.colman.lostandfound.model.EXTRA_ITEM_INTERNAL_ID
import com.colman.lostandfound.model.ItemRepository
import com.colman.lostandfound.model.LostItem
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

class ItemDetailsActivity : ComponentActivity() {

    private var internalId = -1L
    private var item by mutableStateOf<LostItem?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        internalId = intent.getLongExtra(EXTRA_ITEM_INTERNAL_ID, -1L)
        setContent {
            LostAndFoundTheme {
                // item is null only for a moment before onResume finishes the screen.
                item?.let { current ->
                    ItemDetailsScreen(
                        item = current,
                        onEdit = {
                            val intent = Intent(this, EditItemActivity::class.java)
                            intent.putExtra(EXTRA_ITEM_INTERNAL_ID, current.internalId)
                            startActivity(intent)
                        }
                    )
                }
            }
        }
    }

    // Re-read on every return: the item may have been edited or deleted.
    override fun onResume() {
        super.onResume()
        val found = ItemRepository.getByInternalId(internalId)
        if (found == null) {
            finish()
        } else {
            item = found
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemDetailsScreen(item: LostItem, onEdit: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.details_title)) }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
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
            DetailLine(stringResource(R.string.label_title), item.title)
            DetailLine(stringResource(R.string.label_id), item.id)
            DetailLine(stringResource(R.string.label_phone), item.phone)
            DetailLine(stringResource(R.string.label_location), item.location)
            DetailLine(
                stringResource(R.string.label_status),
                stringResource(if (item.isReturned) R.string.status_returned else R.string.status_not_returned)
            )
            Button(onClick = onEdit, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.edit))
            }
        }
    }
}

@Composable
fun DetailLine(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium)
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}
