package com.example.descargasimulada

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnStartDownload: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var tvProgress: TextView
    private lateinit var tvFinal: TextView

    private var progressStatus = 0
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnStartDownload = findViewById(R.id.btnStartDownload)
        progressBar = findViewById(R.id.progressBar)
        tvProgress = findViewById(R.id.tvProgress)
        tvFinal = findViewById(R.id.tvFinal)

        btnStartDownload.setOnClickListener {
            iniciarDescarga()
        }
    }

    private fun iniciarDescarga() {
        progressStatus = 0
        progressBar.progress = 0
        tvProgress.text = "Descargando: 0%"
        tvFinal.visibility = View.GONE
        btnStartDownload.isEnabled = false

        Thread {
            while (progressStatus < 100) {
                progressStatus += 10

                handler.post {
                    progressBar.progress = progressStatus
                    tvProgress.text = "Descargando: $progressStatus%"
                }

                try {
                    Thread.sleep(1000)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }
            }

            handler.post {
                tvFinal.visibility = View.VISIBLE
                tvFinal.text = "¡Descarga completada!"
                btnStartDownload.isEnabled = true
            }
        }.start()
    }
}