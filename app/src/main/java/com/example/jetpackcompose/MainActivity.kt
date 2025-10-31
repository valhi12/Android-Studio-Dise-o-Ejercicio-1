package com.example.jetpackcompose

import android.os.Bundle
import android.util.EventLogTags
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.jetpackcompose.ui.theme.JetPackComposeTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.contentColorFor
import androidx.compose.ui.text.font.FontWeight


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetPackComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TutorialScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

//EJERCICIO 1
@Composable
fun TutorialScreen(modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.bg_compose_background__1_)
    val titulo = "Jetpack Compose tutorial"
    val parrafo1 =
        "Jetpack Compose is a modern toolkit for building native Android UI. Compose simplifies and accelerates UI development on Android with less code, powerful tools, and intuitive Kotlin APIs."
    val parrafo2 =
        "In this tutorial, you build a simple UI component with declarative functions. You call Compose functions to say what elements you want and the Compose compiler does the rest. Compose is built around Composable functions. These functions let you define your app\\'s UI programmatically because they let you describe how it should look and provide data dependencies, rather than focus on the process of the UI\\'s construction, such as initializing an element and then attaching it to a parent. To create a Composable function, you add the @Composable annotation to the function name."

    Column(modifier = modifier) {


        Image(
            painter = image,
            contentDescription = null,
            modifier = Modifier.fillMaxWidth()
        )


        Text(
            text = titulo,
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp)
        )

        Text(
            text = parrafo1,
            modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
            textAlign = TextAlign.Justify
        )

        Text(
            text = parrafo2,
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            textAlign = TextAlign.Justify
        )
    }
}


/*@Composable
fun AdministracionTarea(modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.ic_task_completed)
    val parrafo1 = "All tasks completed"
    val parrafo2 = "Nice work!"

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {
        Image(
            painter = image,
            contentDescription = null,
            modifier = modifier.fillMaxWidth()
        )

        Text(
            text = parrafo1,
            fontWeight = FontWeight.Bold,
            modifier = modifier.padding(bottom = 8.dp, top = 24.dp)
        )

        Text(
            text = parrafo2,
            fontSize = 16.sp
        )
    }
}*/



@Preview(showBackground = true)
@Composable
fun TutorialScreenPreview() {
    JetPackComposeTheme {
        TutorialScreen()
    }
}
/*fun AdministracionTareaPreview() {
    JetPackComposeTheme {
        AdministracionTarea()
    }
}*/