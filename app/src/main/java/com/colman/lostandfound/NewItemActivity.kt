package com.colman.lostandfound

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.colman.lostandfound.model.ItemRepository
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

class NewItemActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LostAndFoundTheme {
                ItemFormScreen(
                    screenTitle = R.string.new_item_title,
                    item = null,
                    isIdTaken = { id -> ItemRepository.isIdTaken(id) },
                    onCancel = { finish() },
                    onSave = { title, id, phone, location, isReturned ->
                        ItemRepository.add(title, id, phone, location, isReturned)
                        // The list re-reads the repository in onResume, so the new item shows.
                        finish()
                    }
                )
            }
        }
    }
}
