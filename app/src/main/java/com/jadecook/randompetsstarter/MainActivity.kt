package com.jadecook.randompetsstarter

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codepath.asynchttpclient.AsyncHttpClient
import com.codepath.asynchttpclient.callback.JsonHttpResponseHandler
import okhttp3.Headers
import org.json.JSONArray

class MainActivity : AppCompatActivity() {

    private lateinit var rvPets: RecyclerView
    private val petList: MutableList<String> = mutableListOf()
    private val adapter: PetAdapter = PetAdapter(petList)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvPets = findViewById(R.id.pet_list)
        rvPets.adapter = adapter
        rvPets.layoutManager = LinearLayoutManager(this)
        rvPets.addItemDecoration(DividerItemDecoration(this, LinearLayoutManager.VERTICAL))

        fetchDogImages()
    }

    private fun fetchDogImages() {
        val client = AsyncHttpClient()
        val url = "https://dog.ceo/api/breeds/image/random/20"

        client.get(url, object : JsonHttpResponseHandler() {
            override fun onSuccess(statusCode: Int, headers: Headers, json: JSON) {
                Log.i("Dog Success", json.jsonObject.toString())

                val arr: JSONArray = json.jsonObject.getJSONArray("message")
                for (i in 0 until arr.length()) {
                    petList.add(arr.getString(i))
                }
                adapter.notifyDataSetChanged()
            }

            override fun onFailure(
                statusCode: Int,
                headers: Headers?,
                response: String,
                throwable: Throwable?
            ) {
                Log.e("Dog Failure", "status=$statusCode, response=$response", throwable)
            }
        })
    }
}
