package com.wcs.authui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.wcs.authui.ui.theme.AuthUITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        enableEdgeToEdge()
        setContent {
            AuthUITheme {
                val systemUiController = rememberSystemUiController()
                SideEffect {
                    systemUiController.setSystemBarsColor(
                        color = Color.Black,
                        darkIcons = false
                    )
                }
                Scaffold(containerColor = Color.Black, modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AuthApp(
                        title = "Welcome Back",
                        subtitle = "Welcome Back! Ready To Manager\nPayments ?",
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun AuthApp(title: String = "", subtitle: String = "", modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        item {
            ScreenTitleAndSubtitle(
                title = title,
                subtitle = subtitle
            )
        }

        item {
            FormField()
        }

        item {
            Divider()
        }

        item {
            SocialButtons()
        }
    }

}


@Composable
fun SocialButtons(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.spacedBy(
            space = 20.dp,
            alignment = Alignment.CenterVertically
        ),

        modifier = modifier
            .padding(
                top = 50.dp,
                start = 24.dp,
                end = 24.dp
            )
            .fillMaxWidth()
    ) {
        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Gray.copy(0.35f)
            ),
            modifier = Modifier
                .heightIn(min = 50.dp)
                .fillMaxWidth()
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    space = 8.dp,
                    alignment = Alignment.CenterHorizontally
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.google),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Text("Continue With Google")
            }
        }

        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Gray.copy(0.35f)
            ),
            modifier = Modifier
                .heightIn(min = 50.dp)
                .fillMaxWidth()
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    space = 8.dp,
                    alignment = Alignment.CenterHorizontally
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.apple),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Text("Continue With Apple")
            }
        }
    }
}

@Composable
fun Divider(modifier: Modifier = Modifier) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(
            16.dp,
            alignment = Alignment.CenterHorizontally
        ),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 50.dp, start = 24.dp, end = 24.dp)
    ) {
        HorizontalDivider(color = Color.Gray.copy(0.5f), modifier = Modifier.weight(1f))
        Text("Or", color = Color.White, textAlign = TextAlign.Center, fontSize = 13.sp)
        HorizontalDivider(color = Color.Gray.copy(0.5f), modifier = Modifier.weight(1f))
    }
}

@Composable
fun FormField(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.spacedBy(
            space = 16.dp,
        ),
        horizontalAlignment = Alignment.End,
        modifier = modifier
            .padding(
                top = 24.dp,
                start = 16.dp,
                end = 16.dp,
            )
    ) {
        EditField(
            value = "",
            label = "Email",
            placeHolder = "",
            trailingIcon = {
                Icon(Icons.Outlined.Email, contentDescription = null)
            },
            onValueChange = {}
        )
        EditField(
            value = "",
            label = "Password",
            placeHolder = "",
            trailingIcon = {
                Icon(Icons.Outlined.Lock, contentDescription = null)
            },
            onValueChange = {}
        )
        TextButton(
            onClick = {}
        ) {
            Text(
                text = "Forget Password?",
                color = Color.Green.copy(0.8f),
                textAlign = TextAlign.End,
            )
        }
        Button(
            onClick = {},
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Green,
                contentColor = Color.Black
            ),
            modifier = Modifier
                .height(45.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = "Login",
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}


@Composable
fun EditField(
    value: String,
    label: String,
    placeHolder: String,
    trailingIcon: (@Composable () -> Unit)? = null,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(
            space = 4.dp
        ),
        modifier = modifier
    ) {
        Text(
            text = label,
            color = Color.White.copy(0.8f),
            fontSize = 14.sp,
        )
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(placeHolder, color = Color.White)
            },
            trailingIcon = trailingIcon,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Gray.copy(0.35f),
                unfocusedContainerColor = Color.Gray.copy(0.35f),
                disabledContainerColor = Color(0xFFF5F5F5),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
            ),
            shape = RoundedCornerShape(30.dp),
            singleLine = true,
            modifier = modifier
                .heightIn(
                    min = 50.dp
                )
                .fillMaxWidth()
        )
    }
}

@Composable
fun ScreenTitleAndSubtitle(
    title: String = "",
    subtitle: String = "",
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(top = 50.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = title,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            lineHeight = 35.sp,
            textAlign = TextAlign.Center
        )
        Text(
            text = subtitle,
            color = Color.White.copy(alpha = 0.7f),
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            lineHeight = 20.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AuthAppPreview() {
    AuthUITheme {
        AuthApp(
            title = "Welcome Back",
            subtitle = "Welcome Back! Ready To Manager\nPayments ?"
        )
    }
}