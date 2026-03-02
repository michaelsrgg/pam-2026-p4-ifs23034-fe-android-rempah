package org.delcom.pam_p4_ifs23034.network.spices.service

import okhttp3.MultipartBody
import okhttp3.RequestBody
import org.delcom.pam_p4_ifs23034.network.data.ResponseMessage
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpice
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpiceAdd
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpices
import retrofit2.http.*

interface SpiceApiService {

    @GET("spices")
    suspend fun getAllSpices(
        @Query("search") search: String? = null
    ): ResponseMessage<ResponseSpices?>

    @Multipart
    @POST("spices")
    suspend fun postSpice(
        @Part("nama") nama: RequestBody,
        @Part("jenis") jenis: RequestBody,
        @Part file: MultipartBody.Part
    ): ResponseMessage<ResponseSpiceAdd?>

    @GET("spices/{spiceId}")
    suspend fun getSpiceById(
        @Path("spiceId") spiceId: String
    ): ResponseMessage<ResponseSpice?>

    @Multipart
    @PUT("spices/{spiceId}")
    suspend fun putSpice(
        @Path("spiceId") spiceId: String,
        @Part("nama") nama: RequestBody,
        @Part("jenis") jenis: RequestBody,
        @Part file: MultipartBody.Part? = null
    ): ResponseMessage<String?>

    @DELETE("spices/{spiceId}")
    suspend fun deleteSpice(
        @Path("spiceId") spiceId: String
    ): ResponseMessage<String?>
}