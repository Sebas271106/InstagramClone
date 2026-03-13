package com.juansuarez.instagramclone

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.juansuarez.instagramclone.model.Post
import com.juansuarez.instagramclone.ui.screens.FeedScreen
import com.juansuarez.instagramclone.ui.theme.InstagramCloneTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InstagramCloneTheme {
                FeedScreen()
            }
        }
    }
}
