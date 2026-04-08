package com.sam.markethub.ui.screens.OnBoarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sam.markethub.R

@Composable
fun OnBoarding(){

    Column(
        modifier = Modifier
            .paint(painterResource(R.drawable.pic), contentScale = ContentScale.Crop)
            .padding(16.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        //Image
        Image(
            painter = painterResource(R.drawable.goods),
            contentDescription = "goods",
            modifier = Modifier.size(300.dp)

        )
        Text(
            text = "WELCOME TO MARKETHUB",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Magenta,
            fontFamily = FontFamily.Cursive

        )
        Text(
            text = "Shop with confidence,",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold

        )
        Text(
            text = "everywhere you go",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold

        )
        Text(
            text = "utilizes short, urgent, and personalized SMS or email updates to drive conversions, bolster loyalty, and enhance customer experience. ",
            fontSize = 15.sp,
            textAlign = TextAlign.Center

        )
        Button(
            onClick = { /*TODO*/ },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Magenta,
                contentColor = Color.White
            ),
            modifier = Modifier.width(200.dp),
            shape = RoundedCornerShape(size = 10.dp),
        )
        { Text(text = "Get started")}


    }

}
@Preview (showBackground = true)
@Composable
fun OnBoardingPreview(){

    OnBoarding()

}
