package com.colman.lostandfound

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

// TODO(Shira): placeholder so the Intent compiles. Replace on branch a2-add-and-edit.
// Read the item with intent.getLongExtra(EXTRA_ITEM_INTERNAL_ID, -1L).
class EditItemActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LostAndFoundTheme {
                PlaceholderScreen(R.string.edit_item_title, onBack = { finish() })
            }
        }
    }
}
