package com.pigasor.diyalizulasim.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay

// Ana ekran listelerini aşağı çekerek yenilemeyi sağlar.
// listeVar=false iken içerik kendi kaydırmasını alır; böylece boş ekranda da çekme algılanır.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun YenilemeKutusu(
    onYenile: () -> Unit,
    listeVar: Boolean,
    modifier: Modifier = Modifier,
    icerik: @Composable ColumnScope.() -> Unit
) {
    var yenileniyor by remember { mutableStateOf(false) }
    LaunchedEffect(yenileniyor) {
        if (yenileniyor) {
            // Veri canlı dinleyicilerle gelir; gösterge kısa süre sonra kapanır.
            delay(900)
            yenileniyor = false
        }
    }
    PullToRefreshBox(
        isRefreshing = yenileniyor,
        onRefresh = {
            yenileniyor = true
            onYenile()
        },
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .then(if (listeVar) Modifier else Modifier.verticalScroll(rememberScrollState())),
            content = icerik
        )
    }
} // YenilemeKutusu: tüm rol panellerinde ortak aşağı çek-yenile davranışı.
