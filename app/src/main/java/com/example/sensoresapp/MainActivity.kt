package com.example.sensoresapp

import android.graphics.Color
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import android.widget.Button

class MainActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var sensorTemperatura: Sensor? = null
    private var sensorLuz: Sensor? = null

    private lateinit var txtTemperatura: TextView
    private lateinit var txtLuz: TextView
    private lateinit var btnTemperatura: Button
    private var temperaturaSimulada = 20

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtTemperatura = findViewById(R.id.txtTemperatura)
        txtLuz = findViewById(R.id.txtLuz)
        btnTemperatura = findViewById(R.id.btnTemperatura)

        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager

        sensorTemperatura = sensorManager.getDefaultSensor(Sensor.TYPE_AMBIENT_TEMPERATURE)
        sensorLuz = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)
        btnTemperatura.setOnClickListener {

            temperaturaSimulada += 5

            txtTemperatura.text = "Temperatura: $temperaturaSimulada °C"

        }
    }

    override fun onResume() {
        super.onResume()

        sensorTemperatura?.also {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }

        sensorLuz?.also {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {

        event?.let {

            if (it.sensor.type == Sensor.TYPE_AMBIENT_TEMPERATURE) {

                val temperatura = it.values[0]
                txtTemperatura.text = "Temperatura: $temperatura °C"

            }

            if (it.sensor.type == Sensor.TYPE_LIGHT) {

                val luz = it.values[0]
                txtLuz.text = "Luz detectada: $luz"

                if (luz < 100) {

                    window.decorView.setBackgroundColor(Color.DKGRAY)

                } else if (luz < 1000) {

                    window.decorView.setBackgroundColor(Color.GRAY)

                } else {

                    window.decorView.setBackgroundColor(Color.WHITE)

                }
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {

    }

}