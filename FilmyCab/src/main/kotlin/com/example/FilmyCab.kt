package com.example

import com.lagradost.cloudstream3.MainAPI
import com.lagradost.cloudstream3.SearchResponse
import com.lagradost.cloudstream3.TvType

class FilmyCab : MainAPI() {

    override var mainUrl = "https://example.com/"
    override var name = "FilmyCab"
    override val supportedTypes = setOf(TvType.Movie)
    override var lang = "en"
    override val hasMainPage = false

    override suspend fun search(query: String): List<SearchResponse> {
        // Add search for your authorized movie catalogue here.
        return emptyList()
    }
}
