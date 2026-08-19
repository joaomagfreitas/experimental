package link.joaomagfreitas.render3d

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.google.android.filament.Skybox
import io.github.sceneview.SceneView
import io.github.sceneview.environment.Environment
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberModelInstance
import io.github.sceneview.rememberModelLoader
import link.joaomagfreitas.render3d.ui.theme.Render3dTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Render3dTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(
                        contentAlignment = Alignment.Center,
                    ) {
                        val engine = rememberEngine()
                        val modelLoader = rememberModelLoader(engine)

                        SceneView(
                            environment = Environment(
                                skybox = Skybox
                                    .Builder()
                                    .color(1f, 1f, 1f, 0f)
                                    .build(engine)
                            ),
                            engine = engine,
                            modelLoader = modelLoader,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            rememberModelInstance(modelLoader, "models/shiba.glb")?.let {
                                ModelNode(
                                    modelInstance = it,
                                    scaleToUnits = 1.0f,
                                    autoAnimate = true,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
