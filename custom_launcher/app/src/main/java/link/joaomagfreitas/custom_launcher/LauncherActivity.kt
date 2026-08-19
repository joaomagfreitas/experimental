package link.joaomagfreitas.custom_launcher

import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import link.joaomagfreitas.custom_launcher.models.LauncherApp
import link.joaomagfreitas.custom_launcher.repository.AppRepository

class LauncherActivity : ComponentActivity() {
    private lateinit var appRepository: AppRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        appRepository = AppRepository(this)

        val apps = appRepository.getApps()

        setContent {
            LauncherScreen(
                apps = apps,
                onLaunchApp = { app ->
                    launchApp(app)
                }
            )
        }
    }

    private fun launchApp(app: LauncherApp) {
        val intent = Intent().apply {
            component = ComponentName(
                app.packageName,
                app.activityName
            )
        }

        startActivity(intent)
    }
}
@Composable
fun LauncherScreen(
    apps: List<LauncherApp>,
    onLaunchApp: (LauncherApp) -> Unit
) {
    var drawerOpen by remember {
        mutableStateOf(false)
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // Home screen
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Spacer(
                modifier = Modifier.weight(1f)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                apps.take(4).forEach { app ->
                    AppIcon(
                        app = app,
                        onClick = {
                            onLaunchApp(app)
                        }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Text(
                text = "Swipe up for apps",
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )
        }

        if (drawerOpen) {
            AppDrawer(
                apps = apps,
                onLaunchApp = onLaunchApp
            )
        }
    }
}

@Composable
fun AppIcon(
    app: LauncherApp,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .padding(8.dp)
    ) {
        AndroidView(
            factory = { context ->
                ImageView(context).apply {
                    setImageDrawable(app.icon)
                    setOnClickListener {
                        onClick()
                    }
                }
            },
            modifier = Modifier.size(56.dp)
        )

        Text(
            text = app.label,
            maxLines = 1
        )
    }
}

@Composable
fun AppDrawer(
    apps: List<LauncherApp>,
    onLaunchApp: (LauncherApp) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Apps"
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            modifier = Modifier.fillMaxSize()
        ) {
            items(apps) { app ->
                AppIcon(
                    app = app,
                    onClick = {
                        onLaunchApp(app)
                    }
                )
            }
        }
    }
}