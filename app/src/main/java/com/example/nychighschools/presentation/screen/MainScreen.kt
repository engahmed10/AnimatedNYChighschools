package com.example.nychighschools.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CardColors
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nychighschools.HighSchoolDto
import com.example.nychighschools.HighSchoolViewModel

@SuppressLint("MutableCollectionMutableState")
@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    val viewModel: HighSchoolViewModel = viewModel()


    LaunchedEffect(Unit) {
         viewModel.getHighSchoolData()
    }
    val highSchoolList = viewModel.highSchoolFlow.collectAsState().value
    LazyColumn {
        items(count = highSchoolList.size) {
            item ->
            var degree by remember { mutableStateOf(0F) }

            ElevatedCard(
                modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .padding(8.dp)
                    .graphicsLayer{
                        rotationY = degree
                        transformOrigin = TransformOrigin.Center
                    }
                    .border(1.dp,color = Color.Yellow)
                    .clickable {
                        if(degree == 0F){
                            degree += 360
                        }else{
                            degree -= 360
                        }
                    }.background(Color(0xFF5369FF)),

                colors = CardColors(contentColor =
                    Color(0xFF0C0C06)
                    , containerColor = Color(0xFFBED9CE),
                    disabledContainerColor = Color.Yellow,
                    disabledContentColor = Color.Red
                )
                ) {
                if(degree == 0F){
                    Box(contentAlignment = Alignment.Center, modifier =
                        modifier.fillMaxSize()){
                        Text(text = highSchoolList[item].dbn, Modifier.align(Alignment.TopCenter))
                        Text(text = highSchoolList[item].schoolName, Modifier.align(Alignment.BottomCenter))
                    }
                }else{
                    Box(contentAlignment = Alignment.Center, modifier =
                        modifier.fillMaxSize()){
                        Text(modifier = Modifier.padding(20.dp),text = highSchoolList[item].overviewParagraph)
                    }
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun MainScreenPreview(){
    MainScreen()
}