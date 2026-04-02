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
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.app.insuranceapplication.screens.ui.theme.BackgroundColor
import com.app.insuranceapplication.screens.ui.theme.Heading
import com.app.insuranceapplication.screens.ui.theme.InsuranceApplicationTheme
import com.app.insuranceapplication.screens.ui.theme.textname2

class GenericInfoActivityBikeInsrance : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val title = intent.getStringExtra("title") ?: "Info"
        val items = intent.getStringArrayListExtra("items") ?: arrayListOf()

        setContent {
            InsuranceApplicationTheme {
                GenericInfoScreen(title, items)
            }
        }
    }
}

// Third-level items (if exist)
val subItemDetails = mapOf(
    "Getting Started with Bike Insurance" to listOf(
        "What is Bike Insurance?",
        "Why do I need bike Insurance?",
        "How is the bike Insurance premium calculated?",
        "What is IDV?",
        "What is NCB?",
        "What are network garages?",
        "What happens if i don't have bike Insurance?",
        "How can i find information about network garages?"
    ),
    "Insurance Coverage and Add-ons" to listOf(
        "What is Included in a Bike Insurance policy?",
        "What is not Included in a Bike Insurance policy?",
        "Is it possible to remove bike insurance add-ons during the policy period?",
        "Will bike insurance add-ons increase my premium?",
        "Can I include add-ons to my existing policy mid-term?"
    )
)

// Third-level item descriptions
val subItemDescriptions = mutableMapOf(
    "What is Bike Insurance?" to "Bike insurance is a contract that provides financial protection for your bike against damage, theft, or accidents. It ensures that repair costs or replacement costs are covered according to the policy terms.",
    "Why do I need Bike Insurance?" to "Bike insurance protects you financially in case of accidents, theft, natural disasters, or third-party damages. It also helps comply with legal requirements for vehicle ownership.",
    "What is Included in a Bike Insurance policy?" to "A typical policy includes coverage for own damage, third-party liability, personal accident cover for the rider, and optional add-ons such as roadside assistance or zero depreciation cover.",
    "What is not Included in a Bike Insurance policy?" to "Exclusions usually include damages due to natural disasters, personal belongings theft, mechanical failures, wear and tear, or intentional damage.",
    "Is it possible to remove bike insurance add-ons during the policy period?" to "Yes, certain add-ons can be removed mid-term depending on the insurer's policy. This may reduce the premium but can also reduce coverage.",
    "Will bike insurance add-ons increase my premium?" to "Yes, adding more coverage typically increases your premium. The final amount depends on the type and number of add-ons selected.",
    "Can I include add-ons to my existing policy mid-term?" to "Yes, you can add eligible add-ons mid-term, but the insurer may adjust your premium and require a short-term recalculation.",
    "Policy" to "An insurance contract that outlines the terms, coverage, duration, and conditions of the insurance agreement.",
    "Deductible" to "The amount the insured must pay out of pocket before the insurance coverage applies. A higher deductible may reduce the premium.",
    "Claim" to "A formal request by the policyholder to an insurer for compensation due to a covered loss or damage.",
    "Coverage" to "The protection and benefits provided by the insurance policy, including repair, replacement, and liability coverage.",
    "Underwriting" to "The process of evaluating risk, reviewing applications, and deciding the terms and premium for insurance coverage.",
    "Beneficiary" to "The person or entity who receives benefits or payout from the insurance policy in case of a claim.",
    "Liability" to "The insurer’s responsibility to cover damages or losses incurred to third parties due to accidents involving the insured bike.",
    "Exclusion" to "Specific conditions or situations that are not covered under the insurance policy, such as intentional damage or illegal activities.",
    "Indemnity" to "Compensation provided to restore the insured to the financial position they were in before the loss or damage.",
    "Insured" to "The individual or entity whose bike or interests are covered under the insurance policy.",
    "Insurer" to "The company or organization providing the insurance coverage and taking on the financial risk.",
    "Risk" to "The possibility of a loss, damage, or liability occurring that the insurance policy is designed to protect against.",
    "Benefits of Buying Bike Insurance" to "Bike insurance offers financial protection, peace of mind, legal compliance, and access to additional services like roadside assistance and cashless repairs.",
    "How do I buy Bike Insurance" to "You can purchase bike insurance online through insurer websites, insurance aggregators, or offline through insurance agents. You need to compare policies and premiums before selecting the best one.",
    "Details Required to buy Bike Insurance" to "Common details include bike registration number, engine and chassis number, previous insurance details, personal information of the owner, and any claim history.",
    "Choose the Right Policy" to "Select a policy that fits your needs by comparing coverage options, add-ons, premium, insurer reputation, and claim settlement ratio.",
    "Premium Calculation" to "Premiums are calculated based on bike age, model, engine capacity, coverage type, add-ons selected, claim history, and city of registration.",
    "What is KYC Verification?" to "KYC (Know Your Customer) verification is the process of verifying the identity of a customer to prevent fraud and comply with legal requirements.",
    "Why is it Required?" to "KYC is required by insurers and financial institutions to ensure that the policyholder's identity is genuine and to prevent money laundering or fraudulent claims.",
    "Steps for Completing KYC" to "Steps typically include providing identification documents (like Aadhaar, PAN, or Passport), submitting proof of address, and completing an in-person or online verification process.",
    "Enter Vehicle Number" to "Provide your bike's registration number accurately to link it with your insurance policy and verify its ownership and previous coverage details.",
    "Provide Previous Policy Details" to "Share your existing or expired insurance policy details to calculate the premium, check the no-claim bonus, and continue coverage without a lapse.",
    "Check Policy Validity" to "Verify the start and end dates of your current insurance policy to ensure continuous coverage and avoid penalties for expired policies.",
    "Policy Document and mParivahan" to "You can access your policy document digitally via mParivahan app or insurer portals for verification and record-keeping purposes.",
    "Changes in Policy Details" to "Any updates to your policy such as address, contact info, or vehicle modifications should be informed to the insurer to keep the policy valid.",
    "Ownership Transfer" to "In case of selling or buying a bike, ownership transfer is required in the insurance policy to ensure coverage applies to the current owner.",
    "Claims" to "You can file a claim when your bike suffers damage, theft, or any other insured event to receive compensation as per your policy terms.",
    "Network Garages" to "Insurers often have a list of network garages where you can avail cashless repairs for damages covered under your policy.",
    "Claim Rejected" to "If your claim does not meet the policy terms or required documentation is missing, the insurer may reject the claim.",
    "Cancellations" to "You can cancel your policy before the expiry date and may receive a partial refund based on the premium paid and policy period.",
    "Policy Renewal" to "Renew your policy before expiry to continue coverage without any lapse and maintain benefits such as no-claim bonus.",
    "What is e-Insurance Account?" to "An e-Insurance Account (eIA) is a digital repository that stores all your insurance policies in one place for easy access and management.",
    "What are the benefits of creating" to "Benefits include consolidated policy management, secure storage of documents, faster claim processing, and easy policy renewal reminders.",
    "How do I create" to "You can create an e-Insurance Account online by registering on the official portal with your KYC details and linking your existing policies.",
    "How can I reach out to Customer Support?" to "Contact the insurer's customer support via phone, email, or in-app chat to resolve policy-related queries or assistance.",
    "I haven't received a resolution for the ticket raised for my issue." to "If your support ticket is unresolved, follow up through the support portal, escalate to a supervisor, or use the grievance procedure provided by the insurer.",
    "How can I view my Insurance tickets?" to "You can check the status of your support tickets by logging into your account on the insurer's portal or mobile app.",
    "I am not happy with the resolution provided to my support ticket. How do I raise a grievance" to "If unsatisfied with the support resolution, you can raise a formal grievance through the insurer’s grievance redressal system or approach the Insurance Ombudsman."
)


// Add placeholder descriptions for Common Bike Insurance Terms



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenericInfoScreen(title: String, items: List<String>) {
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
                .padding(horizontal = 18.dp)
        ) {
            items.forEach { label ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            subItemDetails[label]?.let { subItems ->
                                context.startActivity(
                                    Intent(context, GenericInfoActivityBikeInsrance::class.java).apply {
                                        putExtra("title", label)
                                        putStringArrayListExtra("items", ArrayList(subItems))
                                    }
                                )
                            } ?: subItemDescriptions[label]?.let { description ->
                                context.startActivity(
                                    Intent(context, CommonbikeTermsGenericDetailActivity::class.java).apply {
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
                        modifier = Modifier.weight(1f), // <--- Add weight here
                        maxLines = 1,                  // optional, to prevent wrapping
                        overflow = TextOverflow.Ellipsis // optional, shows "..." if too long
                    )
                    if (subItemDetails.containsKey(label) || subItemDescriptions.containsKey(label)) {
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

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Button(
                onClick = { /* Contact Us */ },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A0DAD)),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(text = "Contact us", color = Color.White)
            }
        }
    }
}
