package com.example.myextension

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.rechord.extension.ExtensionHost
import com.rechord.extension.RechordExtension
import com.rechord.extension.UiSlot

/** Adds a line of text to the top of Home. */
class MyExtension : RechordExtension {
    override fun onLoad(host: ExtensionHost) {
        host.ui.wrap(UiSlot.HOME_TOP) {
            Original()
            Text(
                text = stringResource(R.string.greeting),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 14.dp),
            )
        }
    }
}
