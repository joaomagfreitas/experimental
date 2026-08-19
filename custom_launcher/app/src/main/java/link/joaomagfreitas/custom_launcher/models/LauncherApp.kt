package link.joaomagfreitas.custom_launcher.models

import android.graphics.drawable.Drawable

data class LauncherApp(
    val label: String,
    val packageName: String,
    val activityName: String,
    val icon: Drawable
)