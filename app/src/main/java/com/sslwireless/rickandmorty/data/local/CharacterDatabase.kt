
package com.sslwireless.rickandmorty.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sslwireless.rickandmorty.data.local.dao.CharacterDao
import com.sslwireless.rickandmorty.data.local.entity.CharacterEntity

@Database(
    entities = [CharacterEntity::class],
    version = 1,
    exportSchema = false
)
abstract class CharacterDatabase : RoomDatabase() {

    abstract fun characterDao(): CharacterDao

}
