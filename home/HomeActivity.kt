package com.app.insuranceapplication.screens.home

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.ripple
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.app.insuranceapplication.screens.home.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.policy.Greeting8
import com.app.insuranceapplication.screens.profile.ProfileScreen
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.blue
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.claims.Claims
import com.app.insuranceapplication.screens.policy.Policies
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import com.app.insuranceapplication.screens.ui.theme.ArchivoBoldFont
import com.app.insuranceapplication.screens.ui.theme.imagebg
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.text.TextStyle
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.BikeData
import com.app.insuranceapplication.Models.CarPolicyData
import com.app.insuranceapplication.screens.AgeSelectionActivity
import com.app.insuranceapplication.screens.BikeDetailsPage
import com.app.insuranceapplication.screens.BikePolicyDetailsActivity
import com.app.insuranceapplication.screens.CarDetailsPage
import com.app.insuranceapplication.screens.CarPolicyDetailsActivity
import com.app.insuranceapplication.screens.ContactActivity
import com.app.insuranceapplication.screens.CustomerQuotePage
import com.app.insuranceapplication.screens.claims.ClaimsUI
import com.app.insuranceapplication.screens.profile.ProfileUI
import com.app.insuranceapplication.screens.ui.theme.Orange
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.security.Policy

class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

class InvertedBottomRoundedShapeFlipped(
    private val topRadius: Dp = 12.dp,
    private val bottomRadius: Dp = 8.dp
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val topR = with(density) { topRadius.toPx() }
        val bottomR = with(density) { bottomRadius.toPx() }

        val path = Path().apply {
            // Start top-right (flipped start point)
            moveTo(size.width, topR)

            // Top-right corner (mirrored)
            quadraticBezierTo(size.width, 0f, size.width - topR, 0f)
            lineTo(topR, 0f)
            quadraticBezierTo(0f, 0f, 0f, topR)

            // Left edge
            lineTo(0f, size.height - bottomR)

            // Bottom-left "inverted" curve (flipped)
            quadraticBezierTo(bottomR, size.height + bottomR, size.width / 2f, size.height + bottomR)

            // Bottom-right "inverted" curve (flipped)
            quadraticBezierTo(size.width - bottomR, size.height + bottomR, size.width, size.height - bottomR)

            close()
        }

        return Outline.Generic(path)
    }
}

@Composable
fun Greeting(
    name: String,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController() // default for runtime
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        val context = LocalContext.current

        NavHost(
            navController = navController,
            startDestination = "Main"
        ) {
            composable("Main") {
                StatusBarColor(blue)
                homePage()
            }

            composable("claims") {
                StatusBarColor(Color.White)
                ClaimsUI()
            }

            composable("Profile") {
                StatusBarColor(blue)
                ProfileUI()
            }

            composable("policies") {
                StatusBarColor(Color.White)
                Greeting8()
            }
        }

        ElevatedCard(
            shape = RectangleShape,
            modifier = Modifier
                .wrapContentSize()
                .align(Alignment.BottomEnd)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .background(
                        Color.White
                    ), // Optional: Add horizontal padding
                // Space between items
            ) {
                // First
                val isSelected = currentRoute == "Main"

                Box(
                    modifier = Modifier
                        .padding(vertical = 6.dp)
                        .weight(6f)
                        .clickable {
                            navController.navigate("Main") {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                ) {
                    Column(modifier = Modifier.align(Alignment.Center)) {
                        Image(
                            painter = painterResource(id = R.drawable.home),
                            contentDescription = null,
                            modifier = Modifier
                                .size(30.dp)
                                .align(Alignment.CenterHorizontally),
                            contentScale = ContentScale.Fit,
                            colorFilter = if (isSelected) ColorFilter.tint(blue) else null
                        )
                        Text(
                            text = "Home",
                            color = if (isSelected) blue else Color.Gray,
                            fontSize = 11.sp,
                            lineHeight = 11.sp,
                            modifier = Modifier
                                .wrapContentWidth()
                                .padding(top = 2.dp)
                                .align(Alignment.CenterHorizontally)
                        )
                    }
                }

                val isFeesSelected = currentRoute == "claims"

                Box(
                    modifier = Modifier
                        .weight(6f)
                        .clickable {
                            navController.navigate("claims") {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                ) {
                    Column(modifier = Modifier.align(Alignment.Center)) {
                        Image(
                            painter = painterResource(id = R.drawable.fees),
                            contentDescription = null,
                            modifier = Modifier
                                .size(30.dp)

                                .align(Alignment.CenterHorizontally),
                            contentScale = ContentScale.Fit,
                            colorFilter = if (isFeesSelected) ColorFilter.tint(blue) else null
                        )
                        Text(
                            text = "Claims",
                            color = if (isFeesSelected) blue else Color.Gray,  // use blue color here when selected
                            fontSize = 11.sp,
                            lineHeight = 11.sp,
                            modifier = Modifier
                                .wrapContentWidth()
                                .padding(top = 2.dp)
                                .align(Alignment.CenterHorizontally)
                        )
                    }
                }

                val isPerformanceSelected = currentRoute == "policies"

                Box(
                    modifier = Modifier
                        .weight(6f)
                        .clickable {
                            navController.navigate("policies") {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                ) {
                    Column(modifier = Modifier.align(Alignment.Center)) {
                        Image(
                            painter = painterResource(id = R.drawable.policy),
                            contentDescription = null,
                            modifier = Modifier
                                .size(30.dp)
                                .align(Alignment.CenterHorizontally),
                            contentScale = ContentScale.Fit,
                            colorFilter = if (isPerformanceSelected) ColorFilter.tint(blue) else null
                        )
                        Text(
                            text = "Policies",
                            color = if (isPerformanceSelected) blue else Color.Gray,
                            fontSize = 11.sp,
                            lineHeight = 11.sp,
                            modifier = Modifier
                                .wrapContentWidth()
                                .padding(top = 2.dp)
                                .align(Alignment.CenterHorizontally)
                        )
                    }
                }

                val isProfileSelected = currentRoute == "Profile"

                Box(
                    modifier = Modifier
                        .weight(6f)
                        .clickable {
                            navController.navigate("Profile") {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                ) {
                    Column(modifier = Modifier.align(Alignment.Center)) {
                        Image(
                            painter = painterResource(id = R.drawable.user_grey),
                            contentDescription = null,
                            modifier = Modifier
                                .size(30.dp)
                                .align(Alignment.CenterHorizontally),
                            contentScale = ContentScale.Fit,
                            colorFilter = if (isProfileSelected) ColorFilter.tint(blue) else null
                        )
                        Text(
                            text = "Profile",
                            color = if (isProfileSelected) blue else Color.Gray,
                            fontSize = 11.sp,
                            lineHeight = 11.sp,
                            modifier = Modifier
                                .wrapContentWidth()
                                .padding(top = 2.dp)
                                .align(Alignment.CenterHorizontally)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun homePage() {
    val context = LocalContext.current

    val topBarItems = listOf(
        DashboardItem("Car", R.drawable.car_ins) {},
        DashboardItem("Bike", R.drawable.bike_ins) {},
        DashboardItem("Health", R.drawable.health_ins) {},
        DashboardItem("Accident", R.drawable.accident_ins) {}
    )

    var selectedTab by remember { mutableStateOf(0) }

    val academicItems = listOf(
        DashboardItem("Aditya Birla Capital", R.drawable.loginscreen) {},
        DashboardItem("Aditya Capital", R.drawable.loginscreen) {},
        DashboardItem("KYC Policy", R.drawable.loginscreen) {},
        DashboardItem("Privacy Policy", R.drawable.loginscreen) {},
        DashboardItem("NIC", R.drawable.loginscreen) {},
        DashboardItem("Rockstars", R.drawable.loginscreen) {}
    )

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {

            // Header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(ButtonColor)
                        .padding(15.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    var studentName by remember { mutableStateOf("") }

                    LaunchedEffect(Unit) {
                        val name = "Rohit"
                        studentName = name?.replaceFirstChar { it.uppercaseChar() } ?: "Name"
                    }

                    // Left side (Hello text)
                    Text(
                        text = "Hello, $studentName!",
                        color = Color.White,
                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                        fontSize = 20.sp
                    )

                    // Right side (icons grouped together)
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(12.dp) // space between icons
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.notification),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier
                                .size(25.dp)
                                .clickable { }
                        )

                        Icon(
                            painter = painterResource(R.drawable.info_ins),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier
                                .size(25.dp)
                                .clickable {
                                    val intent = Intent(context, CustomerQuotePage::class.java)
                                    context.startActivity(intent)
                                }
                        )
                    }
                }
            }

            // TopBar tabs
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(BackgroundColor)
                        .padding(horizontal = 8.dp)
                        .padding(top = 8.dp)
                ) {
                    topBarItems.forEachIndexed { index, item ->
                        val shape = if (selectedTab == index) {
                            InvertedBottomRoundedShapeFlipped(topRadius = 12.dp, bottomRadius = 8.dp)
                        } else {
                            RoundedCornerShape(12.dp)
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier
                                .weight(1f)
                                .padding(top = 4.dp, start = 4.dp, end = 4.dp)
                                .shadow(
                                    elevation = if (selectedTab == index) 6.dp else 0.dp,
                                    shape = shape,
                                    clip = false
                                )
                                .clip(shape)
                                .clickable(
                                    interactionSource = remember { MutableInteractionSource() },
                                    indication = ripple(
                                        bounded = true,
                                        color = Color.Gray
                                    )
                                ) { selectedTab = index }
                                .background(
                                    color = if (selectedTab == index) Color.White else BackgroundColor,
                                    shape = shape
                                )
                                .padding(vertical = 12.dp, horizontal = 8.dp)
                        ) {
                            Image(
                                painter = painterResource(id = item.iconRes),
                                contentDescription = item.title,
                                modifier = Modifier.size(30.dp)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = item.title,
                                fontSize = 12.sp,
                                color = Color.Black,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // Usage in tabs
            item {
                when (selectedTab) {
                    0 -> TabContent(
                        text = "Variety of Car Insurances in one place",
                        imageRes = R.drawable.car_ins
                    )
                    1 -> TabContent(
                        text = "All in one Bike Insurances available here",
                        imageRes = R.drawable.bike_ins
                    )
                    2 -> TabContent(
                        text = "A healthcare plan like no other",
                        imageRes = R.drawable.health_ins
                    )
                    3 -> TabContent(
                        heading = "Stay secure with Personal \n Accident Insurance",
                        subText = "Get peace of mind with coverage for life and permanent disability due to accidents."
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(30.dp))
            }

            item {
                when (selectedTab) {
                    0 -> {
                        // Car Tab Extra Content
                        CarBlock()
                    }

                    1 -> {
                        // Bike Tab Extra Content
                        BikeBlock()
                    }

                    2 -> {
                        HeathBlock()
                    }

                    3 -> {
                        // Accident Tab Extra Content
                        AccidentBlock()
                    }
                }
            }

            // Our Trusted Partners
            item {
                Text(
                    text = "Our Trusted Partners",
                    color = Color.Black,
                    fontFamily = FontFamily(Font(R.font.roboto_medium)),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(15.dp)
                )
            }

            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(horizontal = 15.dp)
                ) {
                    items(academicItems) { item ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .width(100.dp)
                                .clickable { item.onClick() }
                                .padding(4.dp)
                        ) {
                            Image(
                                painter = painterResource(id = item.iconRes),
                                contentDescription = item.title,
                                modifier = Modifier.size(50.dp)
                            )
                            Text(
                                text = item.title,
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            item {  Spacer(modifier = Modifier.height(40.dp)) }// space between LazyRow and texts

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 15.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Text(text = "T&Cs", textAlign = TextAlign.Center, fontSize = 12.sp)
                    Text(text = "KYC Policy", textAlign = TextAlign.Center, fontSize = 12.sp)
                    Text(text = "Privacy Policy", textAlign = TextAlign.Center, fontSize = 12.sp)
                    Text(text = "Contact Us", textAlign = TextAlign.Center, fontSize = 12.sp)
                }
            }

            item { Spacer(modifier = Modifier.height(22.dp)) }

            // Insurance Products
            item {
                Text(
                    text = "Insurance Products",
                    color = Color.Black,
                    fontFamily = FontFamily(Font(R.font.roboto_medium)),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(15.dp)
                )
            }

            item { Spacer(modifier = Modifier.height(60.dp)) }
        }

        // Floating Action Button
        Icon(
            painter = painterResource(id = R.drawable.mailbox),
            contentDescription = "Floating Action",
            tint = Color.White,
            modifier = Modifier
                .size(80.dp)
                .align(Alignment.BottomEnd)
                .offset(y = (-80).dp)
                .padding(end = 16.dp)
                .background(ButtonColor, shape = CircleShape)
                .clickable {
                    val intent = Intent(context, ContactActivity::class.java)
                    context.startActivity(intent)
                }
                .padding(12.dp)
        )
    }
}

@Composable
fun TabContent(
    text: String? = null,
    @DrawableRes imageRes: Int? = null,
    heading: String? = null,
    subText: String? = null,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(Color.White)
            .padding(16.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            // If image + text case
            if (imageRes != null && text != null) {
                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = text,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = text,
                    fontSize = 18.sp,
                    fontFamily = FontFamily(Font(R.font.roboto_medium)),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
            // If heading + subtext case
            else if (heading != null && subText != null) {
                Text(
                    text = heading,
                    fontSize = 25.sp,
                    fontFamily = FontFamily(Font(R.font.roboto_medium)),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    lineHeight = 26.sp,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = subText,
                    fontSize = 16.sp,
                    fontFamily = FontFamily(Font(R.font.roboto_regular)),
                    color = Color.Gray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}


data class DashboardItem(
    val title: String,
    val iconRes: Int,
    val onClick: () -> Unit
)

@Composable
fun HeathBlock() {
    var selectedOption by remember { mutableStateOf("Only me") }

    val context = LocalContext.current

    val options = listOf(
        "Only me" to R.drawable.man,
        "Me & my spouse" to R.drawable.couple,
        "Me, my spouse & 1 child" to R.drawable.familythree,
        "Me, my spouse & 2 children" to R.drawable.familyfour
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 15.dp, vertical = 10.dp)
    ) {
        Text(
            text = "Whom do you want to insure?",
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            modifier = Modifier.padding(bottom = 10.dp)
        )

        options.forEach { (label, iconRes) ->
            val isSelected = selectedOption == label
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .border(
                        width = 1.dp,
                        color = if (isSelected) ButtonColor else imagebg,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (isSelected) ButtonColor.copy(alpha = 0.1f) else Color.White)
                    .clickable { selectedOption = label }
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = isSelected,
                    onClick = { selectedOption = label },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = ButtonColor,
                        unselectedColor = Color.Gray
                    )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = label,
                    fontSize = 14.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = label,
                    modifier = Modifier.size(45.dp),
                    tint = Color.Unspecified
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.End // 👈 aligns button to right corner
        ) {
            Button(
                onClick = {
                    val intent = Intent(context, AgeSelectionActivity::class.java)
                    context.startActivity(intent)
                },
                modifier = Modifier.height(45.dp), // 👈 only as wide as text
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ButtonColor)
            ) {
                Text("Next", fontSize = 14.sp, color = Color.White)
            }
        }
    }
}

@Composable
fun CarBlock() {
    val context = LocalContext.current

    var carList by remember { mutableStateOf<List<CarPolicyData>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    // 🔹 Fetch data once when composable is launched
    LaunchedEffect(Unit) {
        try {
            val token = TokenDataStore.getToken(context)
            val response = withContext(Dispatchers.IO) {
                RetrofitInstance.api.getCars("Bearer $token")
            }
            if (response.isSuccessful && response.body() != null) {
                carList = response.body()?.data ?: emptyList()
            } else {
                Toast.makeText(context, "Failed to fetch cars", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
        } finally {
            isLoading = false
        }
    }

    // ✅ UI Part
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 15.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // existing input box + button (unchanged)
        var inputText by remember { mutableStateOf("") }
        var borderColor by remember { mutableStateOf(ButtonColor) }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp)
                .border(1.dp, borderColor, RoundedCornerShape(8.dp))
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp))
                    .background(ButtonColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.india_plate),
                    contentDescription = "icon",
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }

            BasicTextField(
                value = inputText,
                onValueChange = {
                    inputText = it
                    borderColor = ButtonColor
                },
                singleLine = true,
                textStyle = TextStyle(fontSize = 14.sp, color = Color.Black),
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 12.dp, horizontal = 8.dp),
                decorationBox = { innerTextField ->
                    Box {
                        if (inputText.isEmpty()) {
                            Text(
                                text = "Enter your vehicle number",
                                fontSize = 14.sp,
                                color = Color.Gray
                            )
                        }
                        innerTextField()
                    }
                }
            )
        }

        Button(
            onClick = {
                if (inputText.isEmpty()) {
                    borderColor = Color.Red
                } else {
                    val intent = Intent(context, CarDetailsPage::class.java).apply {
                        putExtra("bike_name", "Mahindra Bolero Power Plus ZLX 1493CC Diesel")
                        putExtra("vehicle_number", inputText)
                    }
                    context.startActivity(intent)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .height(50.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ButtonColor)
        ) {
            Text("Check Status & Get quotes for free", fontSize = 14.sp, color = Color.White)
        }

        Text(
            text = "Don't remember car number?",
            fontSize = 13.sp,
            color = ButtonColor,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
        )
    }

    Spacer(modifier = Modifier.height(30.dp))

    Text(
        text = "Your Policies",
        color = Color.Black,
        fontFamily = FontFamily(Font(R.font.roboto_medium)),
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(15.dp)
    )

    Spacer(modifier = Modifier.width(10.dp))

    // ✅ Show progress or car list
    if (isLoading) {
        CircularProgressIndicator()
    } else if (carList.isEmpty()) {
        Text(
            text = "No cars found.",
            color = Color.Gray,
            modifier = Modifier.padding(16.dp)
        )
    } else {
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 15.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(carList) { car ->
                CarPolicyCard(
                    name = car.vehicle_brand ?: "Unknown",
                    number = car.vehicle_number ?: "N/A",
                    year = car.registration_year ?: "-",
                    policyapplicationdetailid = car.policyapplicationdetail_id ?: -1
                )
            }
        }
    }
}


@Composable
fun BikeBlock() {
    val context = LocalContext.current

    var bikeList by remember { mutableStateOf<List<CarPolicyData>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    // 🔹 Fetch data once when composable is launched
    LaunchedEffect(Unit) {
        try {
            val token = TokenDataStore.getToken(context)
            val response = withContext(Dispatchers.IO) {
                RetrofitInstance.api.getBikes("Bearer $token")
            }
            if (response.isSuccessful && response.body() != null) {
                bikeList = response.body()?.data ?: emptyList()
            } else {
                Toast.makeText(context, "Failed to fetch bikes", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
        } finally {
            isLoading = false
        }
    }

    // ✅ UI Part
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 15.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // existing input box + button (unchanged)
        var inputText by remember { mutableStateOf("") }
        var borderColor by remember { mutableStateOf(ButtonColor) }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp)
                .border(1.dp, borderColor, RoundedCornerShape(8.dp))
                .clip(RoundedCornerShape(8.dp))
                .background(Color.White),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left Icon with ButtonColor background
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp))
                    .background(ButtonColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.india_plate),
                    contentDescription = "icon",
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }

            // Editable TextField
            BasicTextField(
                value = inputText,
                onValueChange = {
                    inputText = it
                    borderColor = ButtonColor // reset border when typing
                },
                singleLine = true,
                textStyle = TextStyle(fontSize = 14.sp, color = Color.Black),
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 12.dp, horizontal = 8.dp),
                decorationBox = { innerTextField ->
                    Box {
                        if (inputText.isEmpty()) {
                            Text(
                                text = "Enter your vehicle number",
                                fontSize = 14.sp,
                                color = Color.Gray
                            )
                        }
                        innerTextField()
                    }
                }
            )
        }

        // "Check Status" Button
        Button(
            onClick = {
                if (inputText.isEmpty()) {
                    borderColor = Color.Red // 🔹 Show red border
                } else {
                    val intent = Intent(context, BikeDetailsPage::class.java).apply {
                        putExtra("bike_name", "Royal Enfield HUNTER 350")
                        putExtra("vehicle_number", inputText) // 🔹 use entered value
                    }
                    context.startActivity(intent)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .height(50.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ButtonColor)
        ) {
            Text("Check Status & Get quotes for free", fontSize = 14.sp, color = Color.White)
        }

        // Simple Text Below (center aligned)
        Text(
            text = "Don't remember car number?",
            fontSize = 13.sp,
            color = ButtonColor,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp)
        )
    }

    Spacer(modifier = Modifier.height(30.dp))

    Text(
        text = "Your Policies",
        color = Color.Black,
        fontFamily = FontFamily(Font(R.font.roboto_medium)),
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(15.dp)
    )

    Spacer(modifier = Modifier.width(10.dp))


    // ✅ Show progress or car list
    if (isLoading) {
        CircularProgressIndicator()
    } else if (bikeList.isEmpty()) {
        Text(
            text = "No bikes found.",
            color = Color.Gray,
            modifier = Modifier.padding(16.dp)
        )
    } else {
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 15.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(bikeList) { bike ->
                PolicyCard(
                    name = bike.vehicle_brand ?: "Unknown",
                    number = bike.vehicle_number ?: "N/A",
                    year = bike.registration_year ?: "-",
                    policyapplicationdetailid = bike.policyapplicationdetail_id ?: -1
                )
            }
        }
    }
}

@Composable
fun AccidentBlock() {
    var selectedIndex by remember { mutableStateOf(-1) } // -1 means none selected

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(horizontal = 15.dp, vertical = 10.dp)
    ) {
        // 🔹 Banner Image at top
        Image(
            painter = painterResource(id = R.drawable.accident_bg),
            contentDescription = "Accident Insurance Banner",
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Section Title
        Text(
            text = "Select cover amount",
            color = Color.Black,
            fontFamily = FontFamily(Font(R.font.roboto_medium)),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(15.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // ✅ Four equal-size cards in a row
        val options = listOf(
            "5 Lakhs" to "₹249",
            "3 Lakhs" to "₹144",
            "2 Lakhs" to "₹96",
            "1 Lakh" to "₹48"
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 15.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            options.forEachIndexed { index, (heading, subheading) ->
                val isSelected = index == selectedIndex

                Box(modifier = Modifier.weight(1f)) {
                    ElevatedCard(
                        onClick = { selectedIndex = index },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .border(
                                width = 1.dp,
                                color = if (isSelected) ButtonColor else Color.LightGray,
                                shape = RoundedCornerShape(12.dp)
                            ),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.elevatedCardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = heading,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) ButtonColor else Color.Black
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = subheading,
                                fontSize = 13.sp,
                                color = if (isSelected) ButtonColor else Color.Black
                            )
                        }
                    }

                    // 🔹 Badge for "Recommended" on 5 Lakhs
                    if (index == 0) {
                        Text(
                            text = "Recommend",
                            color = Color.Black,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .offset(y = (-10).dp) // moves it above card safely
                                .background(
                                    color = Orange,
                                    shape = RoundedCornerShape(4.dp)
                                )
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Get full coverage for 1 year | Check Plan Details > ",
            color = Color.Black,
            fontFamily = FontFamily(Font(R.font.roboto_medium)),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,   // 🔹 aligns text inside its width
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp)
        )

        Button(
            onClick = { /* handle click */ },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .height(50.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ButtonColor)
        ) {
            Text("PROCEED", fontSize = 16.sp, color = Color.White)
        }

        Spacer(modifier = Modifier.height(22.dp))

    }
}


@Composable
fun PolicyCard(name: String, number: String, year: String, policyapplicationdetailid: Int) {
    val context = LocalContext.current

    ElevatedCard(
        modifier = Modifier
            .width(390.dp)
            .wrapContentHeight()
            .padding(horizontal = 2.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .clickable {
                    val intent = Intent(context, BikePolicyDetailsActivity::class.java)
                    intent.putExtra("detail_id", policyapplicationdetailid)  // send id or parameter as needed
                    context.startActivity(intent)
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Left side - Icon + Texts
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.bike_ins),
                    contentDescription = "Policy Icon",
                    modifier = Modifier.size(32.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Column {
                    Text(
                        text = name,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = number,
                        fontSize = 14.sp,
                        color = Color.LightGray
                    )
                    Text(
                        text = year,
                        fontSize = 12.sp,
                        color = Orange
                    )
                }
            }

            // Right side - Trailing Icon
            Icon(
                painter = painterResource(id = R.drawable.rightarrow),
                contentDescription = "icon",
                modifier = Modifier.size(22.dp)
            )
        }
    }
}

@Composable
fun CarPolicyCard(name: String, number: String, year: String, policyapplicationdetailid: Int) {
    val context = LocalContext.current

    ElevatedCard(
        modifier = Modifier
            .width(390.dp)
            .wrapContentHeight()
            .padding(horizontal = 2.dp)
            .clickable {
                val intent = Intent(context, CarPolicyDetailsActivity::class.java)
                intent.putExtra("detail_id", policyapplicationdetailid)  // send id or parameter as needed
                context.startActivity(intent)
            },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.car_ins),
                    contentDescription = "Policy Icon",
                    modifier = Modifier.size(32.dp)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Column {
                    Text(
                        text = name,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = number,
                        fontSize = 14.sp,
                        color = Color.LightGray
                    )
                    Text(
                        text = "Registered: $year",
                        fontSize = 12.sp,
                        color = Orange
                    )
                }
            }

            Icon(
                painter = painterResource(id = R.drawable.rightarrow),
                contentDescription = "icon",
                modifier = Modifier.size(22.dp)
            )
        }
    }
}


// ✅ Sample Data Model
data class PolicyData(
    val name: String,
    val number: String,
    val expiry: String
)


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    InsuranceApplicationTheme {
        val navController = rememberNavController()
        Greeting(name = "Preview User", navController = navController)
    }
}


@Composable
fun StatusBarColor(color: Color) {
    val view = LocalView.current
    val darkTheme = isSystemInDarkTheme()

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = color.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
        }
    }
}