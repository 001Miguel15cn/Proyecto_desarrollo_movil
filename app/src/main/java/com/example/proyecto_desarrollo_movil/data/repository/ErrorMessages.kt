package com.example.proyecto_desarrollo_movil.data.repository

import retrofit2.HttpException
import java.io.IOException

fun Throwable.toUserMessage(): String = when (this) {
    is IOException -> "No hay conexión o el servicio no respondió. Revisa tu internet e inténtalo de nuevo."
    is HttpException -> "El servicio respondió con un error (código ${code()})."
    else -> "Recibimos una respuesta inesperada del servicio."
}
