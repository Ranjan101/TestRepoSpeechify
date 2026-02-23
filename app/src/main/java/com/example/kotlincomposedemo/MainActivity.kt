package com.example.kotlincomposedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.example.kotlincomposedemo.ui.theme.KotlinComposeDemoTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.fold
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.reduce
import kotlinx.coroutines.launch
import java.util.Collections

class MainActivity : ComponentActivity() {
    var name: String = "Ranjan"
        get() {
            field = "Mr. $field";
            return field
        }
        set(value) {
            field = "${value} Kumat";
        }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinComposeDemoTheme {
                Scaffold(topBar = {
                    TopAppBarApp()
                }, modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        CoroutineScope(Dispatchers.Main).launch {
            channelFlow {
                launch { send(1) }
                launch { send(2) }
            }.collect({
                println(it);
            })
        }
        lifecycleScope.launch {
            var intFlow = flowOf(10, 20, 30);
            intFlow.map { value -> value * 2 }
                .collect { doubledValue ->  // Use a lambda parameter, not 'it'
                    println("Doubled value: $doubledValue")
                }
            intFlow.map { value -> value * 2 }.collect { println(it) }
            intFlow.reduce { acc, value -> acc + value };
            intFlow.fold(10) { acc, value -> acc + value }


        }
        val a = arrayOf(10, 20, 30);
        var ab: Array<Int> = a.distinct().toTypedArray();
        var valSet = HashSet<Int>();
        a.filter { valSet.add(it) }
        data class User(val id: Int, val name: String)

        val list = listOf(
            User(1, "A"),
            User(2, "B"),
            User(1, "C")
        )

        list.distinctBy { it.id }

        for (i in 1..10) {
            println(i)
        }
    }


    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        println("Greeting is called");
        var count by rememberSaveable { mutableIntStateOf(0) };
        // var count=0;
        Column {
            Text(
                text = "Hello $name! $count",
                modifier = modifier
            )
            Button(onClick = {
                count++;
            }) {
                Text("Increase")
            }
        }

    }

    @Preview(showBackground = true)
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun TopAppBarApp() {
        CenterAlignedTopAppBar(
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = Color.Blue,
                titleContentColor = Color.White
            ),
            title = { Text("My App") }
        )
    }
}

