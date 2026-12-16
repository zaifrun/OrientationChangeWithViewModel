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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.orientationchangewithviewmodel.ui.theme.OrientationChangeWithViewModelTheme
import kotlinx.coroutines.flow.StateFlow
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
                        PortraitLayout(innerPadding, viewModel)


                    } else {
                       // LandScapeLayout(innerPadding, viewModel)
                        LandScapeLayoutStateHoisting (innerPadding,viewModel.uiState,
                            changeName = { viewModel.changeName(it) },
                            incCounter = { viewModel.incrementCounter() }
                            )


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
fun MyTextInput(
    textState: String,
    onTextChange: (String) -> Unit
) {
    OutlinedTextField(
        value = textState,
        onValueChange = { onTextChange(it) },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Number
        ),
        singleLine = true,
        label = { Text("Enter name") },
        modifier = Modifier.padding(10.dp),
        textStyle = TextStyle(
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp
        ),
        trailingIcon = {
            Icon(
                painter = painterResource(R.drawable.baseline_people_24),
                contentDescription = "frost",
                modifier = Modifier
                    .size(40.dp)
            )
        }
    )
}

@Composable
fun PortraitLayout(paddingValues: PaddingValues, viewModel: MainViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
    )
    {
        Button(
            onClick =
                {
                    viewModel.incrementCounter()
                }, Modifier.padding(all = 5.dp)
        ) {
            Text(text = stringResource(R.string.incCounter))
        }

        Text(
            modifier = Modifier.padding(all = 5.dp),
            text = stringResource(R.string.counterValue, uiState.counter)
        )

        MyTextInput(uiState.name) {
            viewModel.changeName(it)
        }

        Text(modifier = Modifier.padding(all = 5.dp),
            text = "My name: "+uiState.name)

    }
}


@Composable
fun LandScapeLayout(paddingValues: PaddingValues, viewModel: MainViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        Modifier
            .fillMaxSize()
            .padding(paddingValues)
    )
    {
        Row(verticalAlignment = Alignment.CenterVertically)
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
            MyTextInput(uiState.name) {
                viewModel.changeName(it)
            }
        }
    }
}

@Composable
fun LandScapeLayoutStateHoisting(paddingValues: PaddingValues, state: StateFlow<MainUiState>,
                                 changeName : (String)->Unit, incCounter: () -> Unit){

    val uiState by state.collectAsStateWithLifecycle()

    Column(
        Modifier
            .fillMaxSize()
            .padding(paddingValues)
    )
    {
        Row(verticalAlignment = Alignment.CenterVertically)
        {
            Button(
                onClick =
                    {
                        incCounter()
                    }, Modifier.padding(all = 5.dp)
            ) {
                Text(text = stringResource(R.string.incCounter))
            }

            Text(text = stringResource(R.string.counterValue, uiState.counter))
            MyTextInput(uiState.name, onTextChange = { changeName(it) })

            Text(modifier = Modifier.padding(all = 5.dp),
                text = "My name: "+uiState.name)
        }
    }
}