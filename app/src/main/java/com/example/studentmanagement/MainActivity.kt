package com.example.studentmanagement

//import android.R
import androidx.compose.runtime.remember
import android.R.attr.fontWeight
import androidx.compose.material3.Text
import androidx.compose.ui.res.stringResource
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.studentmanagement.ui.theme.StudentManagementTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentManagementTheme {
                    ShowProfil()
                hidInformations()
                }
            }
        }
    }

@Composable
fun mainUI (modifier : Modifier = Modifier){
    Column(
        modifier = Modifier
            .statusBarsPadding()
            .padding(horizontal = 80.dp)
            .verticalScroll(rememberScrollState())
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.profil, fontWeight),
            modifier = Modifier
                .padding(bottom = 26.dp, top = 40.dp)
                .align(alignment = Alignment.Start)

        )
        Image(
            painter = painterResource(id = R.drawable.profil),
            contentDescription = "My profil",
            modifier = Modifier.size(120.dp).clip(CircleShape)
        )
    }
    Column(
        modifier = Modifier
            .statusBarsPadding()
            .padding(bottom = 7.dp, top = 230.dp)
            .padding(horizontal = 60.dp)
            .verticalScroll(rememberScrollState())
            .safeDrawingPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center)
    {
        Text(
            text = stringResource(R.string.name ,fontWeight),
            modifier = Modifier
                .padding(bottom = 7.dp, top = 5.dp,start = 80.dp, end = 8.dp)
                .align(alignment = Alignment.Start)
        )
        Text(
            text = stringResource(R.string.role ,fontWeight),
            modifier = Modifier
                .padding(bottom = 7.dp, top = 5.dp,start = 80.dp, end = 8.dp)
                .align(alignment = Alignment.Start)
        )
        Text(
            text = stringResource(R.string.campany ,fontWeight),
            modifier = Modifier
                .padding(bottom = 7.dp, top = 5.dp,
                    start = 80.dp, end = 8.dp)
                .align(alignment = Alignment.Start)
        )
    }
    Column (modifier=Modifier
        .padding(bottom = 4.dp , top= 20.dp , start = 1.dp , end = 1.dp)){
        Text(
            text = stringResource(R.string.numero ,fontWeight),
            modifier = Modifier
                .padding(bottom = 1.dp, top = 400.dp,
                    start = 80.dp, end = 8.dp)
        )
        Text(
            text = stringResource(R.string.email ,fontWeight),
            modifier = Modifier
                .padding(bottom = 1.dp, top = 10.dp,
                    start = 80.dp, end = 8.dp)
        )
        Text(
            text = stringResource(R.string.site ,fontWeight),
            modifier = Modifier
                .padding(bottom = 1.dp, top = 10.dp,
                    start = 80.dp, end = 8.dp)
        )
        Text(
            text = stringResource(R.string.adress ,fontWeight),
            modifier = Modifier
                .padding(bottom = 1.dp, top = 10.dp,
                    start = 80.dp, end = 8.dp)
        )
    }
}
@Preview(showBackground = true)
@Composable
fun hidInformations() {
    StudentManagementTheme {
        HidInformation()
    }
}

@Composable
fun HidInformation(modifier: Modifier = Modifier) {
    var showText by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Button(
            onClick = {
                showText = !showText
            },
            modifier = Modifier
                .padding(bottom = 1.dp, top = 650.dp, start = 150.dp, end = 1.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
        ) {
            Text("Styled", color = Color.White)
        }

        if (showText) {
            Text(
                text = stringResource(R.string.portfolio),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(
                    bottom = 1.dp, top = 10.dp, start = 80.dp, end = 8.dp
                )
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ShowProfil() {
    StudentManagementTheme {
        mainUI()
    }
}