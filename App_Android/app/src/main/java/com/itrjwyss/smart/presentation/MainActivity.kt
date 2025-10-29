package com.itrjwyss.smart.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.itrjwyss.smart.ui.theme.LocalNavigateAndPopUp
import com.itrjwyss.smart.ui.theme.LocalNavigateToScreenHandler
import com.itrjwyss.smart.ui.theme.SmartComponentsTheme
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : ComponentActivity() {

    private val mainViewModel: MainViewModel by viewModel()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

//        val database = Firebase.database
//        val messageRef = database.getReference("message")
//        messageRef.get().addOnSuccessListener { snapshot ->
//            if (snapshot.exists()) {
//                Log.d("Firebase", "La referencia existe")
//
//                for (childSnapshot in snapshot.children) {
//                    val key = childSnapshot.key
//                    val value = childSnapshot.value
//
//                    Log.d("Firebase", "Key: $key, Value: $value")
//                }
//            } else {
//                Log.d("Firebase", "La referencia NO existe")
//            }
//        }.addOnFailureListener { error ->
//            Log.e("Firebase", "Error al leer: ${error.message}")
//        }
//
//        val componentRef = database.getReference("V5hGnKL9Sg9B")
//        componentRef.get().addOnSuccessListener { snapshot ->
//            if (snapshot.exists()) {
//                Log.d("Firebase", "La referencia existe")
//
//                for (childSnapshot in snapshot.children) {
//                    val key = childSnapshot.key
//                    val value = childSnapshot.value
//
//                    Log.d("Firebase", "Key: $key, Value: $value")
//                }
//            } else {
//                Log.d("Firebase", "La referencia NO existe")
//            }
//        }.addOnFailureListener { error ->
//            Log.e("Firebase", "Error al leer: ${error.message}")
//        }

        setContent {
            SmartComponentsTheme {
                MainScreen(mainViewModel)
            }
        }
    }
}

@Composable
fun MainScreen(mainViewModel: MainViewModel) {
    val state by mainViewModel.state.collectAsState()
    val navController = rememberNavController()

    CompositionLocalProvider(
        LocalNavigateToScreenHandler provides { navigationRoute ->
            navController.navigate(navigationRoute)
        },
        LocalNavigateAndPopUp provides { navigationRoute ->
            navController.navigate(navigationRoute) {
                popUpTo(navigationRoute) { inclusive = true}
            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
//                when (state) {
//                    MainState.Loading -> CircularProgressIndicator()
//                    MainState.Authenticated ->
                    NavGraph(
                        navController = navController,
                        startDestination = ComponentsListScreenNavigation.ROUTE
                    )

//                    MainState.Unauthenticated -> NavGraph(
//                        navController = navController,
//                        startDestination = LoginScreenNavigation.ROUTE
//                    )
//                }
            }
        }
    }
}
