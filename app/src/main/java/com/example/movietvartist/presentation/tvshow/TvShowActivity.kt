package com.example.movietvartist.presentation.tvshow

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
import com.example.movietvartist.databinding.ActivityTvShowBinding
import com.example.movietvartist.di.core.data.Injector
import com.example.movietvartist.data.model.tvshow.TvShow
import com.example.movietvartist.presentation.applySystemBarInsets
import com.example.movietvartist.presentation.configureEdgeToEdge
import com.example.movietvartist.presentation.details.DetailsActivity
import com.example.movietvartist.presentation.details.toDetailsContent
import javax.inject.Inject

class TvShowActivity : AppCompatActivity() {

    @Inject
    lateinit var factory: TvShowViewModelFactory

    private lateinit var binding: ActivityTvShowBinding
    private lateinit var tvShowViewModel: TvShowViewModel
    private lateinit var adapter: TvShowAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureEdgeToEdge()
        binding = DataBindingUtil.setContentView(this, R.layout.activity_tv_show)

        (application as Injector).createTvShowSubComponent().inject(this)
        tvShowViewModel = ViewModelProvider(this, factory)[TvShowViewModel::class.java]
        setSupportActionBar(binding.tvToolbar)
        binding.tvToolbarContainer.applySystemBarInsets(applyTop = true)
        binding.tvRecyclerView.applySystemBarInsets(applyBottom = true)
        supportActionBar?.title = getString(R.string.shows)

        adapter = TvShowAdapter { show ->
            startActivity(DetailsActivity.createIntent(this, show.toDetailsContent()))
        }
        binding.tvRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.tvRecyclerView.adapter = adapter
        loadShows()
    }

    private fun loadShows() {
        binding.tvProgressBar.visibility = View.VISIBLE
        tvShowViewModel.getTvShows().observe(this) { shows ->
            renderShows(shows)
        }
    }

    private fun renderShows(shows: List<TvShow>) {
        adapter.setList(shows)
        binding.tvProgressBar.visibility = View.GONE
        binding.tvEmptyState.visibility = if (shows.isEmpty()) View.VISIBLE else View.GONE
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.update, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        R.id.action_update -> {
            refreshShows()
            true
        }
        else -> super.onOptionsItemSelected(item)
    }

    private fun refreshShows() {
        binding.tvProgressBar.visibility = View.VISIBLE
        tvShowViewModel.updateTvShows().observe(this) { shows ->
            renderShows(shows)
            if (shows.isEmpty()) {
                Toast.makeText(this, R.string.update_failed, Toast.LENGTH_LONG).show()
            }
        }
    }
}
