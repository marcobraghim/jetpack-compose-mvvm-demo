package br.com.mvvmdemo.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.com.mvvmdemo.viewmodel.HomeViewModel

@Composable
fun HomePage(modifier: Modifier = Modifier, viewModel: HomeViewModel) {
    val count = viewModel.count.collectAsState()
    val userData = viewModel.userData.observeAsState()
    val isLoading = viewModel.isLoading.observeAsState()

    Column (
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Text(text = "Count: ${count.value}")
      Button(onClick = {
        viewModel.getUserData()
      }) {
        Text(text = "Get Data")
      }

      if (isLoading.value ?: false) {
        CircularProgressIndicator()
      } else {
        userData.value?.name?.let {
          Text(text = "Name: $it")
        }
      }
    }
}

@Preview(showBackground = true)
@Composable
fun HomePagePreview(modifier: Modifier = Modifier) {
  HomePage(modifier, viewModel = HomeViewModel())
}