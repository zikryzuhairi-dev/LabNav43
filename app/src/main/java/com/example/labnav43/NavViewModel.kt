package com.example.labnav43

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class NavViewModel : ViewModel() {
    // The single source of truth: which destination is selected
    private val _destination = MutableLiveData(R.id.nav_home)
    val destination: LiveData<Int> = _destination
    fun navigateTo(itemId: Int) {
        if (_destination.value != itemId) {
            _destination.value = itemId
        }
    }
}
