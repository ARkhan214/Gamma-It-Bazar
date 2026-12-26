package com.gammasoft.gammaitbazar

import com.gammasoft.gammaitbazar.connectivity.ConnectivityRepository
import com.gammasoft.gammaitbazar.connectivity.InternetChecker
import com.gammasoft.gammaitbazar.connectivity.NetworkObserver
import com.gammasoft.gammaitbazar.core.model.AppState
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

/**
 * ConnectivityRepository & AppState Unit Tests.
 */
class ConnectivityRepositoryTest {

    @Test
    fun testInitialAppStateIsSplash() {
        val networkObserver = NetworkObserver()
        val internetChecker = InternetChecker()
        val repository = ConnectivityRepository(networkObserver, internetChecker)

        assertEquals(AppState.Splash, repository.appState.value)
    }

    @Test
    fun testSplashTransitionFinished() {
        val networkObserver = NetworkObserver()
        val internetChecker = InternetChecker()
        val repository = ConnectivityRepository(networkObserver, internetChecker)

        repository.onSplashFinished()
        assertNotNull(repository.appState.value)
    }
}
