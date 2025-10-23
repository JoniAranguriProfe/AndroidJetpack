package com.example.androidjetpack.ui.activities

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import androidx.fragment.app.FragmentContainerView
import androidx.fragment.app.commit
import androidx.navigation.NavController
import androidx.navigation.findNavController
import com.example.androidjetpack.R
import com.example.androidjetpack.domain.model.Pelicula
import com.example.androidjetpack.navigation.PeliculasNavigation
import com.example.androidjetpack.ui.fragments.*

class MainActivity : AppCompatActivity(), BaseViewListener, PeliculasNavigation {

    private lateinit var layoutLoaders: FrameLayout
    private lateinit var fragmentContainerView: FrameLayout

    private lateinit var navController: NavController


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupUI()
        if (savedInstanceState == null) {
            //  navigateToSplashScreen()
        }
    }

    override fun onResume() {
        super.onResume()
        navController = fragmentContainerView.findNavController()
    }

    private fun setupUI() {
        layoutLoaders = findViewById(R.id.layout_loaders)
        fragmentContainerView = findViewById(R.id.fragmentContainerView)
    }

    private fun navigateToSplashScreen() {
        supportFragmentManager.commit {
            setReorderingAllowed(true)
            add(
                R.id.fragmentContainerView,
                SplashScreenFragment(),
                SplashScreenFragment::class.java.simpleName
            )
        }
    }

    override fun navigateToPeliculas() {
        navController.navigate(R.id.go_to_peliculas)
    }

    override fun navigateToDetallesPelicula(pelicula: Pelicula) {
        navController.navigate(
            R.id.go_to_details_pelicula,
            bundleOf(
                PeliculaDetallesFragment.PELICULA to pelicula
            )
        )
    }

    override fun navigateToCrearPelicula() {
        navController.navigate(R.id.go_to_create_pelicula)
    }

    override fun showLoading(showLoading: Boolean) {
        layoutLoaders.visibility = if (showLoading) {
            View.VISIBLE
        } else {
            View.GONE
        }
    }

    override fun showBackIcon(show: Boolean) {
        supportActionBar?.setDisplayHomeAsUpEnabled(show)
    }

    override fun updateToolbarTitle(title: String) {
        supportActionBar?.title = title
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressed()
        }

        return super.onOptionsItemSelected(item)
    }

    override fun onBackPressed() {
        showLoading(false)
        super.onBackPressed()
    }
}