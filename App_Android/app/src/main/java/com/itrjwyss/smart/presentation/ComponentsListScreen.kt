package com.itrjwyss.smart.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

object ComponentsListScreenNavigation {
    const val ROUTE = "components_list_screen"
}

fun NavGraphBuilder.componentsListScreen() {
    composable(ComponentsListScreenNavigation.ROUTE) {
        ComponentsListScreen()
    }
}

@Composable
fun ComponentsListScreen() {
    val database = FirebaseDatabase.getInstance()
    val component1Ref = database.getReference("Ph4PSm431MlP")
    val component2Ref = database.getReference("V5hGnKL9Sg9B")

    var component1Type by remember { mutableStateOf("") }
    var component1Status by remember { mutableStateOf("") }
    var component2Type by remember { mutableStateOf("") }
    var component2Status by remember { mutableStateOf("") }

    // Escuchar cambios en componente 1
    DisposableEffect(Unit) {
        val listener1 = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                component1Type = snapshot.child("type").getValue(String::class.java) ?: ""
                component1Status = snapshot.child("status").getValue(String::class.java) ?: ""
            }
            override fun onCancelled(error: DatabaseError) {}
        }
        component1Ref.addValueEventListener(listener1)
        onDispose { component1Ref.removeEventListener(listener1) }
    }

    // Escuchar cambios en componente 2
    DisposableEffect(Unit) {
        val listener2 = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                component2Type = snapshot.child("type").getValue(String::class.java) ?: ""
                component2Status = snapshot.child("status").getValue(String::class.java) ?: ""
            }
            override fun onCancelled(error: DatabaseError) {}
        }
        component2Ref.addValueEventListener(listener2)
        onDispose { component2Ref.removeEventListener(listener2) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Componente 1
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("ID: Ph4PSm431MLP", fontSize = 20.sp)
                Text("Tipo: SOCKET", fontSize = 20.sp)
                Text("Estado: $component1Status", fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {
                        val newStatus = if (component1Status == "ON") "OFF" else "ON"
                        component1Ref.child("status").setValue(newStatus)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (component1Status == "ON") "Apagar" else "Encender")
                }
            }
        }

        // Componente 2
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("ID: V5hGnKL9Sg9B", fontSize = 20.sp)
                Text("Tipo: $component2Type", fontSize = 20.sp)
                Text("Estado: $component2Status", fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {
                        val newStatus = if (component2Status == "ON") "OFF" else "ON"
                        component2Ref.child("status").setValue(newStatus)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (component2Status == "ON") "Apagar" else "Encender")
                }
            }
        }
    }
}
