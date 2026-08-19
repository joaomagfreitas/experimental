package link.joaomagfreitas.custom_launcher.repository

import android.content.Context
import android.content.Intent
import link.joaomagfreitas.custom_launcher.models.LauncherApp

class AppRepository(
    private val context: Context
) {

    fun getApps(): List<LauncherApp> {
        val intent = Intent(Intent.ACTION_MAIN).apply {
            addCategory(Intent.CATEGORY_LAUNCHER)
        }

        return context.packageManager
            .queryIntentActivities(intent, 0)
            .map { info ->
                LauncherApp(
                    label = info.loadLabel(context.packageManager).toString(),
                    packageName = info.activityInfo.packageName,
                    activityName = info.activityInfo.name,
                    icon = info.loadIcon(context.packageManager)
                )
            }
            .sortedBy { it.label.lowercase() }
    }
}