package link.joaomagfreitas.compass.manager

import android.app.Activity
import android.app.Application
import android.content.Context.SENSOR_SERVICE
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.launch
import link.joaomagfreitas.compass.model.Direction

class CompassSensorManager(activity: Application) : SensorEventListener {
    private val state = MutableStateFlow<Direction?>(null)

    init {
        val sensorManager = activity.getSystemService(SENSOR_SERVICE) as SensorManager
        val sensor = sensorManager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)

        sensorManager.registerListener(
            this,
            sensor,
            SensorManager.SENSOR_DELAY_UI
        )

        activity.registerActivityLifecycleCallbacks(object :
            Application.ActivityLifecycleCallbacks {
            override fun onActivityCreated(activity: Activity, savedInstanceState: Bundle?) {}
            override fun onActivityDestroyed(activity: Activity) {}
            override fun onActivityPaused(activity: Activity) {
                sensorManager.unregisterListener(this@CompassSensorManager)
            }

            override fun onActivityResumed(activity: Activity) {
                sensorManager.registerListener(
                    this@CompassSensorManager,
                    sensor,
                    SensorManager.SENSOR_DELAY_UI
                )
            }

            override fun onActivitySaveInstanceState(activity: Activity, outState: Bundle) {}
            override fun onActivityStarted(activity: Activity) {}
            override fun onActivityStopped(activity: Activity) {}
        })
    }

    fun flow() = state.filterNotNull()

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    override fun onSensorChanged(event: SensorEvent) {
        if (event.sensor.type != Sensor.TYPE_ROTATION_VECTOR) return
        val rotationMatrix = FloatArray(9)

        SensorManager.getRotationMatrixFromVector(
            rotationMatrix,
            event.values
        )

        val orientation = FloatArray(3)
        SensorManager.getOrientation(
            rotationMatrix,
            orientation
        )

        // orientation[0] = azimuth, in radians
        var degrees = Math.toDegrees(orientation[0].toDouble()).toFloat()

        // Convert from -180..180 to 0..360
        if (degrees < 0) {
            degrees += 360f
        }

        val direction = when {
            degrees !in 45.0..<315.0 -> Direction.North
            degrees < 135 -> Direction.East
            degrees < 225 -> Direction.South
            else -> Direction.West
        }

        if (state.value == direction) {
            return
        }

        CoroutineScope(Dispatchers.IO).launch {
            state.emit(direction)
        }
    }
}