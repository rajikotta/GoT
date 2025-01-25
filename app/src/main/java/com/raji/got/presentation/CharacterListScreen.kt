package com.raji.got.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.rememberAsyncImagePainter
import com.raji.got.data.GotCharacter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun CharacterListScreen(modifier: Modifier = Modifier) {
    val viewModel = koinViewModel<CharacterListViewModel>()
    val state by viewModel.viewState.collectAsStateWithLifecycle()


    Box(
        contentAlignment = Alignment.Center, modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {

        if (state is CharacterListViewState.DataReady)
            CharacterListRootView(state = state)
        else {
            CircularProgressIndicator()
        }
    }

}


@Composable
fun CharacterListRootView(modifier: Modifier = Modifier, state: CharacterListViewState?) {
    when (state) {
        is CharacterListViewState.DataReady -> {
            LazyColumn(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(state.list, key = { it.id }) {
                    ListItemView(character = it)
                }

            }
        }

        else -> CircularProgressIndicator()
    }

}


@Composable
fun ListItemView(modifier: Modifier = Modifier, character: GotCharacter) {

    Card(onClick = {}, shape = CardDefaults.shape, colors = CardDefaults.cardColors()) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            var imageLoadResult by remember { mutableStateOf<Result<Painter>?>(null) }

            val painter =
                rememberAsyncImagePainter(model = character.imageUrl, onSuccess = { result ->
                    imageLoadResult = Result.success(result.painter)

                }, onError = { exc ->
                    imageLoadResult = Result.failure(exc.result.throwable)
                })
            if (imageLoadResult?.isSuccess == true) {
                imageLoadResult!!.getOrNull()?.let {


                    Image(
                        painter = it,
                        contentDescription = "",
                        modifier = Modifier
                            .size(90.dp), contentScale = ContentScale.Crop

                    )
                    Column(
                        Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = character.fullName,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(text = character.family)
                    }
                }
            }

        }
    }

}

@Composable
fun ShowSnackBar(
    modifier: Modifier = Modifier,
    snackbarHostState: SnackbarHostState,
    coroutineScope: CoroutineScope, message: String
) {
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            snackbarHostState.showSnackbar(message = message)
        }
    }
}