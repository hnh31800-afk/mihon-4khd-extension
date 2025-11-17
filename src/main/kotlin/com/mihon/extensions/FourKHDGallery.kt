package com.mihon.extensions

import org.jsoup.Jsoup
import org.jsoup.nodes.Document

class FourKHDGallery {

    fun fetchAlbums(mainUrl: String = "https://www.4khd.com/"): List<String> {
        val doc: Document = Jsoup.connect(mainUrl).get()
        val albumLinks = doc.select(".content-list a")
        return albumLinks.map { it.absUrl("href") }
    }

    fun fetchImages(albumUrl: String): List<String> {
        val images = mutableListOf<String>()
        var nextPage: String? = albumUrl

        while (nextPage != null) {
            val doc = Jsoup.connect(nextPage).get()
            val imgs = doc.select(".content-body img")
            images.addAll(imgs.map { it.absUrl("src") })

            val next = doc.select("a:contains(Next)").firstOrNull()
            nextPage = next?.absUrl("href")
        }
        return images
    }
}