package com.colman.lostandfound

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

// TODO(Shira): delete this file once NewItemActivity and EditItemActivity are real screens.
@Composable
fun PlaceholderScreen(@StringRes title: Int, onBack: () -> Unit) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(stringResource(title), style = MaterialTheme.typography.headlineSmall)
            Text(stringResource(R.string.todo_screen))
            Button(onClick = onBack) { Text(stringResource(R.string.back)) }
        }
    }
}
