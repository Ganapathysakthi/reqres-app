package com.example.reqresapp.data.repository

import com.example.reqresapp.data.api.ApiService
import com.example.reqresapp.data.db.UserDao
import com.example.reqresapp.data.db.UserEntity
import com.example.reqresapp.data.model.LoginRequest

class UserRepository(private val api: ApiService, private val userDao: UserDao) {

    suspend fun login(email: String, password: String): String? {
        val res = api.login(LoginRequest(email, password))
        return if (res.isSuccessful) res.body()?.token else null
    }

    suspend fun fetchAndSaveUsers() {
        val res = api.getUsers()
        if (res.isSuccessful) {
            val list = res.body()?.data?.map {
                UserEntity(
                    id = it.id,
                    email = it.email,
                    firstName = it.first_name,
                    lastName = it.last_name,
                    avatar = it.avatar
                )
            } ?: emptyList()
            if (list.isNotEmpty()) userDao.insertUsers(list)
        }
    }

    fun getAll() = userDao.getAllUsers()
    fun search(q: String) = userDao.search(q)
}