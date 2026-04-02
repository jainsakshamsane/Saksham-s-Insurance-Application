package com.app.insuranceapplication.screens

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.app.insuranceapplication.ApiService.RetrofitInstance
import com.app.insuranceapplication.Models.UserDocument
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.capaceedge.utils.TokenDataStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull

class MyDocumentsScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InsuranceApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyDocumentsScreenContent(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MyDocumentsScreenContent(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var documentList by remember { mutableStateOf<List<UserDocument>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Fetch API
    LaunchedEffect(Unit) {
        coroutineScope.launch(Dispatchers.IO) {
            try {
                val token = TokenDataStore.getToken(context)
                val bearer = "Bearer $token"
                val response = RetrofitInstance.api.getUserDocuments(bearer)
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful && response.body()?.status == "success") {
                        documentList = response.body()?.data ?: emptyList()
                    } else {
                        errorMessage = response.body()?.message ?: "Something went wrong"
                    }
                    isLoading = false
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    errorMessage = e.message
                    isLoading = false
                }
            }
        }
    }

    // ---------------- UI ----------------
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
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

            Icon(
                painter = painterResource(R.drawable.phone),
                contentDescription = "Help",
                modifier = Modifier.size(20.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        Text("My Documents", style = Heading, modifier = Modifier.padding(start = 5.dp))
        Spacer(modifier = Modifier.height(16.dp))

        when {
            isLoading -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }

            errorMessage != null -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Error: $errorMessage", color = Color.Red)
            }

            documentList.isEmpty() -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No documents found")
            }

            else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(documentList) { doc ->
                    var isEditing by remember { mutableStateOf(false) }
                    var fileUri by remember { mutableStateOf<String?>(null) }
                    val context = LocalContext.current
                    val coroutineScope = rememberCoroutineScope()

                    // File picker launcher
                    val launcher = rememberLauncherForActivityResult(
                        contract = ActivityResultContracts.GetContent()
                    ) { uri ->
                        fileUri = uri?.toString()
                        if (uri != null) {
                            Toast.makeText(context, "File selected successfully", Toast.LENGTH_SHORT).show()
                        }
                    }

                    // Card wrapper
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color.White)
                            .padding(12.dp)
                    ) {
                        // ✅ Single Row for Edit + Delete icons
                        Row(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(6.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            // ✏️ Edit icon
                            Icon(
                                painter = painterResource(R.drawable.edit_pencil),
                                contentDescription = "Edit",
                                tint = Color.Gray,
                                modifier = Modifier
                                    .size(20.dp)
                                    .clickable { isEditing = !isEditing }
                            )

                            // 🗑️ Delete icon
                            Icon(
                                painter = painterResource(R.drawable.delete),
                                contentDescription = "Delete",
                                tint = Color.Red,
                                modifier = Modifier
                                    .size(20.dp)
                                    .clickable {
                                        coroutineScope.launch(Dispatchers.IO) {
                                            try {
                                                val token = TokenDataStore.getToken(context)
                                                val bearer = "Bearer $token"
                                                val response = RetrofitInstance.api.deleteDocument(bearer, doc.id)

                                                withContext(Dispatchers.Main) {
                                                    if (response.isSuccessful && response.body()?.status == "success") {
                                                        Toast.makeText(context, "Document deleted successfully", Toast.LENGTH_SHORT).show()
                                                        documentList = documentList.filter { it.id != doc.id }
                                                    } else {
                                                        Toast.makeText(
                                                            context,
                                                            response.body()?.message ?: "Failed to delete document",
                                                            Toast.LENGTH_SHORT
                                                        ).show()
                                                    }
                                                }
                                            } catch (e: Exception) {
                                                withContext(Dispatchers.Main) {
                                                    Toast.makeText(context, e.message, Toast.LENGTH_SHORT).show()
                                                }
                                            }
                                        }
                                    }
                            )
                        }

                        // Main document info
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                AsyncImage(
                                    model = ImageRequest.Builder(LocalContext.current)
                                        .data(R.drawable.file)
                                        .build(),
                                    contentDescription = "Local document image",
                                    modifier = Modifier
                                        .size(80.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                )

                                Spacer(modifier = Modifier.width(12.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text("Name: ${doc.username}", fontSize = 15.sp, color = Color.Black)
                                    Text("Document: ${doc.documents}", fontSize = 14.sp, color = Color.Gray)
                                    Text("Policy ID: ${doc.id}", fontSize = 13.sp, color = Color.Gray)

                                    if (isEditing) {
                                        Spacer(modifier = Modifier.height(8.dp))

                                        // Upload file button
                                        Button(
                                            onClick = { launcher.launch("*/*") },
                                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
                                        ) {
                                            Text("Upload New Document", color = Color.White)
                                        }

                                        Spacer(modifier = Modifier.height(8.dp))

                                        // Save and Cancel buttons
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Button(onClick = {
                                                if (fileUri == null) {
                                                    Toast.makeText(context, "Please select a file", Toast.LENGTH_SHORT).show()
                                                    return@Button
                                                }

                                                coroutineScope.launch(Dispatchers.IO) {
                                                    try {
                                                        val token = TokenDataStore.getToken(context)
                                                        val bearer = "Bearer $token"

                                                        val contentResolver = context.contentResolver
                                                        val uri = android.net.Uri.parse(fileUri)
                                                        val fileName = uri.lastPathSegment ?: "uploaded_file"

                                                        val inputStream = contentResolver.openInputStream(uri)
                                                        val requestBody = inputStream?.readBytes()?.let {
                                                            okhttp3.RequestBody.create(
                                                                "application/octet-stream".toMediaTypeOrNull(), it
                                                            )
                                                        }

                                                        val multipartBody = okhttp3.MultipartBody.Part.createFormData(
                                                            "documents",
                                                            fileName,
                                                            requestBody!!
                                                        )

                                                        // PATCH call
                                                        val response = RetrofitInstance.api.uploadDocument(
                                                            bearer,
                                                            doc.id,
                                                            multipartBody
                                                        )

                                                        withContext(Dispatchers.Main) {
                                                            if (response.isSuccessful && response.body()?.status == "success") {
                                                                Toast.makeText(context, "Document updated successfully", Toast.LENGTH_SHORT).show()
                                                                isEditing = false
                                                                fileUri = null

                                                                val refreshedDocs = RetrofitInstance.api.getUserDocuments(bearer)
                                                                if (refreshedDocs.isSuccessful) {
                                                                    documentList = refreshedDocs.body()?.data ?: documentList
                                                                }
                                                            } else {
                                                                Toast.makeText(context, "Upload failed: ${response.body()?.message}", Toast.LENGTH_SHORT).show()
                                                            }
                                                        }
                                                    } catch (e: Exception) {
                                                        withContext(Dispatchers.Main) {
                                                            Toast.makeText(context, e.message, Toast.LENGTH_SHORT).show()
                                                        }
                                                    }
                                                }
                                            }) {
                                                Text("Save")
                                            }

                                            Button(
                                                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                                                onClick = {
                                                    isEditing = false
                                                    fileUri = null
                                                }
                                            ) {
                                                Text("Cancel", color = Color.White)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMyDocumentsScreen() {
    InsuranceApplicationTheme {
        MyDocumentsScreenContent()
    }
}
