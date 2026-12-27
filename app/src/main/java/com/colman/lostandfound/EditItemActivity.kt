package com.colman.lostandfound

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.colman.lostandfound.model.EXTRA_ITEM_INTERNAL_ID
import com.colman.lostandfound.model.ItemRepository
import com.colman.lostandfound.model.LostItem
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

class EditItemActivity : ComponentActivity() {

    private var internalId = -1L
    private var item by mutableStateOf<LostItem?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        internalId = intent.getLongExtra(EXTRA_ITEM_INTERNAL_ID, -1L)
        setContent {
            LostAndFoundTheme {
                // item is null only for a moment before onResume finishes the screen.
                // The form copies the item into its fields once, so re-reading it in
                // onResume does not erase what the user already typed.
                item?.let { current ->
                    ItemFormScreen(
                        screenTitle = R.string.edit_item_title,
                        item = current,
                        isIdTaken = { id -> ItemRepository.isIdTaken(id, exceptInternalId = internalId) },
                        onCancel = { finish() },
                        onSave = { title, id, phone, location, isReturned ->
                            // Update by the internal key, so a new visible id
                            // changes the same item: no duplicate, no lost item.
                            ItemRepository.update(internalId, title, id, phone, location, isReturned)
                            finish()
                        },
                        onDelete = {
                            ItemRepository.delete(internalId)
                            // Details sees in onResume that the item is gone and finishes
                            // too, so we land back on the list.
                            finish()
                        }
                    )
                }
            }
        }
    }

    // The item may have been deleted while we were away.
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
