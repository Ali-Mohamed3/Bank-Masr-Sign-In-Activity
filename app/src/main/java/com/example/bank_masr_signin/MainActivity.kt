package com.example.bank_masr_signin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.os.LocaleListCompat
import com.example.bank_masr_signin.ui.theme.Bank_Masr_SignInTheme
import com.example.bank_masr_signin.ui.theme.ButtonColor
import com.example.bank_masr_signin.ui.theme.TextColor

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Bank_Masr_SignInTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BankSignIn(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BankSignIn(modifier: Modifier = Modifier) {
    var emailField by remember { mutableStateOf("") }
    var password by remember {mutableStateOf("")}
    var isPassword by remember {mutableStateOf(false)}
    val configuration = LocalConfiguration.current
    val currentLanguage by remember { mutableStateOf(configuration.locales[0].language) }
    Column(
        modifier = Modifier.padding(top = 32.dp, start = 16.dp, end = 16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement =Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.bm_icon),
                contentDescription = null,
                modifier = Modifier.size(128.dp),

            )

            TextButton(
                onClick = {
                    val appLocaleEnglish = LocaleListCompat.forLanguageTags("en")
                    val appLocaleArabic = LocaleListCompat.forLanguageTags("ar")
                    if(currentLanguage == "ar")
                        AppCompatDelegate.setApplicationLocales(appLocaleEnglish)
                    else
                        AppCompatDelegate.setApplicationLocales(appLocaleArabic)
                },

            ) {
                Text(
                    text = if(currentLanguage == "ar")"العربية" else "English",
                    fontWeight = FontWeight.SemiBold,
                    color = TextColor
                )
            }



        }

        OutlinedTextField(
            modifier = Modifier
                .padding(top = 32.dp)
                .fillMaxWidth(),
            value = emailField,
            onValueChange = {
                emailField = it
            },
            label = { Text(stringResource(R.string.username)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),

        )
        OutlinedTextField(
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth(),
            value = password,
            onValueChange = {
                password = it
            },
            label = { Text(stringResource(R.string.password)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = if(!isPassword) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                val image = if(isPassword)
                    R.drawable.not_visible
                    else R.drawable.visible

                IconButton(onClick = {isPassword = !isPassword}) {
                    Icon(painter = painterResource(image), contentDescription = null)
                }
            }
        )
        Text(
            text = stringResource(R.string.forgot),
            modifier = Modifier.padding(top = 16.dp),
            color = TextColor,
            textDecoration = TextDecoration.Underline
        )

        Button(
            onClick = {},
            colors = ButtonDefaults.buttonColors(containerColor = ButtonColor),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp)
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            enabled = emailField.isNotBlank()&&password.isNotBlank()

        ) {
            Text(
                text = stringResource(R.string.login),
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            modifier = Modifier.padding(top = 16.dp),
            text = buildAnnotatedString {
                append(stringResource(R.string.help))
                withStyle(
                    style = SpanStyle(
                        color = TextColor,
                        textDecoration = TextDecoration.Underline
                    )
                ){
                    append(stringResource(R.string.contact))
                }
            }
        )

        HorizontalDivider(
            modifier = Modifier.padding(top = 64.dp)
        )

        Row(
            horizontalArrangement = Arrangement.SpaceAround,
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp)
        ){
            Service(icon = R.drawable.our_products, label = R.string.ourproducts)
            Service(icon = R.drawable.exchange_rate, label = R.string.exchange)
            Service(icon = R.drawable.security_tips, label = R.string.securitytips)
            Service(icon = R.drawable.nearest_branch_or_atm, label = R.string.nearestbranch)
        }


    }

    



}

@Composable
fun Service(modifier: Modifier = Modifier, icon: Int, label: Int) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier.size(64.dp)

        )

        Text(
            modifier = Modifier.padding(top = 12.dp).width(68.dp),
            text = stringResource(label)
        )
    }
}


@Preview(showBackground = false, showSystemUi = true)
@Composable
private fun BankSignInPreview() {
    BankSignIn()
}

