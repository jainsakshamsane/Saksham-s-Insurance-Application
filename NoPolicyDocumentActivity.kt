package com.app.insuranceapplication.screens

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.PolicyData
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.AppMain
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.Textone
import com.app.insuranceapplication.screens.ui.theme.textname
import com.app.insuranceapplication.ui.theme.InsuranceApplicationTheme
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.launch

class NoPolicyDocumentActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                PolicyDocumentScreen()
            }
        }
    }
}

@Composable
fun PolicyDocumentScreen() {
    var selectedFileUri by remember { mutableStateOf<Uri?>(null) }
    var selectedFileName by remember { mutableStateOf("Upload Document") }
    val context = LocalContext.current
    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            selectedFileUri = it
            val fileName = uri.lastPathSegment?.substringAfterLast("/") ?: "Selected Document"
            selectedFileName = fileName
        }
    }

    // 🔹 Replace Column with LazyColumn
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(16.dp)
            .statusBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            // Top bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.leftarrow),
                    contentDescription = "Back",
                    modifier = Modifier
                        .size(20.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { (context as? Activity)?.finish() }
                )

                Image(
                    painter = painterResource(R.drawable.leftarrow),
                    contentDescription = "Help",
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // File preview section
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(Color.White, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (selectedFileUri != null) {
                    val type = context.contentResolver.getType(selectedFileUri!!)
                    if (type != null && type.startsWith("image/")) {
                        AsyncImage(
                            model = selectedFileUri,
                            contentDescription = "Selected Image",
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                painter = painterResource(R.drawable.download),
                                contentDescription = "Document",
                                modifier = Modifier.size(48.dp),
                                tint = AppMain
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = selectedFileName, style = textname, color = Color.Gray)
                        }
                    }
                } else {
                    Image(
                        painter = painterResource(R.drawable.icici),
                        contentDescription = "Upload Illustration",
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }

        // 🔹 Policy list section
        item {
            PolicyList()
            Spacer(modifier = Modifier.height(24.dp))
        }

        // 🔹 Other texts and buttons (now visible & scrollable)
        item {
            Text(text = "Add an external policy", style = Heading)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Fetch details from document or enter details manually",
                style = Textone,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(24.dp))

            ElevatedCard(
                onClick = { filePickerLauncher.launch("*/*") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(24.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.about_svgrepo_com),
                        contentDescription = "Upload",
                        modifier = Modifier.size(32.dp),
                        tint = AppMain
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Upload Policy Document",
                        color = AppMain,
                        style = Textone,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "PDF Format, Max size: 25MB",
                        style = textname,
                        color = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = { /* Handle fetch details */ },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = AppMain)
            ) {
                Text(text = "Fetch details", color = Color.White)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Can't find your document? ",
                    style = textname,
                    color = Color.Gray
                )
                Text(
                    text = "Enter details manually",
                    style = textname,
                    color = AppMain,
                    modifier = Modifier.clickable {
                        context.startActivity(Intent(context, EnterDetailsManuallyActivity::class.java))
                    }
                )
            }

            Spacer(modifier = Modifier.height(50.dp))
        }
    }
}

@Composable
fun PolicyList() {
    val context = LocalContext.current
    var policies by remember { mutableStateOf<List<PolicyData>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    // Fetch API data
    LaunchedEffect(Unit) {
        scope.launch {
            try {
                val token = TokenDataStore.getToken(context)
                val response = RetrofitInstance.api.getPolicyDetails("Bearer $token")
                policies = response.data
                isLoading = false
            } catch (e: Exception) {
                errorMessage = e.message
                isLoading = false
            }
        }
    }

    when {
        isLoading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        errorMessage != null -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Error: $errorMessage", color = Color.Red)
            }
        }
        else -> {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                policies.forEach { policy ->
                    PolicyCard(policy) {
                        val intent = Intent(context, PolicyDetailActivity::class.java).apply {
                            putExtra("plan_type", policy.plan_type ?: "")
                            putExtra("username", policy.username ?: "")
                            putExtra("vehicle_number", policy.vehicle_number ?: "")
                            putExtra("registration_year", policy.registration_year ?: "")
                            putExtra("expiry_date", policy.expiry_date ?: "")
                            putExtra("vehicle_model", policy.vehicle_model ?: "")
                            putExtra("vehicle_brand", policy.vehicle_brand ?: "")
                            putExtra("fuel_type", policy.fuel_type ?: "")
                            putExtra("variant", policy.variant ?: "")
                            putExtra("policy_nickname", policy.policy_nickname ?: "")
                            putExtra("insurer_name", policy.insurer_name ?: "")
                        }
                        context.startActivity(intent)
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}


@Composable
fun PolicyCard(policy: PolicyData, onClick: () -> Unit) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = policy.plan_type ?: "Unknown Plan",
                style = MaterialTheme.typography.titleMedium,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Username: ${policy.username ?: "N/A"}",
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Vehicle: ${policy.vehicle_brand ?: "N/A"}",
                color = Color.Gray
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PolicyDocumentPreview() {
    InsuranceApplicationTheme {
        PolicyDocumentScreen()
    }
}
