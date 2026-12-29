package dev.gregwhatley.redzone.service.location

import android.Manifest
import android.app.Application
import android.location.Location
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.LocationListener
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.LocationSource
import dev.gregwhatley.redzone.ui.viewmodel.FetchResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlin.time.Duration.Companion.seconds

class LocationService(app: Application): AndroidViewModel(app), LocationSource {
    private val mLocation: MutableStateFlow<FetchResult<Location>> = MutableStateFlow(FetchResult.loading())
    private val client = LocationServices.getFusedLocationProviderClient(app)

    val location = mLocation.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5.seconds),
        initialValue = FetchResult.loading()
    )

    private class InternalLocationCallback(private val handler: (Location) -> Unit): LocationListener {
        override fun onLocationChanged(p0: Location) {
            handler(p0)
        }
    }

    init {
        Log.i("LocationService", "Init")
    }

    private var mCallback: InternalLocationCallback? = null

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override fun activate(p0: LocationSource.OnLocationChangedListener) {
        Log.i("LocationService", "Activated")
        client.locationAvailability
            .addOnSuccessListener { availability ->
                Log.i("LocationService", "Availability: ${availability.isLocationAvailable}")
                if (availability.isLocationAvailable) {
                    val callback = InternalLocationCallback {
                        Log.i("LocationService", "Update: ${it.latitude}, ${it.longitude}")
                        p0.onLocationChanged(it)
                        mLocation.value = FetchResult.success(it)
                    }
                    mCallback = callback
                    client.requestLocationUpdates(
                        LocationRequest.Builder(Priority.PRIORITY_BALANCED_POWER_ACCURACY, 1000L).setMaxUpdateAgeMillis(Long.MAX_VALUE).build(),
                        callback,
                        null
                    )
                }
            }
            .addOnFailureListener { error ->
                Log.e("LocationService", "Availability failure: $error")
                mLocation.value = FetchResult.failure(error)
            }
    }

    override fun deactivate() {
        Log.i("LocationService", "Deactivated")
        mCallback?.let {
            client.removeLocationUpdates(it)
        }
        mCallback = null
    }
}