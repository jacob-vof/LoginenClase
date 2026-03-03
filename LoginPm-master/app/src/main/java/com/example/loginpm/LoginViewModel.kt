package com.example.loginpm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

// Interfaz para poder mostrar mensajes Toast desde el ViewModel
// La vista (Activity o Fragment) implementará esta interfaz

interface ToastCallBack{


    fun showToast(message:String)
}


class LoginViewModel: ViewModel() , ToastCallBack{

    // LiveData que almacenan email y password.
    // Al ser MutableLiveData pueden cambiar su valor
    // y notificar automáticamente a la vista cuando cambien.

     var email = MutableLiveData<String?>()
     var password = MutableLiveData<String?>()


    // LiveData para mostrar mensajes de error en la vista
    // Se usan para comunicar errores al usuario.

    // LiveData interno que guardará el usuario válido
     var emailError = MutableLiveData<String?>()
    var passwordError= MutableLiveData<String?>()

    // LiveData interno que guardará el usuario válido
     private var userMutableLivedata: MutableLiveData<User>?

     init{

        userMutableLivedata= MutableLiveData()
     }

      var callback : ToastCallBack? = null


    fun OnSingInClicked(){

        // Limpia errores anteriores
        emailError.value=null
        passwordError.value= null

        // Crea un objeto User con los valores actuales
       val user = User(email.value, password.value)

        if(email.value == null || email.value!!.isEmpty()){

            emailError.value = "ENTER EMAIL ADDRESS"

        }

        if(!user.isEmailValid){

            emailError.value = "ENTER A VALID EMAIL ADDRESS "

        }
        if(password.value == null || password.value!!.isEmpty()){

            passwordError.value = "ENTER PASSWORD"

        }

        // Validación 4: verificar que tenga más de 5 caracteres

        if(!user.isPasswordLengthGreterThan5){

            passwordError.value ="Password Length should be greater than 5"
            return
        }
        // Si todo es correcto:
        // Se guarda el usuario en el LiveData
        userMutableLivedata!!.value = user
        showToast("Datos válidos")

        email.value = null
        password.value = null



    }
     // Exponemos un LiveData público (solo lectura)
    // La vista puede observar este LiveData
       val user: LiveData<User>
         get(){
             // Si por alguna razón es null, lo inicializa
             if(userMutableLivedata == null){

                 userMutableLivedata = MutableLiveData()
             }
             return  userMutableLivedata!!

         }




    override fun showToast(message: String) {
    callback?.showToast(message)
    }
}



