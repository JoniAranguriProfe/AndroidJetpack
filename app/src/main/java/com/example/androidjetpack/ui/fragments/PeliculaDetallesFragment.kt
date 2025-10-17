package com.example.androidjetpack.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.viewModels
import com.example.androidjetpack.R
import com.example.androidjetpack.data.datasource.local.JetpackDatabaseManager
import com.example.androidjetpack.data.repository.PeliculasRepositoryImpl
import com.example.androidjetpack.databinding.FragmentPeliculaDetallesBinding
import com.example.androidjetpack.domain.model.Pelicula
import com.example.androidjetpack.helpers.ImageManager
import com.example.androidjetpack.viewmodels.PeliculasViewModel
import com.example.androidjetpack.viewmodels.factories.PeliculasViewModelFactory

class PeliculaDetallesFragment : BaseFragment() {
    private var pelicula: Pelicula? = null
    private var binding: FragmentPeliculaDetallesBinding? = null
    private val peliculasViewModel: PeliculasViewModel by viewModels {
        PeliculasViewModelFactory(
            PeliculasRepositoryImpl(
                JetpackDatabaseManager.getInstance(requireContext()).peliculasDao()
            )
        )
    }

    companion object {
        private const val PELICULA = "Pelicula"

        fun newInstance(pelicula: Pelicula): PeliculaDetallesFragment {
            return PeliculaDetallesFragment().apply {
                arguments = Bundle().apply {
                    putParcelable(PELICULA, pelicula)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        pelicula = arguments?.getParcelable(PELICULA)
        shouldShowBackIcon = true
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentPeliculaDetallesBinding.inflate(inflater, container, false)
        actualizarUI()
        setHasOptionsMenu(true)

        return view
    }

    private fun actualizarUI() {
        binding ?: return
        pelicula?.let {
            cargarThumbnail(it.imagen)
            with(binding!!) {
                textViewTitulo.text = it.nombre
                textViewEstrellas.text = it.getCalificacionFormateada()
                textViewGenero.text = it.genero
                textViewFechaLanzamiento.text = it.anio.toString()
                textViewLenguaje.text = it.idioma
                textViewDescripcion.text = it.descripcion
            }
        }
    }

    private fun cargarThumbnail(thumbnailUrl: String) {
        binding?.imageViewThumbnail?.let { ImageManager.loadImage(thumbnailUrl, it) }
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.menu_pelicula_detalle, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.itemEliminar) {
            mostrarConfirmacionEliminarPeliculaDialog()
        }

        return super.onOptionsItemSelected(item)
    }

    private fun mostrarConfirmacionEliminarPeliculaDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle(R.string.eliminar_pelicula)
            .setPositiveButton(R.string.eliminar) { _, _ ->
                pelicula?.let {
                    peliculasViewModel.borrarPelicula(it)
                }
                volver()    // Volver cuando la película se haya eliminado
            }
            .show()
    }

    private fun volver() {
        requireActivity().supportFragmentManager.popBackStack()
    }

    override fun onDestroy() {
        super.onDestroy()
        binding = null
    }
}