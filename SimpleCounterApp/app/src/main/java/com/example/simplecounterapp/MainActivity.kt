package com.example.simplecounterapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simplecounterapp.ui.theme.SimpleCounterAppTheme

/**
 * MainActivity — entry point of the application.
 *
 * Android requires every app to have at least one Activity. Here we use
 * ComponentActivity (provided by Jetpack) which integrates cleanly with
 * Jetpack Compose. We call setContent {} to hand off the UI entirely to Compose.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Draws content behind the system bars (status bar + navigation bar)
        enableEdgeToEdge()

        setContent {
            // Wrap everything in the app theme for Material 3 styling
            SimpleCounterAppTheme {
                // Scaffold provides a standard screen structure (top bar, fab, etc.)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Pass inner padding so our content doesn't overlap system bars
                    CounterScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/**
 * CounterScreen — the main Composable UI for the counter.
 *
 * Key Compose concepts used here:
 *  - `remember`        → survives recomposition (re-renders)
 *  - `mutableStateOf`  → makes a value observable; triggers recomposition on change
 *  - `by` delegate     → lets us use `count` directly instead of `count.value`
 */
@Composable
fun CounterScreen(modifier: Modifier = Modifier) {

    // State declaration:
    // - mutableStateOf(0) creates a state holder initialized to 0
    // - remember { } tells Compose to keep this alive across recompositions
    // - 'by' delegates .value reads/writes so we write `count` not `count.value`
    var count by remember { mutableStateOf(0) }

    // Column arranges children top-to-bottom
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally, // Center on x-axis
        verticalArrangement = Arrangement.Center            // Center on y-axis
    ) {

        // ── Title ────────────────────────────────────────────────────────────
        Text(
            text = "Simple Counter",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(24.dp))

        // ── Count Display ─────────────────────────────────────────────────────
        // This text recomposes automatically whenever `count` changes
        Text(
            text = "$count",
            fontSize = 72.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Subtle label below the number
        Text(
            text = if (count == 0) "Start pressing + to count!" else "taps",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(40.dp))

        // ── Action Buttons ────────────────────────────────────────────────────
        // Row places the + and − buttons side by side with a gap
        Row(
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Decrement button — does nothing if count is already 0
            Button(
                onClick = { if (count > 0) count-- },
                modifier = Modifier.size(72.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondary
                ),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = "−",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Increment button
            Button(
                onClick = { count++ },
                modifier = Modifier.size(72.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = "+",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Reset button — outlined style to differentiate from primary actions
        OutlinedButton(
            onClick = { count = 0 },
            modifier = Modifier.width(160.dp)
        ) {
            Text(
                text = "Reset",
                fontSize = 16.sp
            )
        }
    }
}
