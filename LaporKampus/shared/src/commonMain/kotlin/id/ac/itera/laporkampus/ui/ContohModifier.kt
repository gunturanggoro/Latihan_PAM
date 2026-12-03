package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ContohModifier() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = "Diproses",
            modifier = Modifier
                .padding(16.dp)
                .background(Color(0xFFFFD54F))
                .padding(8.dp)
        )
        Text(
            text = "Diproses",
            modifier = Modifier
                .background(Color(0xFFFFD54F))
                .padding(8.dp)
                .padding(16.dp)
        )
    }
}
