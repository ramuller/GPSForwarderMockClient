package com.lilstiffy.mockgpsclient.service


import com.lilstiffy.mockgpsclient.LOG_TAG
import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import kotlinx.coroutines.*
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.PrintWriter
import java.net.Socket

class GpsPollingService : Service() {

    private val SERVER_IP = "192.168.231.121" // your GPSForwarder IP
    private val SERVER_PORT = 2768
    private var running = true
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startPolling()
        return START_STICKY
    }

    private fun startPolling() {
        Log.d(LOG_TAG,"Start GPSPolling")
        scope.launch {
            while (running) {
                try {
                    val socket = Socket(SERVER_IP, SERVER_PORT)
                    val writer = PrintWriter(socket.getOutputStream(), true)
                    val reader = BufferedReader(InputStreamReader(socket.getInputStream()))

                    writer.println("Give me GPS") // triggers GPS response
                    val response = reader.readLine()

                    Log.d(LOG_TAG, "Received GPS: $response")

                    socket.close()

                    // You could broadcast or update UI here
                } catch (e: Exception) {
                    Log.e(LOG_TAG, "Connection error", e)
                }

                delay(1500) // poll every 5 seconds
            }
        }
    }

    override fun onDestroy() {
        running = false
        scope.cancel()
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}