package com.thomaslhostis.mappiecompileissue.mappers

import com.thomaslhostis.mappiecompileissue.models.Range
import com.thomaslhostis.mappiecompileissue.models.RangeResource
import tech.mappie.api.ObjectMappie

object RangeToResource : ObjectMappie<Range, RangeResource>()
object ResourceToRange : ObjectMappie<RangeResource, Range>()

// Modify this comment and build to reproduce
