package com.colman.lostandfound

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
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

class ItemsListActivity : ComponentActivity() {

    // Compose state: when we assign a new list, the screen redraws.
    private var items by mutableStateOf(listOf<LostItem>())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LostAndFoundTheme {
                ItemsListScreen(
                    items = items,
                    onToggle = { item ->
                        ItemRepository.toggleReturned(item.internalId)
                        items = ItemRepository.getAll()
                    },
                    onOpen = { item ->
                        val intent = Intent(this, ItemDetailsActivity::class.java)
                        intent.putExtra(EXTRA_ITEM_INTERNAL_ID, item.internalId)
                        startActivity(intent)
                    },
                    onAdd = { startActivity(Intent(this, NewItemActivity::class.java)) }
                )
            }
        }
    }

    // Runs every time we come back from another screen, so new/edited/deleted items show.
    override fun onResume() {
        super.onResume()
        items = ItemRepository.getAll()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemsListScreen(
    items: List<LostItem>,
    onToggle: (LostItem) -> Unit,
    onOpen: (LostItem) -> Unit,
    onAdd: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.app_name)) }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onAdd) {
                Icon(
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = stringResource(R.string.add_item)
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            items(items, key = { it.internalId }) { item ->
                ItemRow(item = item, onToggle = { onToggle(item) }, onClick = { onOpen(item) })
            }
        }
    }
}

@Composable
fun ItemRow(item: LostItem, onToggle: () -> Unit, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(R.drawable.ic_item_placeholder),
            contentDescription = stringResource(R.string.item_picture),
            modifier = Modifier.size(48.dp)
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp)
        ) {
            Text(item.title, style = MaterialTheme.typography.titleMedium)
            Text(
                stringResource(R.string.item_id, item.id),
                style = MaterialTheme.typography.bodyMedium
            )
        }
        Checkbox(checked = item.isReturned, onCheckedChange = { onToggle() })
    }
}
