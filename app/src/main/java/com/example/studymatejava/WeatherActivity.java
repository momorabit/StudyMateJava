package com.example.studymatejava;

import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONObject;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;

import javax.net.ssl.HttpsURLConnection;

public class WeatherActivity extends AppCompatActivity {

    TextView tvTemperature, tvWind;
    Button btnRefreshWeather;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        // Connect XML views with Java
        tvTemperature = findViewById(R.id.tvTemperature);
        tvWind = findViewById(R.id.tvWind);
        btnRefreshWeather = findViewById(R.id.btnRefreshWeather);

        // Load weather when screen opens
        new DownloadWeather().execute();

        // Refresh weather when button is clicked
        btnRefreshWeather.setOnClickListener(v -> {
            tvTemperature.setText("Temperature: Loading...");
            tvWind.setText("Wind Speed: Loading...");
            new DownloadWeather().execute();
        });
    }

    // This class gets weather data from API in background
    private class DownloadWeather extends AsyncTask<Void, Void, String> {

        @Override
        protected String doInBackground(Void... voids) {
            String result = "";

            try {
                // Weather API for Balıkesir
                URL url = new URL("https://api.open-meteo.com/v1/forecast?latitude=39.65&longitude=27.89&current=temperature_2m,wind_speed_10m");

                HttpsURLConnection connection = (HttpsURLConnection) url.openConnection();
                InputStream inputStream = connection.getInputStream();
                InputStreamReader reader = new InputStreamReader(inputStream);

                int data = reader.read();

                while (data != -1) {
                    result += (char) data;
                    data = reader.read();
                }

                return result;

            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);

            try {
                if (s == null) {
                    Toast.makeText(WeatherActivity.this, "Weather data not found", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Convert API response to JSON object
                JSONObject jsonObject = new JSONObject(s);
                JSONObject current = jsonObject.getJSONObject("current");

                String temperature = current.getString("temperature_2m");
                String windSpeed = current.getString("wind_speed_10m");

                tvTemperature.setText("Temperature: " + temperature + " °C");
                tvWind.setText("Wind Speed: " + windSpeed + " km/h");

            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(WeatherActivity.this, "JSON error", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
