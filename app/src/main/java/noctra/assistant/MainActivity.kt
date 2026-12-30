
package noctra.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF09090F)
private val Violet = Color(0xFF8052FF)
private val Red = Color(0xFFFF3658)
private val Glass = Color(0xFF191522)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NoctraHome()
        }
    }
}

@Composable
fun NoctraHome() {
    var message by remember { mutableStateOf("") }
    var sentMessage by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF211238), Black, Color(0xFF100B18))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .background(
                            Brush.linearGradient(listOf(Violet, Red)),
                            RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("N", color = Color.White, fontSize = 27.sp,
                        fontWeight = FontWeight.Bold)
                }

                Spacer(Modifier.width(12.dp))

                Column {
                    Text("NOCTRA", color = Color.White,
                        fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("YOUR AI ASSISTANT", color = Color.LightGray,
                        fontSize = 9.sp)
                }
            }

            Spacer(Modifier.height(45.dp))

            Text("WELCOME BACK", color = Violet,
                fontSize = 12.sp, fontWeight = FontWeight.Bold)

            Spacer(Modifier.height(10.dp))

            Text("Halo, Noctra siap bantu!",
                color = Color.White, fontSize = 28.sp,
                fontWeight = FontWeight.Bold)

            Spacer(Modifier.height(8.dp))

            Text("Ada yang bisa aku bantu hari ini?",
                color = Color.LightGray, fontSize = 15.sp)

            Spacer(Modifier.height(25.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Glass)
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text("● SYSTEM ONLINE",
                        color = Color(0xFF4ADE80),
                        fontSize = 11.sp, fontWeight = FontWeight.Bold)

                    Spacer(Modifier.height(16.dp))

                    Text("NOCTRA AI", color = Color.White,
                        fontSize = 22.sp, fontWeight = FontWeight.Bold)

                    Spacer(Modifier.height(6.dp))

                    Text("Siap menemani ide dan aktivitasmu.",
                        color = Color.LightGray, fontSize = 13.sp)
                }
            }

            Spacer(Modifier.height(25.dp))

            Text("QUICK ACCESS", color = Color.White,
                fontSize = 13.sp, fontWeight = FontWeight.Bold)

            Spacer(Modifier.height(14.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                QuickCard("✦", "AI Chat", Modifier.weight(1f))
                QuickCard("⌘", "Explore", Modifier.weight(1f))
            }

            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                QuickCard("▤", "Library", Modifier.weight(1f))
                QuickCard("⚙", "Settings", Modifier.weight(1f))
            }

            Spacer(Modifier.weight(1f))

            if (sentMessage.isNotEmpty()) {
                Text("Pesan terkirim: $sentMessage",
                    color = Color.LightGray, fontSize = 12.sp)
                Spacer(Modifier.height(8.dp))
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Glass, RoundedCornerShape(50.dp))
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BasicTextField(
                    value = message,
                    onValueChange = { message = it },
                    modifier = Modifier.weight(1f).padding(horizontal = 12.dp),
                    singleLine = true,
                    textStyle = TextStyle(color = Color.White, fontSize = 14.sp),
                    decorationBox = { innerTextField ->
                        Box {
                            if (message.isEmpty()) {
                                Text("Tanyakan sesuatu...",
                                    color = Color.Gray, fontSize = 14.sp)
                            }
                            innerTextField()
                        }
                    }
                )

                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .background(Violet, CircleShape)
                        .clickable {
                            if (message.isNotBlank()) {
                                sentMessage = message.trim()
                                message = ""
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text("↑", color = Color.White,
                        fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun QuickCard(
    symbol: String,
    title: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.height(100.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Glass)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(symbol, color = Violet, fontSize = 24.sp)
            Spacer(Modifier.height(8.dp))
            Text(title, color = Color.White,
                fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
    }
}

