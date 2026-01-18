package com.horclotkworkproject.citysightseeingrussia

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.ScrollView

class MainActivity : AppCompatActivity() {

    private val cities = CitiesRepository.list

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupCitySpinner()
    }

    private fun setupCitySpinner() {
        val spinner: Spinner = findViewById(R.id.citySpinner)
        val cityNames = cities.map { it.name }
        
        val adapter = ArrayAdapter(this, R.layout.spinner_item, cityNames)
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                updateUIForCity(cities[position])
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun updateUIForCity(city: City) {
        // Карточка 1
        findViewById<View>(R.id.card_tour_24h)?.visibility = if (city.isTour24hVisible) View.VISIBLE else View.GONE
        findViewById<TextView>(R.id.tour_24h_title)?.text = city.tour24hTitle
        findViewById<TextView>(R.id.tour_24h_subtitle)?.text = city.tour24hSubtitle
        findViewById<Button>(R.id.tour_24h_button)?.setOnClickListener { openUrl(city.tour24hUrl) }

        // Карточка 2
        findViewById<View>(R.id.card_boat_tour)?.visibility = if (city.isBoatTourVisible) View.VISIBLE else View.GONE
        findViewById<TextView>(R.id.boat_tour_title)?.text = city.boatTourTitle
        findViewById<TextView>(R.id.boat_tour_subtitle)?.text = city.boatTourSubtitle
        findViewById<Button>(R.id.boat_tour_button)?.setOnClickListener {
            if (city.boatTourUrl == "SHOW_POPUP") {
                showInfoFragment(city.boatTourPopupInfo)
            } else {
                openUrl(city.boatTourUrl)
            }
        }

        // Карточка 3
        findViewById<View>(R.id.card_guided_tour)?.visibility = if (city.isGuidedTourVisible) View.VISIBLE else View.GONE
        findViewById<TextView>(R.id.guided_tour_title)?.text = city.guidedTourTitle
        findViewById<TextView>(R.id.guided_tour_subtitle)?.text = city.guidedTourSubtitle
        findViewById<Button>(R.id.guided_tour_button)?.setOnClickListener {
             if (city.guidedTourUrl == "SHOW_GUIDED_POPUP") {
                showInfoFragment(city.guidedTourPopupInfo)
            } else {
                openUrl(city.guidedTourUrl)
            }
        }

        // Карточка 4 (Panorama Tour)
        findViewById<View>(R.id.card_panorama_tour)?.visibility = if (city.isPanoramaTourVisible) View.VISIBLE else View.GONE
        findViewById<TextView>(R.id.panorama_tour_title)?.text = city.panoramaTourTitle
        findViewById<Button>(R.id.panorama_tour_button)?.setOnClickListener { openUrl(city.panoramaTourUrl) }

        // Карточка: Combo 2
        findViewById<View>(R.id.card_combo2)?.visibility = if (city.isCombo2Visible) View.VISIBLE else View.GONE
        findViewById<TextView>(R.id.combo2_title)?.text = city.combo2Title
        findViewById<Button>(R.id.combo2_button)?.setOnClickListener { openUrl(city.combo2Url) }

        // Карточка: Combo 3
        findViewById<View>(R.id.card_combo3)?.visibility = if (city.isCombo3Visible) View.VISIBLE else View.GONE
        findViewById<TextView>(R.id.combo3_title)?.text = city.combo3Title
        findViewById<Button>(R.id.combo3_button)?.setOnClickListener { openUrl(city.combo3Url) }

        // Расписание и Вакансии
        findViewById<View>(R.id.card_routes_schedule)?.visibility = if (city.isRoutesScheduleVisible) View.VISIBLE else View.GONE
        findViewById<Button>(R.id.RouteButton2)?.setOnClickListener { 
             // Плавный скролл к маршрутам
             val scrollView = findViewById<ScrollView>(R.id.scrollViewMain)
             val targetView = findViewById<View>(R.id.Text3)
             scrollView.post {
                 // Добавляем небольшую задержку, чтобы макет успел отрисоваться
                 targetView.postDelayed({
                     val targetTop = targetView.top
                     scrollView.smoothScrollTo(0, targetTop)
                 }, 100) // 100ms задержка
             }
        }
        
        findViewById<Button>(R.id.vacanciesButton)?.setOnClickListener { // Changed ID here
            showInfoFragment(city.vacanciesInfo)
        }

        // Маршруты
        findViewById<View>(R.id.route_1_card)?.visibility = if (city.isRoute1Visible) View.VISIBLE else View.GONE
        findViewById<TextView>(R.id.route_1_title)?.text = city.route1Title
        findViewById<TextView>(R.id.route_1_description)?.text = city.route1Description
        findViewById<Button>(R.id.route_1_button)?.setOnClickListener { openUrl(city.route1Url) }

        findViewById<View>(R.id.route_2_card)?.visibility = if (city.isRoute2Visible) View.VISIBLE else View.GONE
        findViewById<TextView>(R.id.route_2_title)?.text = city.route2Title
        findViewById<TextView>(R.id.route_2_description)?.text = city.route2Description
        findViewById<Button>(R.id.route_2_button)?.setOnClickListener { openUrl(city.route2Url) }

        // Нижние кнопки
        findViewById<Button>(R.id.RentButton)?.setOnClickListener { showInfoFragment(city.rentInfo) }
        findViewById<Button>(R.id.GroupButton)?.setOnClickListener { showInfoFragment(city.groupInfo) }
        findViewById<Button>(R.id.freeButton)?.setOnClickListener { showInfoFragment(city.freeCategoriesInfo) }
    }

    private fun openUrl(url: String) {
        if (url.isEmpty() || url == "YOUR_URL_HERE") return
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        } catch (e: Exception) { }
    }

    private fun showInfoFragment(info: String) {
        if (info.isEmpty()) return
        val bundle = Bundle()
        bundle.putString("infoText", info)
        val fragment = InfoFragment()
        fragment.arguments = bundle
        supportFragmentManager.beginTransaction()
            .replace(R.id.frameLayout, fragment)
            .addToBackStack(null)
            .commit()
    }
}
