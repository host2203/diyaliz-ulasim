package com.pigasor.diyalizulasim

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.pigasor.diyalizulasim.ui.DiyalizUlasimTheme
import com.pigasor.diyalizulasim.ui.TemaTercihi

class MainActivity : ComponentActivity() {

    private companion object {
        // useEmulator süreç başına bir kez çağrılabilir; Activity yeniden oluşunca tekrar çağrılmaz.
        var emulatorBagli = false
    }

    // Android 13+ için bildirim izni isteğini sonuçlandırır.
    private val bildirimIzni = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { /* İzin verilmezse uygulama içi bildirim merkezi kullanılmaya devam eder. */ }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        yerelEmulatoruBagla()
        enableEdgeToEdge()
        bildirimIzniIste()
        TemaTercihi.yukle(this)
        setContent {
            DiyalizUlasimTheme {
                AppNavigation()
            }
        }
    } // onCreate: izin isteğini başlatır, temayı ve gezinme grafiğini yükler.

    // Yalnızca -PfirebaseEmulator ile derlenen debug sürümünde yerel Auth/Firestore emülatörüne bağlanır.
    private fun yerelEmulatoruBagla() {
        val host = BuildConfig.FIREBASE_EMULATOR
        if (host.isBlank() || emulatorBagli) return
        FirebaseAuth.getInstance().useEmulator(host, 9099)
        FirebaseFirestore.getInstance().useEmulator(host, 8080)
        emulatorBagli = true
    } // yerelEmulatoruBagla: Firebase ilk kullanılmadan önce çağrılmalıdır.

    // Yalnızca Android 13 ve üzerinde çalışma zamanı bildirim izni ister.
    private fun bildirimIzniIste() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            bildirimIzni.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    } // bildirimIzniIste: eski Android sürümlerinde gereksiz izin penceresi açmaz.
} // MainActivity: uygulamanın tek giriş noktasıdır; Compose arayüzünü yükler.
