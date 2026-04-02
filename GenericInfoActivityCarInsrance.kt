package com.app.insuranceapplication.screens

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.R
import com.app.insuranceapplication.screens.ui.theme.AppMain
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.textname2

class GenericInfoActivityCarInsurance : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val title = intent.getStringExtra("title") ?: "Info"
        val items = intent.getStringArrayListExtra("items") ?: arrayListOf()

        setContent {
            InsuranceApplicationTheme {
                GenericCarInfoScreen(title, items)
            }
        }
    }
}

// Sub-items for car insurance topics
val subItemDetailsCar = mapOf(
    "Car Insurance Guide" to listOf(
        "Getting Started with Car Insurance",
        "Insurance Coverage and Add-ons"
    ),
    "Buying Car Insurance on PhonePe" to listOf(
        "Benefits of Buying Car Insurance",
        "How do I buy Car Insurance",
        "Details Required to buy Car Insurance",
        "Choose the Right Policy",
        "Premium Calculation"
    )
)

// Descriptions for leaf-level items
val subItemDescriptionsCar = mutableMapOf(
    "Getting Started with Car Insurance" to "Car insurance is a contract between you and the insurer that protects you financially against losses from accidents or theft.",
    "Insurance Coverage and Add-ons" to "Covers damages to your car, third-party liabilities, and additional optional covers like zero depreciation, roadside assistance, etc.",
    "Benefits of Buying Car Insurance" to "Provides financial security, fulfills legal requirements, and ensures peace of mind in case of accidents.",
    "How do I buy Car Insurance" to "You can buy car insurance online by providing car details, selecting coverage, and paying the premium.",
    "Details Required to buy Car Insurance" to "Vehicle registration number, previous policy details, personal information, and KYC documents are required.",
    "Choose the Right Policy" to "Compare plans based on coverage, premium, add-ons, and claim settlement ratio to choose the best policy.",
    "Premium Calculation" to "Premium is calculated based on IDV, car make/model, age, location, NCB, and selected add-ons.",
    "Add-Ons" to "Optional covers you can buy along with your base policy, such as zero depreciation or roadside assistance.",
    "Comprehensive cover" to "A wide policy covering both third-party liability and own damage to your vehicle.",
    "Claim" to "A request raised to the insurer for compensation after an accident or loss.",
    "Cashless claim" to "Repairing your car at network garages without paying upfront, insurer settles directly.",
    "Chassis number" to "Unique identification number of your car, used in insurance and registration.",
    "Claim settlement" to "The process by which the insurer approves and pays for your loss or damage.",
    "Claim settlement ratio" to "Percentage of claims settled by the insurer out of total claims received.",
    "Consumables cover" to "Covers small items like nuts, bolts, engine oil, etc., during repairs.",
    "Deductible" to "The portion of claim amount you must pay before insurer covers the rest.",
    "Endorsement" to "An amendment or addition to your existing insurance policy.",
    "Financial endorsement" to "Changes affecting premium, such as adding a cover or changing IDV.",
    "Non-financial endorsement" to "Changes in policy details that don’t affect premium, e.g., address correction.",
    "Engine Protection" to "Covers repair/replacement cost of your car’s engine parts due to water ingression or leakage.",
    "FNOL" to "First Notice of Loss – the initial report you give to insurer after an accident or loss.",
    "Grace Period" to "Extra time given to renew your policy after expiry without losing continuity benefits.",
    "Insured Declared Value" to "The maximum claim amount your insurer will pay in case of total loss/theft.",
    "Invoice Cover" to "Covers the difference between your car’s insured value and the original invoice value.",
    "Issuance date" to "The date on which your car insurance policy is issued.",
    "KYC" to "Know Your Customer – submission of ID/address proof required for policy issuance.",
    "Loss of Personal Belongings" to "Covers theft or damage of personal items kept in the insured car.",
    "No Claim Bonus" to "Discount on premium for every claim-free year.",
    "NCB Protect Cover" to "Ensures your NCB remains intact even if you make a claim.",
    "Odometer" to "Instrument in your car that shows total distance traveled, often required during claims.",
    "Own Damage (OD) Cover" to "Covers damages to your own car due to accidents, fire, or natural calamities.",
    "Paid Driver Cover" to "Cover providing compensation to paid drivers employed for driving your car.",
    "Passenger Assistance" to "Provides financial protection to passengers in your car in case of accident.",
    "Policy Start Date" to "The date from which your insurance coverage begins.",
    "Premium" to "The amount you pay to buy or renew an insurance policy.",
    "Personal Accident Cover" to "Provides financial support in case of disability or death due to accident.",
    "Registration Certificate (RC)" to "Official document proving vehicle registration with RTO.",
    "Reimbursement claims" to "You pay for repairs first and later get reimbursed by the insurer.",
    "Renewal" to "Extending your insurance policy after it expires to continue coverage.",
    "Self-Inspection" to "Process of uploading car photos for policy renewal without physical inspection.",
    "Third-party Insurance" to "Covers injury, death, or property damage caused to third parties.",
    "Total Loss" to "When the repair cost exceeds the car’s value, insurer declares it a total loss.",
    "Tyre Protection" to "Covers repair/replacement of damaged tyres not due to an accident.",
    "Zero Depreciation" to "Ensures full claim payout without deduction for depreciation on parts.",
    // ---------------- Policy Document and mParivahan ----------------
    "Document Download" to """
Your **policy document** is the official proof of insurance.  
It contains details like policy number, validity, coverage, and terms.  
• You can **download it online** anytime from your insurer’s portal or PhonePe.  
• Keep a **soft copy** in your email or app for emergencies.  
""".trimIndent(),

    "Features of a Policy Document" to """
The policy document is an essential legal contract.  
Key **features include**:  
1. **Policyholder details** – Name, address, contact.  
2. **Vehicle details** – Registration number, chassis number, engine number.  
3. **Coverage details** – Own Damage, Third-Party Liability, Add-ons.  
4. **Premium details** – Amount paid and tax breakup.  
5. **Policy period** – Start and end date.  
""".trimIndent(),

    "mParivahan" to """
The **mParivahan app** (by Govt. of India) lets you store and access your documents digitally.  
Benefits:  
• Carry a **digital RC & Insurance** instead of physical copies.  
• Valid under **Motor Vehicles Act** during checks.  
• Quick and safe access anywhere in India.  
""".trimIndent(),

    "Important dates" to """
Remember these **critical dates** for your insurance:  
• **Policy Start Date** – When your coverage begins.  
• **Policy Expiry Date** – The last valid day of your policy.  
• **Grace Period End Date** – Final date to renew without losing benefits.  
""".trimIndent(),


// ---------------- KYC and Inspection ----------------
    "Why am I asked to complete KYC for Car Insurance" to """
KYC (**Know Your Customer**) is a mandatory requirement by **IRDAI**.  
It helps:  
• Prevent fraud and ensure correct identity.  
• Maintain legal compliance.  
• Provide a smoother claim settlement.  
""".trimIndent(),

    "How do I complete my KYC on PhonePe?" to """
To complete **KYC on PhonePe**:  
1. Open the Car Insurance section.  
2. Upload **ID proof** (Aadhaar, PAN, or Passport).  
3. Upload **Address proof** if required.  
4. Submit and wait for quick verification.  
""".trimIndent(),

    "What is Self-Inspection for Car Insurance?" to """
Self-inspection is a **photo/video check of your car** done by you.  
• Required mostly for **policy renewals** or break-in cases.  
• Ensures insurer verifies the **current condition** of your car.  
""".trimIndent(),

    "By when do I need to submit KYC documents?" to """
You must complete **KYC within 15 days** of buying the policy.  
• Without KYC, your **policy may become invalid**.  
• Submit documents early to avoid claim issues.  
""".trimIndent(),

    "How do I complete the Self-Inspection for my car on PhonePe?" to """
Steps for **Self-Inspection on PhonePe**:  
1. Log into PhonePe → Insurance → Self Inspection.  
2. Upload clear photos/videos of:  
   • Front, rear, and side view of the car.  
   • Chassis number and odometer.  
3. Submit for verification.  
""".trimIndent(),


// ---------------- My Policies ----------------
    "Policy Document and mParivahan" to """
All your policy documents are accessible digitally.  
• Download from **PhonePe app** or insurer portal.  
• Store safely in **mParivahan app** for easy access.  
""".trimIndent(),

    "Changes in Policy Details" to """
You can request corrections in:  
• **Name, Address, or Contact** details.  
• Vehicle details such as chassis or registration number.  
• Add/remove **add-ons**.  
""".trimIndent(),

    "Ownership Transfer" to """
When you sell your car, **ownership transfer** of insurance is mandatory.  
• Buyer gets protection benefits.  
• Seller avoids future legal/claim issues.  
""".trimIndent(),

    "Claims" to """
To file a **claim**:  
1. Inform insurer immediately after accident/loss.  
2. Submit required documents.  
3. Repair at **cashless garages** or opt for reimbursement.  
""".trimIndent(),

    "Policy Cancellation" to """
You may cancel your policy if:  
• You sell your vehicle.  
• You buy a new policy elsewhere.  
Refund is provided after deducting charges.  
""".trimIndent(),

    "Policy Renewal" to """
Policy renewal ensures **uninterrupted protection**.  
• Renew **before expiry** to retain No Claim Bonus (NCB).  
• Delayed renewal may require **inspection**.  
""".trimIndent(),

    "Other FAQs" to """
Frequently asked topics include:  
• How to change nominee?  
• Can I upgrade coverage mid-term?  
• What happens if I miss renewal?  
""".trimIndent(),


// ---------------- Ownership Transfer ----------------
    "Process of Ownership Transfer" to """
Steps to transfer insurance:  
1. Apply for transfer with insurer.  
2. Submit buyer’s **KYC and RC**.  
3. Pay transfer fee.  
4. Get **endorsement certificate**.  
""".trimIndent(),

    "Documents Required" to """
For transfer, you need:  
• **RC (Registration Certificate)** copy.  
• Buyer’s **KYC documents**.  
• Sale agreement/form 29 & 30.  
""".trimIndent(),

    "Fees and Timeline" to """
• Transfer fee: Around **₹200–₹500** (varies by insurer).  
• Timeline: Usually **7–14 working days** after submission.  
""".trimIndent(),


// ---------------- e-Insurance Account ----------------
    "What is e-Insurance Account?" to """
An **e-Insurance Account (eIA)** stores all your insurance policies digitally.  
It’s like a **Demat account** but for insurance.  
""".trimIndent(),

    "Benefits of e-Insurance Account" to """
Advantages of an eIA:  
• **Single place** to manage all policies.  
• Easy **renewals and tracking**.  
• Paperless and safe storage.  
""".trimIndent(),

    "How to Create an e-Insurance Account" to """
To create eIA:  
1. Register online on approved repositories.  
2. Submit **KYC documents**.  
3. Link all your insurance policies.  
""".trimIndent(),


// ---------------- Support and Grievance ----------------
    "How can I reach Customer Support?" to """
• Use PhonePe **Help section** inside the app.  
• Call insurer’s **toll-free number**.  
• Email registered **support ID**.  
""".trimIndent(),

    "I haven't received a resolution for my issue" to """
If your issue isn’t resolved within **7 working days**, escalate:  
• Raise a ticket again.  
• Approach insurer’s **Grievance Redressal Officer**.  
""".trimIndent(),

    "How can I view my support tickets?" to """
• Open PhonePe → **Help & Support**.  
• Track ticket status in **My Requests** section.  
""".trimIndent(),

    "I am not happy with the resolution – how do I raise a grievance?" to """
If unsatisfied, escalate further:  
1. Contact insurer’s **Grievance Cell**.  
2. If still unresolved, file complaint at **IRDAI IGMS portal**.  
3. As a last step, approach **Insurance Ombudsman**.  
""".trimIndent()

)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenericCarInfoScreen(title: String, items: List<String>) {
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    val languages = listOf("English", "Hindi")
    var selectedLanguage by remember { mutableStateOf("English") }

    Scaffold(
        containerColor = BackgroundColor,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(BackgroundColor)
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Icon(
                        painter = painterResource(R.drawable.leftarrow),
                        contentDescription = "Back",
                        tint = Color.Black,
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { (context as? Activity)?.finish() }
                    )

                    Box {
                        Text(
                            text = selectedLanguage,
                            color = Color.Black,
                            modifier = Modifier
                                .clickable { expanded = true }
                                .background(Color.White, RoundedCornerShape(6.dp))
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            languages.forEach { lang ->
                                DropdownMenuItem(
                                    text = { Text(lang) },
                                    onClick = {
                                        selectedLanguage = lang
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    modifier = Modifier.padding(start = 8.dp),
                    text = title,
                    style = Heading
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            // make scrollable content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp)
            ) {
                items.forEach { label ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                subItemDetailsCar[label]?.let { subItems ->
                                    context.startActivity(
                                        Intent(context, GenericInfoActivityCarInsurance::class.java).apply {
                                            putExtra("title", label)
                                            putStringArrayListExtra("items", ArrayList(subItems))
                                        }
                                    )
                                } ?: subItemDescriptionsCar[label]?.let { description ->
                                    context.startActivity(
                                        Intent(context, CommonCarTermsGenericDetailActivity::class.java).apply {
                                            putExtra("title", label)
                                            putExtra("description", description)
                                        }
                                    )
                                }
                            }
                            .padding(vertical = 18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = label,
                            style = textname2.copy(lineHeight = 20.sp),
                            modifier = Modifier.weight(1f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (subItemDetailsCar.containsKey(label) || subItemDescriptionsCar.containsKey(label)) {
                            Icon(
                                painter = painterResource(R.drawable.rightarrow),
                                contentDescription = "Go",
                                tint = Color.Black,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Divider(color = Color.DarkGray, thickness = 0.6.dp)
                }
            }

            // button stays at bottom
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Button(
                    onClick = { /* Contact Us */ },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = AppMain),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(text = "Contact us", color = Color.White)
                }
            }
        }
    }
}

