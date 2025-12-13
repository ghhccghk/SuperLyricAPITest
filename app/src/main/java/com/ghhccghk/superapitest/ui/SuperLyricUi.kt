package com.ghhccghk.superapitest.ui

import android.graphics.BitmapFactory
import android.os.Build
import android.util.Base64
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

object SuperLyricUi {
    @RequiresApi(Build.VERSION_CODES.S)
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun SuperLyricScreen(viewModel: SuperLyricViewModel) {

        val lyric by viewModel.lyric.collectAsState()
        val translation by viewModel.translation.collectAsState()
        val extra by viewModel.extra.collectAsState()
        val registered by viewModel.registered.collectAsState()
        val base64Icon by viewModel.base64Icon.collectAsState()


        MaterialTheme(
            colorScheme = dynamicDarkColorScheme(LocalContext.current)
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("SuperLyric Lyric Get Demo") }
                    )
                }
            ) { padding ->
                Column(
                    Modifier
                        .padding(padding)
                        .padding(16.dp)
                ) {
                    if (base64Icon.isNotEmpty()) {
                        Row {
                            Text("当前图标:", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(end = 3.dp))
                            val base64 = base64Icon
                            val bytes = Base64.decode(base64, Base64.DEFAULT)
                            val bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
                            Image(bitmap = bitmap.asImageBitmap(), contentDescription = null)
                        }
                    }
                    Row {
                        Text(
                            text = "当前歌词:",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(end = 3.dp,top = 8.dp)
                        )
                        Text(
                            text = lyric,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }

                    if (translation.isNotEmpty()) {
                        Text(
                            text = "翻译：$translation",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    Text(
                        text = extra,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(top = 12.dp)
                    )

                    Spacer(Modifier.height(24.dp))

                    // 注册/取消注册按钮
                    Button(
                        onClick = {
                            if (!registered) viewModel.register()
                            else viewModel.unregister()
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (registered)
                                MaterialTheme.colorScheme.error
                            else MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(if (registered) "取消注册监听" else "注册 SuperLyric")
                    }
                }
            }
        }
    }


}