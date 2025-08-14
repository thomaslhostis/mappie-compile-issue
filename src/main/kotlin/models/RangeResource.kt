package com.thomaslhostis.mappiecompileissue.models

import kotlinx.datetime.LocalDate

class RangeResource(
    val startsOn: LocalDate,
    val endsOn: LocalDate,
)