package org.delcom.pam_p4_ifs23034.network.spices.data

import kotlinx.serialization.Serializable

@Serializable
data class ResponseSpices(
    val spices: List<ResponseSpiceData>
)

@Serializable
data class ResponseSpice(
    val spice: ResponseSpiceData
)

@Serializable
data class ResponseSpiceAdd(
    val spiceId: String
)

@Serializable
data class ResponseSpiceData(
    val id: String,
    val nama: String,
    val jenis: String,
    val createdAt: String,
    val updatedAt: String
)