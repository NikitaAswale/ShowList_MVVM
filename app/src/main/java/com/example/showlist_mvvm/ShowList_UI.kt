package com.example.showlist_mvvm

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ShowList_UI(viewModel: PostViewModel = viewModel()){

    val posts by viewModel.post.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        Column() {
            Top()
            Middle(posts, viewModel)
        }
        Bottom()
    }

}

@Composable
fun Top(){

    Row(modifier = Modifier.fillMaxWidth()
        .padding(16.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically) {

        Icon(Icons.Default.ArrowBack, contentDescription = "",
            Modifier.size(25.dp)
        )

        Spacer(Modifier.width(20.dp))

        Text("Profile",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

    }

}

@Composable
fun Middle(POST : List<Post>, viewModel: PostViewModel) {

    var showList by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize()
            .padding(20.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = {
                showList = true
                viewModel.fetchPost()
            }) {
                Text(
                    "Show List ",
                    fontSize = 18.sp,
                    modifier = Modifier.padding(4.dp)
                )
            }

            Button(onClick = {
                showList = false
                viewModel.fetchPost()

            }) {
                Text(
                    "Hide List",
                    fontSize = 18.sp,
                    modifier = Modifier.padding(4.dp)
                )
            }
        }

        Spacer(Modifier.height(30.dp))

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Community Notes",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "4 COMMENTS",
                fontSize = 18.sp,
                color = Color.LightGray
            )
        }

        Spacer(Modifier.height(40.dp))

        if (showList) {

            LazyColumn() {

                items(POST) { post ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(4.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFEAF6FF))
                    ) {

                        Row(
                            Modifier.padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                Icons.Default.AccountCircle, contentDescription = "",
                                Modifier.size(50.dp)
                            )

                            Spacer(Modifier.width(8.dp))

                            Column() {
                                Text(
                                    "${post.name}",
                                    fontSize = 20.sp
                                )

                                Spacer(Modifier.height(6.dp))

                                Text(
                                    "${post.body}",
                                    fontSize = 18.sp,
                                    color = Color.Gray
                                )
                            }
                            Row(
                                Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.Top
                            ) {

                                Text(
                                    "${post.id}",
                                    fontSize = 16.sp,
                                    color = Color.Red
                                )
                            }
                        }

                    }
                    Spacer(Modifier.height(20.dp))
                }
            }
        }
    }
}

@Composable
fun Bottom(){

    Row(modifier = Modifier.fillMaxSize(),
        verticalAlignment = Alignment.Bottom) {
        Row(modifier = Modifier.fillMaxWidth()
            .background(color = Color.White)
            .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically) {

            Icon(Icons.Default.Home, contentDescription = "",
                Modifier.size(25.dp))

            Icon(Icons.Default.Search, contentDescription = "",
                Modifier.size(25.dp))

            Icon(Icons.Default.Notifications, contentDescription = "",
                Modifier.size(25.dp))

            Icon(Icons.Default.Person, contentDescription = "",
                Modifier.size(25.dp))
        }
    }

}