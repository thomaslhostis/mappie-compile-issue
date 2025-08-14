package com.thomaslhostis.mappiecompileissue.mappers

import kotlinx.datetime.toKotlinLocalDate
import tech.mappie.api.ObjectMappie

object JavaToKotlinLocalDateMapper : ObjectMappie<java.time.LocalDate, kotlinx.datetime.LocalDate>() {
    override fun map(from: java.time.LocalDate) = from.toKotlinLocalDate()
}