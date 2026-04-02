package com.app.insuranceapplication.screens.ui.theme

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Typography
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.insuranceapplication.R

val InterFont = FontFamily(Font(R.font.interregular))
val ArchivoBoldFont = FontFamily(Font(R.font.archivoextrabold))

// Define base Typography with any overrides
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = InterFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    titleLarge = TextStyle(
        fontFamily = ArchivoBoldFont,
        fontSize = 40.sp,
        lineHeight = 56.sp
    )
)

// Define reusable text styles
val CardTitleText = TextStyle(
    fontFamily = InterFont,
    fontWeight = FontWeight.Bold,
    fontSize = 14.sp,
    lineHeight = 12.sp,
    color = Color.Black
)
val CardTitleTextmini = TextStyle(
    fontFamily = InterFont,
    fontWeight = FontWeight.Bold,
    fontSize = 12.sp,
    lineHeight = 12.sp,
    color = Color.Black
)


val CardSubtitleText = TextStyle(
    fontFamily = FontFamily(Font(R.font.roboto_medium)),
    fontWeight = FontWeight.Normal,
    fontSize = 12.sp,
    lineHeight = 14.sp,
    color = Color.LightGray
)
val DateCardSubtitleText = TextStyle(
    fontFamily = FontFamily(Font(R.font.roboto_medium)),
    fontWeight = FontWeight.Normal,
    fontSize = 10.sp,
    lineHeight = 14.sp,
    color = Color.LightGray
)
val Heading = TextStyle(
    fontFamily =FontFamily(Font(R.font.roboto_regular)),
    fontWeight = FontWeight.Bold,
    fontSize = 20.sp,
    color = Color.Black
)
val textname2 = TextStyle(
    fontSize = 14.sp,
    lineHeight = 12.sp,
    color = Color.Black,
    fontFamily = FontFamily(Font(R.font.roboto_regular))
)
val subHeading = TextStyle(
    fontFamily = FontFamily(Font(R.font.archivosemibold)),
    fontWeight = FontWeight.Bold,
    fontSize = 14.sp,
    color = Color.Black
)
val normalstyle = TextStyle(
    fontSize = 16.sp,
    color = Color.Black,
    textAlign = TextAlign.Center,
    lineHeight = 26.sp,
)
val forgetpassword = TextStyle(
    fontSize = 16.sp,
    color = blue,
    textAlign = TextAlign.End,
    lineHeight = 26.sp,
)
val login = TextStyle(
    color = White,
    textAlign = TextAlign.Center,
    fontSize = 14.sp,
)
val textname = TextStyle(
    fontSize = 12.sp,
    lineHeight = 12.sp,
    color = Color.Black,
    fontFamily = FontFamily(Font(R.font.interregular))
)
val textname1 = TextStyle(
    fontSize = 14.sp,
    lineHeight = 12.sp,
    color = Color.Black,
    fontFamily = FontFamily(Font(R.font.interregular))
)
val CardSubtitleTextBlue = TextStyle(
    fontFamily = InterFont,
    fontWeight = FontWeight.Normal,
    fontSize = 12.sp,
    lineHeight = 14.sp,
    color = Color.Blue
)
val button1=TextStyle(
    color = Color.White,
    fontSize = 14.sp,
    fontWeight = FontWeight.Medium
)

val Textone = TextStyle(
    fontFamily = FontFamily(Font(R.font.roboto_medium)),
    fontSize = 14.sp,
    color = Color.Black
)
val Texttwo = TextStyle(
    fontFamily = FontFamily(Font(R.font.roboto_medium)),
    fontSize = 18.sp,
    color = Color.Black
)
val Textthree = TextStyle(
    fontFamily = FontFamily(Font(R.font.roboto_medium)),
    fontSize = 16.sp,
    color = Color.Black
)
val EnrollId = TextStyle(
    fontFamily = FontFamily(Font(R.font.roboto_medium)),
    fontSize = 18.sp,
    color = Color.White
)
val Eroor = TextStyle(
    fontFamily = FontFamily(Font(R.font.roboto_medium)),
    fontSize = 18.sp,
    color = Color.Red
)


val FontSize20 = 20.sp
val FontSize14 = 14.sp
val FontSize12 = 12.sp
val FontSize18 = 18.sp
val FontSize16 = 16.sp


val Padding10 = 10.dp
val Padding2 = 2.dp
val Padding5 = 5.dp
val Padding15 = 15.dp
val Padding6 = 6.dp
val Padding16 = 16.dp
val Padding7 = 7.dp
val Padding100 = 100.dp
val Padding34 = 34.dp
val Padding12 = 12.dp
val Padding20 = 20.dp
val Padding8 = 8.dp
val Padding18 = 18.dp
val Padding1 = 1.dp
val Padding14 = 14.dp
val Padding24 = 24.dp
val Padding22 = 22.dp
val Padding4 = 4.dp

val Padding25 = 25.dp

val Padding80 = 80.dp
val Padding33 = 33.dp
val Padding75 = 75.dp
val Padding45 = 45.dp
val Padding21 = 21.dp
val Padding32 = 32.dp
val Padding28 = 28.dp
val Padding40 = 40.dp
val Padding120 = 120.dp
val Padding50 = 50.dp
val Padding30 = 30.dp
val Padding60 = 60.dp
val Padding26 = 26.dp
val Padding130 = 130.dp
val Padding320 = 320.dp
val OffsetXMinus20 = (-20).dp

val Size20 = 20.dp
val Size100 = 100.dp
val Size50 = 50.dp
val Size16 =16.dp
val Size18 = 18.dp
val Size26 = 26.dp
val Size30 = 30.dp
val Size24 = 24.dp
val Size34 = 34.dp

val ButtonStandardModifier = Modifier
    .width(150.dp)
    .height(40.dp)