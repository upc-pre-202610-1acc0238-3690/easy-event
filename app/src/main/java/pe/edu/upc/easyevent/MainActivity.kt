package pe.edu.upc.easyevent

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import dagger.hilt.android.AndroidEntryPoint
import pe.edu.upc.easyevent.core.ui.theme.EasyEventTheme
import pe.edu.upc.easyevent.features.home.presentation.HomeView

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EasyEventTheme {
                Scaffold { paddingValues ->
                    HomeView(viewModel(), Modifier.padding(paddingValues))
                }

            }
        }
    }
}

