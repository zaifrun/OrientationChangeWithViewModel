package com.example.orientationchangewithviewmodel

import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.orientationchangewithviewmodel.ui.theme.OrientationChangeWithViewModelTheme
import kotlin.getValue

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate called")

        enableEdgeToEdge()
        setContent {
            OrientationChangeWithViewModelTheme {
                val configuration = LocalConfiguration.current
                val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT


                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    if (isPortrait) {
                        PortraitLayout(innerPadding,viewModel)
                    }
                    else {
                        LandScapeLayout(innerPadding,viewModel)
                    }
                }

            }
        }
    }

    companion object {
        private const val TAG = "OrientationChangeNoViewModel"
    }

}

@Composable
fun PortraitLayout(paddingValues: PaddingValues,viewModel: MainViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

   // var counter by remember { mutableStateOf(0) }
    Column(modifier = Modifier.fillMaxSize().padding(paddingValues))
    {
        Button(
            onClick =
                {
                    viewModel.incrementCounter()
                }, Modifier.padding(all= 5.dp)
        ) {
            Text(text = stringResource(R.string.incCounter))
        }

        Text(modifier = Modifier.padding(all = 5.dp), text = stringResource(R.string.counterValue, uiState.counter))

    }
}


@Composable
fun LandScapeLayout(paddingValues: PaddingValues,viewModel : MainViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var counter by remember { mutableStateOf(0) }
    Column(Modifier.fillMaxSize().padding(paddingValues))
    {
        Row(verticalAlignment = Alignment.CenterVertically )
        {
            Button(
                onClick =
                    {
                        viewModel.incrementCounter()
                    }, Modifier.padding(all = 5.dp)
            ) {
                Text(text = stringResource(R.string.incCounter))
            }

            Text(text = stringResource(R.string.counterValue, uiState.counter))
        }
    }
}