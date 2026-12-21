package com.colman.lostandfound

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

// TODO(Shira): placeholder so the Intent compiles. Replace on branch a2-add-and-edit.
class NewItemActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LostAndFoundTheme {
                PlaceholderScreen(R.string.new_item_title, onBack = { finish() })
            }
        }
    }
}
