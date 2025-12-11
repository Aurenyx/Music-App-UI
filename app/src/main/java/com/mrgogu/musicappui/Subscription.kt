package com.mrgogu.musicappui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Subscription(){

    Column(modifier = Modifier.fillMaxSize().height(200.dp),
        horizontalAlignment = Alignment.CenterHorizontally)
    {

        Text(text="Manage Subscription", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Card(modifier = Modifier.padding(10.dp), elevation = 4.dp)
        {
            Column(
                modifier = Modifier.padding(8.dp)
            ) {
                Column {

                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Premium\nPro Pack", fontSize = 18.sp)

                        TextButton(onClick = {}) {
                            Text("See all plans", fontSize = 16.sp)
                            Icon(imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,contentDescription = null)
                        }
                    }
                }
                Divider(thickness = 1.dp, modifier = Modifier.padding(horizontal = 10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp)
                ) {
                    Icon(imageVector = Icons.Default.AccountBox, contentDescription = "Get a plan")
                    Text("Get a plan", fontSize = 18.sp)
                }
            }
        }
    }
}