package com.mibanca.com.data.datasource

import javax.inject.Inject

class AuthDataSource @Inject constructor() {

    fun login(user: String, pass: String): Boolean {
        return user == "abcdef" && pass == "123456"
    }
}