package com.example.tempestia.ui.onboarding.view

import android.widget.VideoView
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.tempestia.R

@Composable
fun VideoIntroScreen(onVideoComplete: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        AndroidView(
            factory = { context ->
                VideoView(context).apply {
                    setVideoPath("android.resource://${context.packageName}/${R.raw.onboarding}")
                    
                    setOnCompletionListener {
                        onVideoComplete()
                    }
                    
                    start()
                }
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}