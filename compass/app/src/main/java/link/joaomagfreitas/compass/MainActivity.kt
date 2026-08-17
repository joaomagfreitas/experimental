package link.joaomagfreitas.compass

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.flow.Flow
import link.joaomagfreitas.compass.manager.CompassSensorManager
import link.joaomagfreitas.compass.model.Direction
import link.joaomagfreitas.compass.ui.composables.DirectionLetter
import link.joaomagfreitas.compass.ui.theme.CompassTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val compass = CompassSensorManager(this.application)

        enableEdgeToEdge()
        setContent {
            CompassTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        DirectionFlow(
                            directions = compass.flow(),
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DirectionFlow(directions: Flow<Direction>, modifier: Modifier = Modifier) {
    val direction by directions.collectAsState(Direction.North)

    DirectionLetter(
        direction = direction,
        modifier = modifier
    )
}