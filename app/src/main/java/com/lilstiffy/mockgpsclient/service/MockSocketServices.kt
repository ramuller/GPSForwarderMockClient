package com.lilstiffy.mockgpsclient.service

import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.PrintWriter
import java.net.ServerSocket
import java.net.Socket
import com.lilstiffy.mockgpsclient.ui.screens.viewmodels.MapViewModel

class MockSocketServices {

    companion object {
        const val TAG = "MockSocketService"
    }

    init {
        Log.d(TAG, "RALF Socket init created")
    }


    fun handleClient(socket: Socket) {
        try {
            val reader = BufferedReader(InputStreamReader(socket.getInputStream()))
            val writer = PrintWriter(socket.getOutputStream(), true)

            writer.println("Hello from Android!")

            val line = reader.readLine()
            Log.d(TAG,"Received: $line")
            LocationHelper.geocoding(line) { foundLatLng ->
                foundLatLng?.let {
                    MapViewModel().updateMarkerPosition(it)
                }
            }

            socket.close()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun createSocket() {
        // super.onCreate()
        Log.d(TAG, "RALF Service created")
        Log.d(TAG, "RALF not yet")
        val PORT = 5050

        Log.d(TAG, "RALF: Start socket ")
        try {
            // Listen on all interfaces: 0.0.0.0
            val serverSocket = ServerSocket(PORT)

            Log.d(TAG, "Server listening on 0.0.0.0:$PORT")

            while (true) {
                Log.d(TAG, "In loop")
                val clientSocket: Socket = serverSocket.accept()
                Log.d(TAG,"Client connected: ${clientSocket.inetAddress.hostAddress}")

                // Handle each client in a new coroutine
                CoroutineScope(Dispatchers.IO).launch {
                    handleClient(clientSocket)
                }
            }
        } catch (e: Exception) {
            Log.d(TAG, "In catch: ${Log.getStackTraceString(e)}")
        }
    }
}