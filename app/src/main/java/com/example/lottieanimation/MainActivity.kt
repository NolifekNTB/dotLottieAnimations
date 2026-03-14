package com.example.lottieanimation

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.dotlottie.dlplayer.Mode
import com.example.lottieanimation.ui.theme.LottieAnimationTheme
import com.lottiefiles.dotlottie.core.compose.runtime.DotLottieController
import com.lottiefiles.dotlottie.core.compose.ui.DotLottieAnimation
import com.lottiefiles.dotlottie.core.util.DotLottieEventListener
import com.lottiefiles.dotlottie.core.util.DotLottieSource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LottieAnimationTheme {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    DotLottieAnimationExample()
                }
            }
        }
    }
}

@Composable
fun DotLottieAnimationExample() {
    val controller = DotLottieController()

    DotLottieAnimation(
        source = DotLottieSource.Res(R.raw.hamster),
        autoplay = false,
        loop = true,
        speed = 4f,
    )

    Button(
        onClick = {
            controller.play()
        }
    ) {
        Text(text = "play")
    }

    Button(
        onClick = {
            controller.pause()
        }
    ) {
        Text(text = "pause")
    }

    Button(
        onClick = {
            controller.setPlayMode(Mode.REVERSE)
        }
    ) {
        Text(text = "mode")
    }
}
