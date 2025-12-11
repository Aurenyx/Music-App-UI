package com.mrgogu.musicappui


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.AlertDialog
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.TextField
import androidx.compose.material.primarySurface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties

@Composable
fun AccountDialog(dialogOpen : MutableState<Boolean>){

    if (dialogOpen.value){
        AlertDialog(
            onDismissRequest = {
                dialogOpen.value= false
            },

            confirmButton = {
                TextButton(onClick = {
                    dialogOpen.value= false
                }) {
                    Text("Confirm")
                }

            },
            dismissButton = {
                TextButton(onClick = {
                    dialogOpen.value= false
                }) {
                    Text("Dismiss")
                }
            },

            text = {
                Column(modifier = Modifier.wrapContentHeight().padding(12.dp),
                    verticalArrangement = Arrangement.Center)
                {
                    Text("Add Account", fontSize = 25.sp, fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(alignment = Alignment.CenterHorizontally).padding(bottom = 10.dp))

                    TextField(value = "", onValueChange = {

                    }, modifier = Modifier.padding(4.dp),
                        label = {Text(text = "Email")},
                    )
                    TextField(value = "", onValueChange = {

                    }, modifier = Modifier.padding(4.dp),
                        label = {Text(text = "Password")}
                    )
                }
            },
            modifier = Modifier.fillMaxWidth().background(MaterialTheme.colors.primarySurface).padding(7.dp),
            shape = RoundedCornerShape(16.dp),
            backgroundColor = Color.White,
            properties = DialogProperties(
                dismissOnBackPress = true,
                dismissOnClickOutside = true
            )


        )
    }
}