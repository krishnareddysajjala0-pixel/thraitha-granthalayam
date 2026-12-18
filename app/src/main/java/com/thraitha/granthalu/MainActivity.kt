package com.thraitha.granthalu

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Color as AndroidColor
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.thraitha.granthalu.ui.MainScreen
import com.thraitha.granthalu.ui.MainViewModel
import com.thraitha.granthalu.ui.ThraithaTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()
    private var isDarkTheme by mutableStateOf(true)

    private val recordVoicePermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            viewModel.startVoiceInput()
        }
    }

    private val pickDocumentLauncher = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            viewModel.uploadBookUri(uri)
        }
    }

    private val notificationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { /* Optional for playback notification */ }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("thraitha_prefs", Context.MODE_PRIVATE)
        isDarkTheme = prefs.getBoolean("is_dark_theme", true)

        WindowCompat.setDecorFitsSystemWindows(window, true)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                this, Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            if (!granted) {
                notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }

        setContent {
            val fontId by viewModel.readerFontId.collectAsState()
            SideEffect {
                val bg = if (isDarkTheme) AndroidColor.parseColor("#0C0F22") else AndroidColor.parseColor("#F6F1EA")
                val top = if (isDarkTheme) AndroidColor.parseColor("#1E1944") else AndroidColor.parseColor("#FFF8EA")
                @Suppress("DEPRECATION")
                window.statusBarColor = top
                @Suppress("DEPRECATION")
                window.navigationBarColor = bg
                val ctrl = WindowInsetsControllerCompat(window, window.decorView)
                ctrl.isAppearanceLightStatusBars = !isDarkTheme
                ctrl.isAppearanceLightNavigationBars = !isDarkTheme
            }

            ThraithaTheme(darkTheme = isDarkTheme, fontId = fontId) {
                MainScreen(
                    vm = viewModel,
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = {
                        isDarkTheme = !isDarkTheme
                        prefs.edit().putBoolean("is_dark_theme", isDarkTheme).apply()
                    },
                    onRequestAudioAndStartVoice = {
                        val hasAudio = ContextCompat.checkSelfPermission(
                            this, Manifest.permission.RECORD_AUDIO
                        ) == PackageManager.PERMISSION_GRANTED
                        if (hasAudio) {
                            viewModel.startVoiceInput()
                        } else {
                            recordVoicePermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    },
                    onPickUploadFile = {
                        pickDocumentLauncher.launch(arrayOf("application/pdf", "text/plain"))
                    },
                    onBackToMusic = null
                )
            }
        }
    }
}
