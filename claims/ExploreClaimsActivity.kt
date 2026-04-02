package com.app.insuranceapplication.screens.claims

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.TabRowDefaults.Divider
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.app.insuranceapplication.R
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.app.insuranceapplication.screens.CarRenewalActivity
import com.app.insuranceapplication.screens.FileClaimActivity
import com.app.insuranceapplication.screens.claims.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.Padding10
import com.app.insuranceapplication.screens.ui.theme.Padding12
import com.app.insuranceapplication.screens.ui.theme.Padding16
import com.app.insuranceapplication.screens.ui.theme.Padding20
import com.app.insuranceapplication.screens.ui.theme.Padding25
import com.app.insuranceapplication.screens.ui.theme.Padding30
import com.app.insuranceapplication.screens.ui.theme.Padding40

class ExploreClaimsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Make the status bar white and icons dark
        window.statusBarColor = BackgroundColor.toArgb()
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting21(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

data class CardItem(val imageRes: Int, val title: String)

data class CardTextStyle(
    val fontSize: TextUnit = 12.sp,
    val fontWeight: FontWeight = FontWeight.Normal,
    val color: Color = Color.Black,
    val fontFamily: FontFamily = FontFamily(Font(R.font.roboto_medium))
)

@Composable
fun Greeting21(
    modifier: Modifier = Modifier,
    cardItems: List<CardItem> = listOf(
        CardItem(R.drawable.term_insurance, "Term Insurance (Women)"),
        CardItem(R.drawable.child_savings, "Child Savings Plans"),
        CardItem(R.drawable.retirement, "Retirement Plans"),
        CardItem(R.drawable.home_insurance, "Home Insurance")
    ),
    cardTextStyle: CardTextStyle = CardTextStyle()
) {

    val context = LocalContext.current

    var showPopup by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White) // set full background
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Four unique cards horizontally with small icons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            cardItems.forEach { item ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    ElevatedCard(
                        modifier = Modifier.aspectRatio(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.elevatedCardColors(containerColor = BackgroundColor),
                        elevation = CardDefaults.elevatedCardElevation(4.dp)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(id = item.imageRes),
                                contentDescription = item.title,
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = item.title,
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        fontSize = cardTextStyle.fontSize,
                        fontWeight = cardTextStyle.fontWeight,
                        color = cardTextStyle.color,
                        fontFamily = cardTextStyle.fontFamily
                    )
                }
            }
        }

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White, // inside color
                    contentColor = ButtonColor // text color
                ),
                border = BorderStroke(2.dp, ButtonColor),
                modifier = Modifier // no fillMaxWidth, button will wrap content
            ) {
                Text(text = "View all products")
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(BackgroundColor)
                .padding(Padding20),
            contentAlignment = Alignment.Center
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Renew a Policy Button
                Button(
                    onClick = { showPopup = true },
                    modifier = Modifier
                        .height(45.dp)
                        .width(180.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.renew), // your renew icon
                            contentDescription = "Renew Icon",
                            modifier = Modifier.size(20.dp) // small icon size
                        )
                        Text("Renew a Policy", fontSize = 14.sp, color = ButtonColor)
                    }
                }

                // File a Claim Button
                Button(
                    onClick = {
                        val intent = Intent(context, FileClaimActivity::class.java)
                        context.startActivity(intent)
                    },
                    modifier = Modifier
                        .height(45.dp)
                        .width(180.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.file_claim), // your claim icon
                            contentDescription = "Claim Icon",
                            modifier = Modifier.size(20.dp)
                        )
                        Text("File a Claim", fontSize = 14.sp, color = ButtonColor)
                    }
                }
            }
        }

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            ElevatedCard(
                modifier = Modifier
                    .width(300.dp)
                    .height(300.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
                elevation = CardDefaults.elevatedCardElevation(4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.add_vehicle),
                        contentDescription = "Card Image",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
    if (showPopup) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0x80000000)) // semi-transparent overlay
                .clickable { showPopup = false }, // dismiss on outside click
            contentAlignment = Alignment.BottomCenter
        ) {
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = Padding20)
                    .height(450.dp),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
                elevation = CardDefaults.elevatedCardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(Padding12)
                ) {
                    // Heading row with cancel "X"
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = Padding10, start = Padding10, end = Padding10),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Renew a Policy",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Text(
                            text = "X",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                            modifier = Modifier.clickable { showPopup = false }
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Five vertical texts with icons
                    Column(
                        verticalArrangement = Arrangement.spacedBy(26.dp), // more vertical space
                        modifier = Modifier.padding(Padding16)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = R.drawable.policy), // your icon
                                contentDescription = "Life Insurance",
                                modifier = Modifier.size(26.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Life Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = R.drawable.health_ins),
                                contentDescription = "Health Insurance",
                                modifier = Modifier.size(26.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Health Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clickable {
                                    val intent = Intent(context, CarRenewalActivity::class.java)
                                    context.startActivity(intent)
                                }
                                .padding(4.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.car_ins),
                                contentDescription = "Motor Insurance",
                                modifier = Modifier.size(26.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                "Motor Insurance",
                                fontSize = 14.sp,
                                color = Color.Black
                            )
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = R.drawable.bike_ins),
                                contentDescription = "Two Wheeler Insurance",
                                modifier = Modifier.size(26.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Two Wheeler Insurance", fontSize = 14.sp, color = Color.Black)
                        }

                        Divider(
                            color = Color.LightGray.copy(alpha = 0.5f), // subtle gray line
                            thickness = 1.dp,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = R.drawable.home_insurance),
                                contentDescription = "Home Insurance",
                                modifier = Modifier.size(26.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Home Insurance", fontSize = 14.sp, color = Color.Black)
                        }
                    }
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    InsuranceApplicationTheme {
        Greeting21()
    }
}