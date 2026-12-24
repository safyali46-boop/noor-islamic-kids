package com.noor.islamicforkids

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.noor.islamicforkids.data.ProgressStore
import com.noor.islamicforkids.ui.NoorApp
import com.noor.islamicforkids.ui.theme.NoorIslamicKidsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val store = ProgressStore(applicationContext)

        setContent {
            NoorIslamicKidsTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    NoorApp(store = store)
                }
            }
        }
    }
}
