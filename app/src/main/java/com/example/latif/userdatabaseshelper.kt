package com.example.latif

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper


class userdatabaseshelper(context: Context) {
    SQLliteOpenHelper(context, DATABASE_NAME, factory:null, DATABASE_VERSION)

    object {

    private const val DATABASE_NAME = "user_db"
    private const val DATABASE_VERSION = 1
    private const val TABLE_USER = "user"
    private const val COLUM_ID = "id"
    private const val COLUM_USERNAME = "username"
    private const val COLUM_PASSWORD = "password"
}
    override fun onCreate(db: SQLiteDatabase) {

        val TABLE_USER = ""
        val createuserTable ="""
            CREATE TABLE $TABLE_USER (
            
    
    
            
        
       
        }
    }
}