
package com.jarvis.ai.ui

import android.view.ViewGroup
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import kotlinx.coroutines.launch
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

@Composable
fun GlobalMap(
    city: String,
    modifier: Modifier = Modifier
) {
    val scope = rememberCoroutineScope()
    var location by remember(city) {
        mutableStateOf<CityLocation?>(null)
    }

    LaunchedEffect(city) {
        location = findCityLocation(city)
    }

    AndroidView(
        modifier = modifier,
        factory = { context ->
            Configuration.getInstance().userAgentValue =
                context.packageName

            MapView(context).apply {
                setTileSource(TileSourceFactory.MAPNIK)
                setMultiTouchControls(true)
                controller.setZoom(2.0)
                controller.setCenter(GeoPoint(20.0, 0.0))

                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            }
        },
        update = { mapView ->
            location?.let { cityLocation ->
                val point = GeoPoint(
                    cityLocation.latitude,
                    cityLocation.longitude
                )

                mapView.overlays.removeAll {
                    it is Marker
                }

                val marker = Marker(mapView).apply {
                    position = point
                    title = cityLocation.name
                    setAnchor(
                        Marker.ANCHOR_CENTER,
                        Marker.ANCHOR_BOTTOM
                    )
                }

                mapView.overlays.add(marker)
                mapView.controller.animateTo(point)
                mapView.controller.setZoom(12.0)
                mapView.invalidate()
            }
        }
    )
}
