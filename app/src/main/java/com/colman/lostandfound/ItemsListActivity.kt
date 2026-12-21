package com.colman.lostandfound

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.colman.lostandfound.ui.theme.LostAndFoundTheme

class ItemsListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LostAndFoundTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Text(stringResource(R.string.app_name))
                }
            }
        }
    }
}
