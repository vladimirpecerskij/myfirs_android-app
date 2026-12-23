package com.bignerdranch.android.networking

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.gson.annotations.SerializedName
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

data class GalleryItem(
    var title: String = "",
    var id: String = "",
    @SerializedName("url_s") var url: String = ""
)

class PhotoResponse {
    @SerializedName("photo")
    lateinit var galleryItems: List<GalleryItem>
}

class FlickrResponse {
    lateinit var photos: PhotoResponse
}

interface FlickrApi {
    @GET("services/rest/?method=flickr.interestingness.getList&format=json&nojsoncallback=1&extras=url_s")
    fun fetchPhotos(@Query("api_key") apiKey: String): Call<FlickrResponse>

    @GET("services/rest/?method=flickr.photos.search&format=json&nojsoncallback=1&extras=url_s")
    fun searchPhotos(@Query("api_key") apiKey: String, @Query("text") query: String): Call<FlickrResponse>
}

/**
 * Модуль 6 (BNR гл. 24; O'Reilly гл. 9, 12): Сетевой репозиторий на базе Retrofit + Gson
 * с отменой активного запроса при уничтожении компонента или новом поиске.
 */
class FlickrFetcher(baseUrl: String = "https://flickr.com") {
    private val flickrApi: FlickrApi
    private var activeCall: Call<FlickrResponse>? = null

    init {
        val retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        flickrApi = retrofit.create(FlickrApi::class.java)
    }

    fun fetchPhotos(apiKey: String, query: String = ""): LiveData<List<GalleryItem>> {
        val responseLiveData = MutableLiveData<List<GalleryItem>>()
        activeCall?.cancel()

        val call = if (query.isBlank()) {
            flickrApi.fetchPhotos(apiKey)
        } else {
            flickrApi.searchPhotos(apiKey, query)
        }
        activeCall = call

        call.enqueue(object : Callback<FlickrResponse> {
            override fun onResponse(call: Call<FlickrResponse>, response: Response<FlickrResponse>) {
                val items = response.body()?.photos?.galleryItems ?: emptyList()
                responseLiveData.value = items.filterNot { it.url.isBlank() }
            }

            override fun onFailure(call: Call<FlickrResponse>, t: Throwable) {
                if (!call.isCanceled) {
                    responseLiveData.value = emptyList()
                }
            }
        })
        return responseLiveData
    }

    fun cancelInFlight() {
        activeCall?.cancel()
    }
}
