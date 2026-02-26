package com.example.dogspas

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.dogspas.ui.theme.DogSpasTheme
import com.mapbox.geojson.Point
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.extension.compose.style.MapStyle
import com.mapbox.maps.extension.compose.style.rememberStyleState


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
            setContent {
                // Create a map
                MapboxMap(
                    Modifier.fillMaxSize(),
                    scaleBar = { },
                    style = {
                        MapStyle(
                            style = "mapbox://styles/examples/cm37hh1nx017n01qk2hngebzt",  //Appends custom style to the map, overriding default style and passing in relevant data
                            styleState = rememberStyleState {
                                styleInteractionsState
                                    .onLayerClicked(id = "dog-groomers-3o4sdb") { feature, context ->

                                        Log.d("Mapbox", feature.properties.toString());
                                        true
                                    }
                                    .onLayerClicked(id="dog-groomers-boston-marker") { feature, context ->

                                        Log.d("Mapbox", feature.properties.toString());
                                        true

                                    }
                            }
                        )
                    },
                    // Sets viewport over Boston MA
                    mapViewportState = rememberMapViewportState {
                        setCameraOptions {
                            zoom(7.0)
                            center(Point.fromLngLat(-71.09290,42.34622))
                            pitch(0.0)
                            bearing(0.0)
                        }
                    },
                )
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DogSpasTheme {
        Greeting("Android")
    }
}