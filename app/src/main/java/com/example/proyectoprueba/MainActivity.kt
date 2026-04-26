package com.example.proyectoprueba



import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectoprueba.data.UserPreferences
import com.example.proyectoprueba.viewmodel.ReviewViewModel
import com.example.proyectoprueba.viewmodel.ReviewViewModelFactory
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("CICLO", "onCreate")

        val prefs = UserPreferences(this)

        setContent {
            val vm: ReviewViewModel = viewModel(
                factory = ReviewViewModelFactory(prefs)
            )

            val rating by vm.rating.collectAsState()
            val comment by vm.comment.collectAsState()

            ReviewScreen(vm, rating, comment)
        }
    }

    override fun onStart() { super.onStart(); Log.d("CICLO", "onStart") }
    override fun onResume() { super.onResume(); Log.d("CICLO", "onResume") }
    override fun onPause() { super.onPause(); Log.d("CICLO", "onPause") }
    override fun onStop() { super.onStop(); Log.d("CICLO", "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d("CICLO", "onDestroy") }
}

@Composable
fun ReviewScreen(vm: ReviewViewModel, rating: Float, comment: String) {

    // 🔙 Bloquear botón atrás
    BackHandler(enabled = comment.isNotEmpty()) {
        // no hace nada (bloquea salida)
    }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Califica el producto")

        Slider(
            value = rating,
            onValueChange = { vm.updateRating(it) },
            valueRange = 0f..5f
        )

        Text("Rating: ${rating.toInt()}")

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = comment,
            onValueChange = { vm.updateComment(it) },
            label = { Text("Comentario") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { vm.saveDraft() }) {
            Text("Guardar borrador")
        }
    }
}