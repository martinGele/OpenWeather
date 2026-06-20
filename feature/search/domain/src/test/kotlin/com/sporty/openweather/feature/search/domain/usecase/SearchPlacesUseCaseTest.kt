package com.sporty.openweather.feature.search.domain.usecase

import com.sporty.openweather.feature.search.domain.model.Coordinates
import com.sporty.openweather.feature.search.domain.model.Place
import com.sporty.openweather.feature.search.domain.repository.LocationSearchRepository
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertNull
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertNotEquals
import org.junit.Test

class SearchPlacesUseCaseTest {


    val places = listOf(
        Place(
            name = "New York",
            country = "US",
            state = "New York",
            coordinates = Coordinates(latitude = 40.7128, longitude = -74.0060)
        )
    )
    private val locationRepository: LocationSearchRepository = FakeLocationSearchRepository()

    @Test
    fun `trim query before delegation to repository`() = runTest {
        val repository =
            FakeLocationSearchRepository(places)

        val useCase = SearchPlacesUseCase(repository)
        useCase("London")

        assertEquals("London", repository.lastQuery)
    }


    @Test
    fun `trim query before delegation to repository wrong search`() = runTest {
        val repository =
            FakeLocationSearchRepository(places)

        val useCase = SearchPlacesUseCase(repository)
        useCase("London")

        assertNotEquals("New York", repository.lastQuery)
    }

    @Test
    fun `return empty without calling repository`() = runTest {
        val repository =
            FakeLocationSearchRepository(places)

        val useCase = SearchPlacesUseCase(repository)
        val result = useCase("")

        assertTrue(result.isEmpty())
        assertNull(repository.lastQuery)
    }
}