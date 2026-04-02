package com.app.insuranceapplication.screens.policy

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.motionEventSpy
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.HealthData
import com.app.insuranceapplication.Models.HealthPolicyData
import com.app.insuranceapplication.Models.PolicyTypeRequest
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.AutopayActivity
import com.app.insuranceapplication.screens.CarDetailsPage
import com.app.insuranceapplication.screens.HealthInsuranceDetailsPage
import com.app.insuranceapplication.screens.InsuranceProductActivity
import com.app.insuranceapplication.screens.NoPoliciesActivity
import com.app.insuranceapplication.screens.policy.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.ButtonColor
import com.app.insuranceapplication.screens.ui.theme.FontSize14
import com.app.insuranceapplication.screens.ui.theme.Orange
import com.app.insuranceapplication.screens.ui.theme.Padding1
import com.app.insuranceapplication.screens.ui.theme.Padding10
import com.app.insuranceapplication.screens.ui.theme.Padding12
import com.app.insuranceapplication.screens.ui.theme.Padding15
import com.app.insuranceapplication.screens.ui.theme.Padding20
import com.app.insuranceapplication.screens.ui.theme.Padding6
import com.app.insuranceapplication.screens.ui.theme.Size16
import com.app.insuranceapplication.screens.ui.theme.white
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

class Policies : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting8(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting8(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var healthList by remember { mutableStateOf<List<HealthPolicyData>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        try {
            val token = TokenDataStore.getToken(context)
            val response = RetrofitInstance.api.getHealthData("Bearer $token")

            if (response.isSuccessful) {
                // Use elvis to convert nullable List<?> to non-null List<>
                healthList = response.body()?.data ?: emptyList()
            } else {
                Toast.makeText(context, "Failed to fetch data", Toast.LENGTH_SHORT).show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Error: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
        } finally {
            isLoading = false
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(modifier = Modifier.fillMaxSize().padding(bottom = 60.dp)) {
            // Header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(15.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        painter = painterResource(R.drawable.loginscreen),
                        contentDescription = null,
                        modifier = Modifier.size(45.dp)
                    )

                    // Right side (icons grouped together)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Image(
                            painter = painterResource(R.drawable.call_message),
                            contentDescription = null,
                            modifier = Modifier.size(35.dp)
                        )
                    }
                }
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(vertical = 10.dp) // optional spacing inside
                ) {
                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Your Policies",
                        color = Color.Black,
                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                        fontSize = 30.sp,
                        modifier = Modifier.padding(start = 15.dp, end = 15.dp)
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = "Manage your insurance policies & renewals",
                        color = Color.LightGray,
                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                        fontSize = 14.sp,
                        modifier = Modifier.padding(start = 15.dp, end = 15.dp)
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            item {
                var inputText by remember { mutableStateOf("") }
                var borderColor by remember { mutableStateOf(ButtonColor) }
                var isLoading by remember { mutableStateOf(false) }

                val context = LocalContext.current
                val coroutineScope = rememberCoroutineScope()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = Padding6, horizontal = Padding15)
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
                                        text = "Enter Policytype",
                                        fontSize = 14.sp,
                                        color = Color.Gray
                                    )
                                }
                                innerTextField()
                            }
                        }
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {
                        // Validate
                        if (inputText.isBlank()) {
                            borderColor = Color.Red
                            Toast.makeText(
                                context,
                                "Please enter a policy type name",
                                Toast.LENGTH_SHORT
                            ).show()
                            return@Button
                        }

                        // Launch coroutine to call API
                        coroutineScope.launch(Dispatchers.IO) {
                            try {
                                withContext(Dispatchers.Main) { isLoading = true }

                                val token =
                                    TokenDataStore.getToken(context) // returns raw token string
                                val bearer = "Bearer $token"
                                val requestBody = PolicyTypeRequest(name = inputText.trim())

                                val response =
                                    RetrofitInstance.api.createPolicyType(bearer, requestBody)

                                withContext(Dispatchers.Main) {
                                    isLoading = false
                                    if (response.isSuccessful && response.body() != null && response.body()!!.status == "success") {
                                        val created = response.body()!!.data
                                        Toast.makeText(
                                            context,
                                            "Created: ${created.name} (id=${created.id})",
                                            Toast.LENGTH_LONG
                                        ).show()

                                        // Clear input and reset border
                                        inputText = ""
                                        borderColor = ButtonColor

                                    } else {
                                        // API returned error body or non-success status
                                        val message = response.body()?.message
                                            ?: "Server error: ${response.code()}"
                                        Toast.makeText(
                                            context,
                                            "Failed: $message",
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                }
                            } catch (e: Exception) {
                                withContext(Dispatchers.Main) {
                                    isLoading = false
                                    Toast.makeText(
                                        context,
                                        "Network error: ${e.message}",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Padding15)
                        .padding(bottom = Padding15)
                        .height(50.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ButtonColor)
                ) {
                    Text("Add", fontSize = 14.sp, color = Color.White)
                }

                // Optional: show a simple loading indicator
                if (isLoading) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
            }

            item {
                var selectedFileUri by remember { mutableStateOf<Uri?>(null) }
                var fileName by remember { mutableStateOf("") }
                var borderColor by remember { mutableStateOf(Color(0xFF1976D2)) } // ButtonColor
                var isLoading by remember { mutableStateOf(false) }

                val context = LocalContext.current
                val coroutineScope = rememberCoroutineScope()

                // File picker launcher
                val filePickerLauncher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.GetContent()
                ) { uri ->
                    if (uri != null) {
                        selectedFileUri = uri
                        fileName = uri.lastPathSegment ?: "selected_file"
                        Toast.makeText(context, "File attached: $fileName", Toast.LENGTH_SHORT)
                            .show()
                    }
                }

                // UI layout
                Column(modifier = Modifier.fillMaxWidth()) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp, horizontal = 15.dp)
                            .border(1.dp, borderColor, RoundedCornerShape(8.dp))
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color.White)
                            .clickable { filePickerLauncher.launch("*/*") }, // open file chooser
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(topStart = 8.dp, bottomStart = 8.dp))
                                .background(Color(0xFF1976D2)), // ButtonColor
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.india_plate),
                                contentDescription = "icon",
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .padding(vertical = 12.dp, horizontal = 8.dp)
                        ) {
                            Text(
                                text = if (fileName.isNotEmpty()) fileName else "Upload your document",
                                fontSize = 14.sp,
                                color = if (fileName.isNotEmpty()) Color.Black else Color.Gray
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = {
                            if (selectedFileUri == null) {
                                borderColor = Color.Red
                                Toast.makeText(
                                    context,
                                    "Please select a document first",
                                    Toast.LENGTH_SHORT
                                ).show()
                                return@Button
                            }

                            coroutineScope.launch(Dispatchers.IO) {
                                try {
                                    withContext(Dispatchers.Main) { isLoading = true }

                                    val token = TokenDataStore.getToken(context)
                                    val bearer = "Bearer $token"

                                    val inputStream =
                                        context.contentResolver.openInputStream(selectedFileUri!!)
                                    val tempFile = File(context.cacheDir, "upload_temp_file")
                                    tempFile.outputStream().use { output ->
                                        inputStream?.copyTo(output)
                                    }

                                    val requestBody = tempFile
                                        .asRequestBody("application/octet-stream".toMediaTypeOrNull())

                                    val multipartBody = MultipartBody.Part.createFormData(
                                        "document",
                                        tempFile.name,
                                        requestBody
                                    )

                                    val response =
                                        RetrofitInstance.api.uploadDocument(bearer, multipartBody)

                                    withContext(Dispatchers.Main) {
                                        isLoading = false
                                        if (response.isSuccessful && response.body()?.status == "success") {
                                            Toast.makeText(
                                                context,
                                                "Uploaded successfully",
                                                Toast.LENGTH_LONG
                                            ).show()
                                            fileName = ""
                                            selectedFileUri = null
                                            borderColor = Color(0xFF1976D2)
                                        } else {
                                            Toast.makeText(
                                                context,
                                                "Failed: ${response.body()?.message ?: "Server error"}",
                                                Toast.LENGTH_LONG
                                            ).show()
                                        }
                                    }
                                } catch (e: Exception) {
                                    withContext(Dispatchers.Main) {
                                        isLoading = false
                                        Toast.makeText(
                                            context,
                                            "Error: ${e.message}",
                                            Toast.LENGTH_LONG
                                        ).show()
                                    }
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 15.dp)
                            .padding(bottom = 15.dp)
                            .height(50.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
                    ) {
                        Text("Upload", fontSize = 14.sp, color = Color.White)
                    }

                    if (isLoading) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(
                            modifier = Modifier.fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }
            }

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(horizontal = Padding15)
                        .padding(bottom = Padding20)
                        .clip(RoundedCornerShape(Padding12))
                        .clickable {
                            // Navigate to AutopayActivity
                            context.startActivity(
                                Intent(context, NoPoliciesActivity::class.java)
                            )
                        }
                    // Clip ripple to rounded shape
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.White)
                            .dashedBordereffect(
                                strokeWidth = Padding1,
                                color = Color.Gray,
                                cornerRadius = Padding12
                            ),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(Padding20),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            // Left side - Icon + Texts
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Image(
                                    painter = painterResource(id = R.drawable.accident_ins),
                                    contentDescription = "Policy Icon",
                                    modifier = Modifier.size(32.dp)
                                )

                                Spacer(modifier = Modifier.width(10.dp))

                                Column {
                                    Text(
                                        text = "No policies found",
                                        fontSize = 14.sp,
                                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                        fontWeight = FontWeight.Bold,
                                        color = Color.Black
                                    )
                                    Text(
                                        text = "Explore plans to protect your family & assets",
                                        fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                        fontSize = 12.sp,
                                        color = Color.LightGray
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // ✅ Display cards if data available
            if (isLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            } else if (healthList.isNotEmpty()) {
                items(healthList) { policy ->
                    HealthPolicyCard(policy) { id ->
                        val intent = Intent(context, HealthInsuranceDetailsPage::class.java)
                        intent.putExtra("detail_id", id)
                        context.startActivity(intent)
                    }
                }
            }

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Image(
                        painter = painterResource(R.drawable.best_offers),
                        contentDescription = null,
                        modifier = Modifier.size(150.dp)
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(10.dp))
            }

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    // Background Image
                    Image(
                        painter = painterResource(R.drawable.icici),
                        contentDescription = null,
                        modifier = Modifier.size(300.dp)
                    )

                    // Button overlay at bottom center of the image
                    Box(
                        modifier = Modifier
                            .size(300.dp), // same size as image
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        Button(
                            onClick = {
                                context.startActivity(
                                    Intent(context, InsuranceProductActivity::class.java)
                                )
                            },
                            modifier = Modifier
                                .width(160.dp)
                                .padding(bottom = 20.dp)
                                .height(40.dp),
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                        ) {
                            Text(
                                "View plans >",
                                fontFamily = FontFamily(Font(R.font.roboto_medium)),
                                fontSize = 14.sp,
                                color = Color.Black
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(30.dp))
            }

            item {
                Text(
                    text = "Latest offers ---- ",
                    color = Color.Black,
                    fontFamily = FontFamily(Font(R.font.roboto_medium)),
                    fontSize = 14.sp,
                    modifier = Modifier.padding(start = 15.dp, end = 15.dp)
                )
            }

            item {
                Spacer(modifier = Modifier.height(10.dp))
            }

            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp, bottom = 40.dp), // add spacing
                    contentAlignment = Alignment.Center
                ) {
                    ElevatedCard(
                        modifier = Modifier
                            .width(390.dp)
                            .wrapContentHeight(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
                        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.insurance_health),
                            contentDescription = "Policy Image",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .padding(12.dp),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HealthPolicyCard(
    policy: HealthPolicyData,
    onClick: (Int) -> Unit   // send ID back to parent screen
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 15.dp, vertical = 8.dp)
            .clickable {
                policy.policyapplicationdetail_id?.let { onClick(it) }
            },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(15.dp)) {
            Text(
                text = policy.username ?: "Unknown User",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Plan: ${policy.plan_type_name ?: "N/A"}")
            Text(text = "Gender: ${policy.gender ?: "-"}")

            val member = policy.members?.firstOrNull()
            if (member?.name != null) {
                Spacer(modifier = Modifier.height(6.dp))
                Text("Member: ${member.name} (${member.relation})")
            }
        }
    }
}

fun Modifier.dashedBordereffect(
    strokeWidth: Dp = 1.dp,
    color: Color = Color.Gray,
    cornerRadius: Dp = 12.dp,
    dashLength: Float = 10f,
    gapLength: Float = 10f
): Modifier = this.then(
    Modifier.drawBehind {
        val stroke = Stroke(
            width = strokeWidth.toPx(),
            pathEffect = PathEffect.dashPathEffect(
                floatArrayOf(dashLength, gapLength),
                phase = 0f
            )
        )

        val width = size.width
        val height = size.height
        val corner = CornerRadius(
            x = cornerRadius.toPx(),
            y = cornerRadius.toPx()
        )

        drawRoundRect(
            color = color,
            topLeft = Offset(0f, 0f),
            size = Size(width, height),
            style = stroke,
            cornerRadius = corner
        )
    }
)


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    InsuranceApplicationTheme {
        Greeting8()
    }
}