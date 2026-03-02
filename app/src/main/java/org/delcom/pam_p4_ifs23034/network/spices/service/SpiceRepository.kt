package org.delcom.pam_p4_ifs23034.network.spices.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23034.helper.SuspendHelper
import org.delcom.pam_p4_ifs23034.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpice
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpiceAdd
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpices

class SpiceRepository(private val spiceApiService: SpiceApiService) : ISpiceRepository {

    override suspend fun getAllSpices(search: String?): ResponseMessage<ResponseSpices?> {
        return SuspendHelper.safeApiCall { spiceApiService.getAllSpices(search) }
    }

    override suspend fun postSpice(nama: RequestBody, jenis: RequestBody, file: MultipartBody.Part): ResponseMessage<ResponseSpiceAdd?> {
        return SuspendHelper.safeApiCall { spiceApiService.postSpice(nama, jenis, file) }
    }

    override suspend fun getSpiceById(spiceId: String): ResponseMessage<ResponseSpice?> {
        return SuspendHelper.safeApiCall { spiceApiService.getSpiceById(spiceId) }
    }

    override suspend fun putSpice(spiceId: String, nama: RequestBody, jenis: RequestBody, file: MultipartBody.Part?): ResponseMessage<String?> {
        return SuspendHelper.safeApiCall { spiceApiService.putSpice(spiceId, nama, jenis, file) }
    }

    override suspend fun deleteSpice(spiceId: String): ResponseMessage<String?> {
        return SuspendHelper.safeApiCall { spiceApiService.deleteSpice(spiceId) }
    }
}