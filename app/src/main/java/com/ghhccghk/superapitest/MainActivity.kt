package com.ghhccghk.superapitest

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ghhccghk.superapitest.ui.SuperLyricUi.SuperLyricScreen
import com.ghhccghk.superapitest.ui.SuperLyricViewModel
import com.ghhccghk.superapitest.ui.theme.APITestTheme

class MainActivity : ComponentActivity() {
    private val viewModel by viewModels<SuperLyricViewModel>()

    @RequiresApi(Build.VERSION_CODES.S)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APITestTheme {
                SuperLyricScreen(viewModel)
            }
        }
    }
}
