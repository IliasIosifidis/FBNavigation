package com.example.fbnavigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.catalin.fblikeapp.data.Dessert
import com.catalin.fblikeapp.data.Fruit

@Composable
fun HomeScreen(
    navController: NavHostController, modifier: Modifier
) {
    val desserts = remember { mutableStateOf(Dessert.getAllDesserts()) }
    val fruits = remember { mutableStateOf(Fruit.getAllFruits()) }
    val pageSize = 5
    var currentPage = 0

    LazyColumn(
        modifier = Modifier
            .background(Color.Black)
            .padding(20.dp)
    ) {
        val dessertSize = desserts.value.size
        while (dessertSize > currentPage * pageSize) {
            val from = currentPage * pageSize
            var to = (currentPage + 1) * pageSize
            if (dessertSize < to) {
                to = dessertSize
            }
            val nextDesserts = desserts.value.subList(from, to)
            items(nextDesserts) {
                Column(modifier = Modifier
                    .fillMaxWidth()
                    .clickable { navController.navigate(Destination.Detail.route)})
                {
                    Text(text = it.title, fontWeight = FontWeight.Bold)
                    Image(painter = painterResource(id = it.resId), contentDescription = null)
                    Text(text = it.desc, fontWeight = FontWeight.Thin)
                }
            }

            val fruitFrom = currentPage + pageSize
            var fruitTo = (currentPage + 1) * pageSize
            if (fruits.value.size < fruitTo) {
                fruitTo = fruits.value.size
            }
            val nexFruits = fruits.value.subList(fruitFrom, fruitTo)

            item {
                LazyRow(
                    modifier = Modifier
                        .padding(8.dp)
                        .height(250.dp)
                ) {
                    items(nexFruits) {
                        Box(
                            modifier = Modifier
                                .fillMaxHeight()
                                .width(150.dp)
                                .padding(4.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable(onClick = {})
                        ) {
                            Image(
                                painterResource(it.resId),
                                contentDescription = null,
                                modifier = Modifier.fillParentMaxHeight(),
                                contentScale = ContentScale.FillHeight
                            )
                            Text(
                                text = it.name,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .padding(6.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(Color(0xB92D2D2D))
                                    .padding(horizontal = 6.dp)
                            )
                        }
                    }
                }
            }

            currentPage++
        }
    }
}