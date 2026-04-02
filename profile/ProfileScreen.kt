package com.app.insuranceapplication.screens.profile
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.LogoutRequest
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.AboutUsActivity
import com.app.insuranceapplication.screens.AddBankDetailsActivity
import com.app.insuranceapplication.screens.AutopayActivity
import com.app.insuranceapplication.screens.MyDocumentsScreen
import com.app.insuranceapplication.screens.MyPolicyActivity
import com.app.insuranceapplication.screens.ServiceRequestActivity
import com.app.insuranceapplication.screens.ServiceRequestScreen
import com.app.insuranceapplication.screens.SupportPageActivity
import com.app.insuranceapplication.screens.TermsofUseActivity
import com.app.insuranceapplication.screens.UserProfileActivity
import com.app.insuranceapplication.screens.login.LoginScreen
import com.app.insuranceapplication.screens.profile.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.textname
import com.app.insuranceapplication.screens.ui.theme.textname2
import com.app.insuranceapplication.screens.ui.theme.white
import com.app.insuranceapplication.screens.profile.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.textname
import com.app.insuranceapplication.screens.ui.theme.textname2
import com.capaceedge.utils.TokenDataStore
import com.google.accompanist.pager.*
import kotlinx.coroutines.InternalCoroutinesApi
import kotlinx.coroutines.launch

class ProfileScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InsuranceApplicationTheme {
                ProfileUI()
            }
        }
    }
}
@OptIn(ExperimentalPagerApi::class)
@Composable
fun ProfileUI() {
    val context = LocalContext.current
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var userName by remember { mutableStateOf("") }
    var bankName by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        try {
            val token = TokenDataStore.getToken(context)
            val response = RetrofitInstance.api.getBankDetails("Bearer $token")
            if (response.isSuccessful) {
                val bankDetails = response.body()?.data?.firstOrNull()
                if (bankDetails != null) {
                    userName = bankDetails.user_name
                    bankName = bankDetails.bank_name
                }
                errorMessage = null
            } else {
                errorMessage = "Failed: ${response.code()} - ${response.message()}"
            }
        } catch (e: Exception) {
            errorMessage = "Error: ${e.localizedMessage}"
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(ButtonColor)
                .padding(15.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = if (userName.isNotEmpty()) "Hello, $userName!" else "Hello!",
                    color = Color.White,
                    fontFamily = FontFamily(Font(R.font.roboto_medium)),
                    fontSize = 20.sp
                )

                Row {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notifications",
                        tint = Color.White,
                        modifier = Modifier.padding(end = 16.dp)
                    )
                    Icon(
                        painter = painterResource(id = R.drawable.profile),
                        contentDescription = "Profile",
                        tint = Color.White,
                        modifier = Modifier.clickable {
                            val intent = Intent(context, UserProfileActivity::class.java)
                            context.startActivity(intent)
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        when {
            bankName.isNotEmpty() -> {
                BankQRCard(
                    bank = BankQR(bankName, R.drawable.qrcode),
                    bankName = bankName
                )
            }
            errorMessage != null -> {
                Text(
                    text = errorMessage ?: "Error",
                    color = Color.Red,
                    modifier = Modifier.padding(16.dp)
                )
            }
            else -> {
                Text(
                    text = "Loading Bank QR...",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        // Payment methods
        SectionTitle("Payment methods")
        PaymentMethodsGrid()

        // Payment settings
        SectionTitle("Payment settings")
        PaymentSettingsGrid()

        // Settings & Preferences
        // Settings & Preferences
        SectionTitle("Settings and preferences")
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White), // White background
            elevation = CardDefaults.cardElevation(0.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Settings, // or painterResource(R.drawable.ic_settings)
                        contentDescription = "App settings",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("App settings", style = textname2)
                }

                Spacer(Modifier.height(10.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Lock, // or painterResource(R.drawable.ic_lock)
                            contentDescription = "Screen lock",
                            tint = Color.Gray,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Screen lock", style = textname2)
                    }

                    Switch(checked = false, onCheckedChange = {},    modifier = Modifier.scale(0.8f) // reduce size (0.8 = 80% of original)
                    )
                }
            }
        }
        SectionTitle("About")
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White), // White background
            elevation = CardDefaults.cardElevation(0.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        // Navigate to AutopayActivity
                        context.startActivity(
                            Intent(context, ServiceRequestActivity()::class.java)
                        )
                    }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.privacy_protect_safe_svgrepo_com),
                        contentDescription = "Privacy policy",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Privacy policy", style = textname2)
                }
                Spacer(Modifier.height(18.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        // Navigate to AutopayActivity
                        context.startActivity(
                            Intent(context, MyPolicyActivity()::class.java)
                        )
                    }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.privacy_protect_safe_svgrepo_com),
                        contentDescription = "My policy",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("My policy", style = textname2)
                }

                Spacer(Modifier.height(18.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable {
                        context.startActivity(
                            Intent(context, MyDocumentsScreen::class.java)
                        )
                    }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.service_contract_svgrepo_com),
                        contentDescription = "My documents",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("My documents", style = textname2)
                }

                Spacer(Modifier.height(18.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable {
                        val intent = Intent(context, TermsofUseActivity::class.java)
                        context.startActivity(intent)
                    }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.service_contract_svgrepo_com),
                        contentDescription = "Terms of use",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Terms of use", style = textname2)
                }

                Spacer(Modifier.height(18.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(bottom = 14.dp).clickable {
                        val intent = Intent(context, AboutUsActivity::class.java)
                        context.startActivity(intent)
                    }
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.about_svgrepo_com),
                        contentDescription = "About us",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("About us", style = textname2)
                }
            }
        }

        val coroutineScope = rememberCoroutineScope()
        var isLoading by remember { mutableStateOf(false) }
        var logoutMessage by remember { mutableStateOf<String?>(null) }
        var showLogoutDialog by remember { mutableStateOf(false) }

        if (showLogoutDialog) {
            AlertDialog(
                onDismissRequest = { showLogoutDialog = false },
                title = { Text("Confirm Logout") },
                text = { Text("Are you sure you want to logout?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            showLogoutDialog = false
                            coroutineScope.launch {
                                isLoading = true
                                logoutMessage = null
                                try {
                                    val token = TokenDataStore.getToken(context)
                                    val refreshToken = TokenDataStore.getRefreshToken(context)
                                    val body = LogoutRequest(refresh_token = refreshToken.toString())
                                    val response = RetrofitInstance.api.logout("Bearer $token", body)

                                    if (response.isSuccessful) {
                                        val bodyResponse = response.body()
                                        if (bodyResponse?.status == "success") {
                                            logoutMessage = bodyResponse.message
                                            // Clear tokens and redirect to login
                                            TokenDataStore.clearToken(context)
                                            val intent = Intent(context, LoginScreen::class.java)
                                            intent.flags =
                                                Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                            context.startActivity(intent)
                                        } else {
                                            logoutMessage = bodyResponse?.message ?: "Logout failed."
                                        }
                                    } else {
                                        logoutMessage = "Failed: ${response.code()} - ${response.message()}"
                                    }
                                } catch (e: Exception) {
                                    logoutMessage = "Error: ${e.localizedMessage}"
                                } finally {
                                    isLoading = false
                                }
                            }
                        }
                    ) {
                        Text("Yes")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showLogoutDialog = false }) {
                        Text("No")
                    }
                }
            )
        }

        OutlinedButton(
            onClick = {
                showLogoutDialog = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    color = ButtonColor,
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp
                )
            } else {
                Text("Log out")
            }
        }

        // Optional message below button
        logoutMessage?.let {
            Text(
                text = it,
                color = if (it.contains("success", ignoreCase = true)) Color.Green else Color.Red,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            )
        }

        val context = LocalContext.current
        val version = try {
            val packageInfo = context.packageManager.getPackageInfo(context.packageName, 0)
            packageInfo.versionName ?: "N/A"
        } catch (e: Exception) {
            "N/A"
        }

        Text(
            text = version,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = textname2
        )

        Spacer(Modifier.height(60.dp))

    }
}
data class BankQR(val name: String, val qrRes: Int)

@Composable
fun BankQRCard(
    bank: BankQR,
    bankName: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (bankName.isNotEmpty()) {
                Text(
                    text = bankName,
                    color = Color.Black,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }

            Image(
                painter = painterResource(id = bank.qrRes),
                contentDescription = "QR",
                modifier = Modifier
                    .size(150.dp)
                    .background(Color.LightGray, shape = RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ElevatedActionBox(iconRes = R.drawable.share, label = "Share QR")
                ElevatedActionBox(iconRes = R.drawable.download, label = "Download QR")
            }
        }
    }
}


@Composable
fun ElevatedActionBox(iconRes: Int, label: String) {
    Card(
        modifier = Modifier
            .width(130.dp)
            .height(40.dp)
            .border(1.dp, Color.Gray, RoundedCornerShape(12.dp)),  // Gray border
        shape = RoundedCornerShape(12.dp),

        elevation = CardDefaults.cardElevation(0.dp),

        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = label,
                modifier = Modifier.size(16.dp),
                tint = Color.Black
            )

            Text(
                text = label,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        modifier = Modifier.padding(start = 16.dp, top = 12.dp, bottom = 8.dp)
    )
}
@Composable
fun PaymentMethodsGrid() {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            // First row of payment methods
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // 👉 Bank option (clickable)
                PaymentIcon(
                    "Bank",
                    "account",
                    R.drawable.bank_svgrepo_com,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        val intent = Intent(context, AddBankDetailsActivity::class.java)
                        context.startActivity(intent)
                    }
                )
                PaymentIcon("RuPay","credit card", R.drawable.credit_card_svgrepo_com, modifier = Modifier.weight(1f))
                PaymentIcon("Credit line","", R.drawable.money_card_svgrepo_com, modifier = Modifier.weight(1f))
                PaymentIcon("UPI Lite","", R.drawable.credit_card_svgrepo_com, modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Highlighted Add RuPay Credit card row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFFEAFBF1), // light green background
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.credit_card_svgrepo_com),
                    contentDescription = null,
                    tint = Color(0xFF00C853), // green tint
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Add RuPay credit card on Navi UPI",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.Black
                    )
                    Text(
                        text = "Ease of UPI with your credit card",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }

                Icon(
                    imageVector = Icons.Default.KeyboardArrowRight,
                    contentDescription = null,
                    tint = Color.Black
                )
            }
        }
    }
}
@Composable
fun PaymentSettingsGrid() {
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                PaymentIcon("Payment", "request", R.drawable.info_ins, modifier = Modifier.weight(1f).clickable (
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ){
                    // Navigate to AutopayActivity
                    context.startActivity(
                        Intent(context, SupportPageActivity::class.java)
                    )
                })

                PaymentIcon(
                    "Manage", "autopay", R.drawable.info_ins,
                    modifier = Modifier
                        .weight(1f)
                        .clickable (
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ){
                            // Navigate to AutopayActivity
                            context.startActivity(
                                Intent(context, AutopayActivity::class.java)
                            )
                        }
                )

                PaymentIcon("Self", "transfer", R.drawable.info_ins, modifier = Modifier.weight(1f))
                PaymentIcon("UPI", "number", R.drawable.info_ins, modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                PaymentIcon("Blocked", "users", R.drawable.info_ins, modifier = Modifier.weight(1f))
                PaymentIcon("UPI", "Global", R.drawable.info_ins, modifier = Modifier.weight(1f))
                PaymentIcon("De-register", "", R.drawable.info_ins, modifier = Modifier.weight(1f))
                Spacer(Modifier.weight(1f)) // Empty slot
            }
        }
    }
}
@Composable
fun PaymentIcon(
    title: String,
    title2: String,
    iconRes: Int,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Column(
        modifier = modifier
            .padding(8.dp)
            .clip(RoundedCornerShape(8.dp))
            .clickable(enabled = onClick != null) { onClick?.invoke() },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = title,
            modifier = Modifier
                .size(40.dp)
                .background(Color(0xFFF2F2F2), CircleShape)
                .padding(8.dp),
            tint = Color.Black
        )
        Spacer(Modifier.height(8.dp))
        Text(text = title, style = textname, fontSize = 12.sp,maxLines = 1,
            overflow = TextOverflow.Ellipsis)
        Spacer(Modifier.height(3.dp))
        Text(text = title2, style = textname, fontSize = 12.sp,maxLines = 1,
            overflow = TextOverflow.Ellipsis)
    }
}

