package org.delcom.pam_p4_ifs23034.network.spices.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23034.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpice
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpiceAdd
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpices

interface ISpiceRepository {
    suspend fun getAllSpices(search: String? = null): ResponseMessage<ResponseSpices?>
    suspend fun postSpice(nama: RequestBody, jenis: RequestBody, file: MultipartBody.Part): ResponseMessage<ResponseSpiceAdd?>
    suspend fun getSpiceById(spiceId: String): ResponseMessage<ResponseSpice?>
    suspend fun putSpice(spiceId: String, nama: RequestBody, jenis: RequestBody, file: MultipartBody.Part?): ResponseMessage<String?>
    suspend fun deleteSpice(spiceId: String): ResponseMessage<String?>
}