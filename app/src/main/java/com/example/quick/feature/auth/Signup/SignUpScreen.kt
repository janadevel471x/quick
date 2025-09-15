package com.example.quick.feature.auth.Signup

import android.graphics.Paint.Style
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.ImageLoader
import coil.compose.rememberAsyncImagePainter
import coil.decode.SvgDecoder
import com.example.quick.R
import com.example.quick.feature.auth.SignIn.SignInScreen
import org.w3c.dom.Text

@Composable
fun SignUpScreen(nav: NavHostController) {
    val imageLoader = ImageLoader.Builder(LocalContext.current)
        .components {
            add(SvgDecoder.Factory())
        }.build()
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
            ) {
                Image(
                    painter = painterResource(R.drawable.sign_in_without_shadow),
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    contentScale = ContentScale.Crop,
                    contentDescription = null
                )

                Text(
                    text = "Sign in",
                    fontSize = 38.sp,
                    color = colorResource(R.color.default_Black),
                    fontFamily = FontFamily(Font(R.font.rubik_bold)),
                    style = TextStyle(
                        fontSize = 32.sp,
                        color = Color.Black,
                        shadow = Shadow(
                            color = Color.Gray,              // Shadow color
                            offset = Offset(4f, 5f),   // X and Y offset
                            blurRadius = 6f                 // Blur for softness
                        )
                    ),
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(24.dp)

                )
            }
        }
    }
}

@Composable
fun Email() {
    Column {
        Text(
            text = "Email",
            color = colorResource(R.color.email),
            fontSize = 16.sp,
            fontFamily = FontFamily(Font(R.font.rubik_medium)),
        )

        Spacer(
            modifier = Modifier
                .height(8.dp)
        )

//        TextField(
//            value = "",
//            onValueChange = {},
//            modifier = Modifier,
//            placeholder = {
//                Text(
//                    text = "demo@email.com",
//                    color = colorResource(R.color.email)
//                )
//            },
//            prefix = {
//                Icon(
//                    painter = painterResource(R.drawable.mail),
//                    contentDescription = "Email Icon",
//                    tint = Color.Gray
//                )
//            },
//            colors = TextFieldDefaults.colors(
//                focusedContainerColor = Color.Transparent,
//                unfocusedContainerColor = Color.Transparent,
//                disabledContainerColor = Color.Transparent,
//            )
//        )


    }
}

@Composable
fun CustomTextField() {
    var text by remember { mutableStateOf("") }
    var isFocused by remember { mutableStateOf(false) }

    // Animate underline color
    val underlineColor by animateColorAsState(
        targetValue = when {
            isFocused -> Color.Blue
            text.isNotEmpty() -> Color.Black
            else -> Color.Gray
        },
        label = "underlineColor"
    )

    
}



@Preview(showBackground = true)
@Composable
fun Review() {
    val navController = rememberNavController()
    SignUpScreen(navController)
}

@Preview(showBackground = true)
@Composable
fun review() {
    Email()
}
