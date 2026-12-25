package com.halil.ozel.recyclerviewsample

import android.app.Application
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import coil3.request.crossfade
import dagger.hilt.android.HiltAndroidApp
import okhttp3.Dispatcher
import okhttp3.OkHttpClient

@HiltAndroidApp
class MyApplication : Application(), SingletonImageLoader.Factory {

    override fun newImageLoader(context: PlatformContext): ImageLoader =
        ImageLoader.Builder(context)
            .components { add(OkHttpNetworkFetcherFactory(callFactory = { imageClient() })) }
            .crossfade(true)
            .build()

    /**
     * Wikimedia rejects the default name of HTTP libraries, so the app sends its own. It also
     * limits how fast one client may download: two images at a time, and another try after a 429.
     */
    private fun imageClient() = OkHttpClient.Builder()
        .dispatcher(Dispatcher().apply { maxRequestsPerHost = 2 })
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .header("User-Agent", "LazycolumnDataGrid/${BuildConfig.VERSION_NAME} (Android sample app)")
                .build()
            var response = chain.proceed(request)
            var tries = 1
            while (response.code == 429 && tries < 4) {
                val seconds = response.header("Retry-After")?.toLongOrNull() ?: (2L * tries)
                response.close()
                Thread.sleep(seconds.coerceIn(1, 10) * 1_000)
                response = chain.proceed(request)
                tries++
            }
            response
        }
        .build()
}
