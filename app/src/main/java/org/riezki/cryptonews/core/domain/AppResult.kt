package org.riezki.cryptonews.core.domain

/**
 * @author riezky maisyar
 */

sealed interface AppResult<out D, out E : ErrorApp> {
    data class Success<out D>(val data: D) : AppResult<D, Nothing>
    data class Error<out E : ErrorApp>(val error: E) :
        AppResult<Nothing, E>
}

inline fun <T, E : ErrorApp, R> AppResult<T, E>.map(map: (T) -> R): AppResult<R, E> {
    return when (this) {
        is AppResult.Error -> AppResult.Error(error)
        is AppResult.Success -> AppResult.Success(map(data))
    }
}

fun <T, E : ErrorApp> AppResult<T, E>.asEmptyDataResult(): EmptyResult<E> {
    return map { }
}

inline fun <T, E : ErrorApp> AppResult<T, E>.onSuccess(action: (T) -> Unit): AppResult<T, E> {
    return when (this) {
        is AppResult.Error -> this
        is AppResult.Success -> {
            action(data)
            this
        }
    }
}

inline fun <T, E : ErrorApp> AppResult<T, E>.onError(action: (E) -> Unit): AppResult<T, E> {
    return when (this) {
        is AppResult.Error -> {
            action(error)
            this
        }

        is AppResult.Success -> this
    }
}

typealias EmptyResult<E> = AppResult<Unit, E>