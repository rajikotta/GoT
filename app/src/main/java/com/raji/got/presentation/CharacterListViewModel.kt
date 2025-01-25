package com.raji.got.presentation

import androidx.lifecycle.viewModelScope
import com.raji.got.data.GotCharacter
import com.raji.got.data.GotRemoteDataSource
import com.raji.got.data.network.onError
import com.raji.got.data.network.onSuccess
import com.raji.got.data.network.toUIText
import kotlinx.coroutines.launch

class CharacterListViewModel
constructor(private val remoteDataSource: GotRemoteDataSource) :
    BaseViewModel<CharacterListViewState, CharacterListViewEvent, CharacterListViewAction>() {

    override val initialViewState: CharacterListViewState = CharacterListViewState.Default

    init {
        applyAction(CharacterListViewAction.GetList)
    }

    override fun processAction(action: CharacterListViewAction) {
        when (action) {
            is CharacterListViewAction.GetList -> getCharacterList()
            is CharacterListViewAction.GetDetails -> {

            }
        }
    }


    private fun getCharacterList() = viewModelScope.launch {

        remoteDataSource.getCharacterList().onSuccess { data ->
            val state = CharacterListViewState.DataReady(data)
            updateViewState(state)
        }.onError { error ->
            sendEvent(CharacterListViewEvent.Message(error.toUIText()))
        }

    }
}


sealed class CharacterListViewState {
    data object Default : CharacterListViewState()
    data class DataReady(
        val list: List<GotCharacter>
    ) : CharacterListViewState()
}

sealed class CharacterListViewEvent {
    data class Message(val message: UiText) : CharacterListViewEvent()
}

sealed class CharacterListViewAction {
    object GetList : CharacterListViewAction()
    data class GetDetails(val character: GotCharacter) : CharacterListViewAction()
}


