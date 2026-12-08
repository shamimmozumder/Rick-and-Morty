
package com.sslwireless.rickandmorty.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.sslwireless.rickandmorty.data.local.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCharacter(character: CharacterEntity)

    @Delete
    suspend fun deleteCharacter(character: CharacterEntity)

    @Query("SELECT * FROM characters ORDER BY name ASC")
    fun getAllFavorites(): Flow<List<CharacterEntity>>

    @Query("SELECT * FROM characters WHERE id = :characterId")
    suspend fun getFavoriteById(characterId: Int): CharacterEntity?

    @Query("SELECT EXISTS(SELECT 1 FROM characters WHERE id = :characterId)")
    fun isFavorite(characterId: Int): Flow<Boolean>

}
