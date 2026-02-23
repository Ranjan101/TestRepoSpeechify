package com.example.kotlincomposedemo

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
data class Person(val name: String, val age: Int);
class MyViewModel : ViewModel() {
    val intstate= MutableLiveData<Person>();
    val selectedItem: LiveData<Person> = intstate


    fun loadData() {
        intstate.value=Person("John", 30,);

        viewModelScope.launch(Dispatchers.Main) {

        }



    }


}