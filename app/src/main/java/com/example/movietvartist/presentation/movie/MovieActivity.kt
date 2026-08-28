package com.example.movietvartist.presentation.movie

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movietvartist.R
import com.example.movietvartist.databinding.ActivityMovieBinding
import com.example.movietvartist.di.core.data.Injector
import com.example.movietvartist.presentation.applySystemBarInsets
import com.example.movietvartist.presentation.configureEdgeToEdge
import com.example.movietvartist.presentation.details.DetailsActivity
import com.example.movietvartist.presentation.details.toDetailsContent
import javax.inject.Inject

class MovieActivity : AppCompatActivity() {

    @Inject
    lateinit var factory: MovieViewModelFactory

    private lateinit var binding: ActivityMovieBinding
    private lateinit var movieViewModel: MovieViewModel
    private lateinit var adapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureEdgeToEdge()
        binding = DataBindingUtil.setContentView(this, R.layout.activity_movie)

        (application as Injector).createMovieSubComponent().inject(this)
        movieViewModel = ViewModelProvider(this, factory)[MovieViewModel::class.java]
        setSupportActionBar(binding.movieToolbar)
        binding.movieToolbarContainer.applySystemBarInsets(applyTop = true)
        binding.movieRecyclerView.applySystemBarInsets(applyBottom = true)
        supportActionBar?.title = getString(R.string.movies)

        adapter = MovieAdapter { movie ->
            startActivity(DetailsActivity.createIntent(this, movie.toDetailsContent()))
        }
        binding.movieRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.movieRecyclerView.adapter = adapter
        loadMovies()
    }

    private fun loadMovies() {
        binding.movieProgressBar.visibility = View.VISIBLE
        movieViewModel.getMovies().observe(this) { movies ->
            renderMovies(movies)
        }
    }

    private fun renderMovies(movies: List<com.example.movietvartist.data.model.movie.Movie>) {
        adapter.setList(movies)
        binding.movieProgressBar.visibility = View.GONE
        binding.movieEmptyState.visibility = if (movies.isEmpty()) View.VISIBLE else View.GONE
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.update, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        R.id.action_update -> {
            refreshMovies()
            true
        }
        else -> super.onOptionsItemSelected(item)
    }

    private fun refreshMovies() {
        binding.movieProgressBar.visibility = View.VISIBLE
        movieViewModel.updateMovies().observe(this) { movies ->
            renderMovies(movies)
            if (movies.isEmpty()) {
                Toast.makeText(this, R.string.update_failed, Toast.LENGTH_LONG).show()
            }
        }
    }
}
