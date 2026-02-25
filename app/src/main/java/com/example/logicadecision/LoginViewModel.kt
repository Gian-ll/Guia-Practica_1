package com.example.logicadecision
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel(){
    private val _resultado = MutableLiveData("Esperando la clave")
    val resultado:LiveData<String>get() = _resultado
    fun validarClave(pass:String){
        if(pass == "1234") {
            _resultado.value = "Acceso Concedido"
        } else{
            _resultado.value = "Clave Incorrecta"
        }
    }
}