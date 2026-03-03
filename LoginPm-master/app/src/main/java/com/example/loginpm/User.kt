package com.example.loginpm

import android.util.Patterns
import org.intellij.lang.annotations.Pattern

class User (

    private val email : String?,
    private val password : String?
) {
    // Devuelve el email.
    // Si email es null, retorna una cadena vacía para evitar errores.


    fun getEmail() : String{

        return email ?: ""
    }


    // Devuelve la contraseña.
    // Si password es null, retorna una cadena vacía.

    fun getPassword(): String {

        return password ?: ""
    }

    // Propiedad calculada que valida si el email tiene un formato correcto.
    // Usa Patterns.EMAIL_ADDRESS (utilidad de Android).
    // Retorna true si el email es válido.


      val isEmailValid: Boolean
          get() = !email.isNullOrEmpty() &&
                  Patterns.EMAIL_ADDRESS.matcher(email).matches()



    // Propiedad calculada que verifica que la contraseña
    // tenga más de 5 caracteres.
    // Retorna true si la longitud es mayor a 5.


     val isPasswordLengthGreterThan5 : Boolean
         get() = getPassword().length > 5



}