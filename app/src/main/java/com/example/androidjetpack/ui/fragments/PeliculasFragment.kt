package com.example.androidjetpack.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.example.androidjetpack.R
import com.example.androidjetpack.data.datasource.local.JetpackDatabaseManager
import com.example.androidjetpack.domain.model.Pelicula
import com.example.androidjetpack.data.repository.PeliculasRepositoryImpl
import com.example.androidjetpack.ui.adapters.PeliculasPagingAdapter
import com.example.androidjetpack.ui.adapters.helpers.GridItemDecoration
import com.example.androidjetpack.viewmodels.PeliculasViewModel
import com.example.androidjetpack.viewmodels.factories.PeliculasViewModelFactory
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class PeliculasFragment : BaseFragment() {

    private val peliculasPagingAdapter = PeliculasPagingAdapter(this::onPeliculaClicked)
    private lateinit var rvPeliculas: RecyclerView
    private lateinit var fabAgregar: FloatingActionButton
    private val peliculasViewModel: PeliculasViewModel by viewModels {
        PeliculasViewModelFactory(
            PeliculasRepositoryImpl(
                JetpackDatabaseManager.getInstance(requireContext()).peliculasDao()
            )
        )
    }

    companion object {
        fun newInstance(): PeliculasFragment = PeliculasFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_peliculas, container, false)
        configurarUI(view)
        actualizarTituloToolbar(getString(R.string.peliculas))

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupAdapter()
    }

    override fun onResume() {
        super.onResume()
        suscribirseALosDatos()
    }

    private fun suscribirseALosDatos() {
        lifecycleScope.launch {
            peliculasViewModel.peliculasFlow.collectLatest {
                peliculasPagingAdapter.submitData(it)
            }
        }
        peliculasViewModel.showLoading.observe(viewLifecycleOwner, ::showLoading)
        peliculasViewModel.mensaje.observe(viewLifecycleOwner, { mensaje ->
            Toast.makeText(this@PeliculasFragment.context, mensaje, Toast.LENGTH_SHORT).show()
        })
    }

    private fun configurarUI(view: View) {
        rvPeliculas = view.findViewById(R.id.recyclerViewPeliculas)
        rvPeliculas.addItemDecoration(GridItemDecoration(10, 3))

        fabAgregar = view.findViewById(R.id.floatingActionButtonAgregar)
        fabAgregar.setOnClickListener { navigation?.navigateToCrearPelicula() }
    }

    private fun setupAdapter() {
        rvPeliculas.adapter = peliculasPagingAdapter
    }


    private fun onPeliculaClicked(pelicula: Pelicula) {
        navigation?.navigateToDetallesPelicula(pelicula)
    }
}