package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsEndWidth
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                BusinessCard(
                    R.drawable.profile_png_pic,
                    "Zethru Brandino",
                    "BSCS",
                    "+639 (00) 000 000",
                    "@ZethBran",
                    "crackbbbb@gmail.com"
                )
            }
        }
    }
}

@Composable
fun BusinessCard(
    profilePic: Int,
    name: String,
    title: String,
    contactNum: String,
    socialMedialHandle: String,
    email: String,
    modifier: Modifier = Modifier) {
    Column() {
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .weight(.75f)
                .fillMaxSize()
        ) {
            Image(
                painter = painterResource(profilePic),
                contentDescription = null,
                modifier = Modifier
                    .width(200.dp)
                    .height(200.dp)
                    .padding(5.dp)
            )
            Text(
                text = name,
                fontWeight = FontWeight.Bold,
                fontSize = 40.sp

            )
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .weight(.25f)
                .fillMaxSize()
        ) {
            val iconSize = 30.dp
            Column(
                horizontalAlignment = Alignment.Start
            ) {
                Row {
                    Image(
                        painter = painterResource(R.drawable._36787),
                        contentDescription = null,
                        modifier = Modifier
                            .width(iconSize)
                            .height(iconSize)
                            .padding(
                                end = 10.dp
                            )
                    )
                    Text(
                        text = contactNum
                    )
                }
                Row {
                    Image(
                        painter = painterResource(R.drawable.facebook_logo),
                        contentDescription = null,
                        modifier = Modifier
                            .width(iconSize)
                            .height(iconSize)
                            .padding(
                                end = 10.dp
                            )
                    )
                    Text(
                        text = socialMedialHandle
                    )
                }
                Row {
                    Image(
                        painter = painterResource(R.drawable.email_png35),
                        contentDescription = null,
                        modifier = Modifier
                            .width(iconSize)
                            .height(iconSize)
                            .padding(
                                end = 10.dp
                            )
                    )
                    Text(
                        text = email
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    BusinessCardTheme {
        BusinessCard(
            R.drawable.profile_png_pic,
            "Zethru Brandino",
            "BSCS",
            "+639 (00) 000 000",
            "@ZethBran",
            "crackbbbb@gmail.com"
        )
    }
}