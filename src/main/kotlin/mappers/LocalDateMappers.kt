package com.thomaslhostis.mappiecompileissue.mappers

import kotlinx.datetime.toJavaLocalDate
import kotlinx.datetime.toKotlinLocalDate
import tech.mappie.api.ObjectMappie

object LocalDateMappers : ObjectMappie<java.time.LocalDate, kotlinx.datetime.LocalDate>() {
    override fun map(from: java.time.LocalDate): kotlinx.datetime.LocalDate = from.toKotlinLocalDate()
}

object KotlinToJavaLocalDate : ObjectMappie<kotlinx.datetime.LocalDate, java.time.LocalDate>() {
    override fun map(from: kotlinx.datetime.LocalDate): java.time.LocalDate = from.toJavaLocalDate()
}
