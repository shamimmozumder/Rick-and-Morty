
package com.sslwireless.rickandmorty.data.mapper

import com.sslwireless.rickandmorty.data.local.entity.CharacterEntity
import com.sslwireless.rickandmorty.data.remote.CharacterDto

fun CharacterDto.toCharacterEntity(): CharacterEntity {
    return CharacterEntity(
        id = id,
        name = name,
        status = status,
        species = species,
        image = image
    )
}
