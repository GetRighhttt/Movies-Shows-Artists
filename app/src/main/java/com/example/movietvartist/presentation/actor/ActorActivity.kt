package com.example.movietvartist.presentation.actor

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
import com.example.movietvartist.data.model.actors.Actor
import com.example.movietvartist.databinding.ActivityActorBinding
import com.example.movietvartist.di.core.data.Injector
import com.example.movietvartist.presentation.applySystemBarInsets
import com.example.movietvartist.presentation.configureEdgeToEdge
import com.example.movietvartist.presentation.details.DetailsActivity
import com.example.movietvartist.presentation.details.toDetailsContent
import javax.inject.Inject

class ActorActivity : AppCompatActivity() {

    @Inject
    lateinit var factory: ActorViewModelFactory

    private lateinit var binding: ActivityActorBinding
    private lateinit var actorViewModel: ActorViewModel
    private lateinit var adapter: ActorAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureEdgeToEdge()
        binding = DataBindingUtil.setContentView(this, R.layout.activity_actor)

        (application as Injector).createActorSubComponent().inject(this)
        actorViewModel = ViewModelProvider(this, factory)[ActorViewModel::class.java]
        setSupportActionBar(binding.actorToolbar)
        binding.actorToolbarContainer.applySystemBarInsets(applyTop = true)
        binding.actorRecyclerView.applySystemBarInsets(applyBottom = true)
        supportActionBar?.title = getString(R.string.actors)

        adapter = ActorAdapter { artist ->
            startActivity(DetailsActivity.createIntent(this, artist.toDetailsContent()))
        }
        binding.actorRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.actorRecyclerView.adapter = adapter
        loadArtists()
    }

    private fun loadArtists() {
        binding.actorProgressBar.visibility = View.VISIBLE
        actorViewModel.getActors().observe(this) { artists ->
            renderArtists(artists)
        }
    }

    private fun renderArtists(artists: List<Actor>) {
        adapter.setList(artists)
        binding.actorProgressBar.visibility = View.GONE
        binding.actorEmptyState.visibility = if (artists.isEmpty()) View.VISIBLE else View.GONE
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.update, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        R.id.action_update -> {
            refreshArtists()
            true
        }
        else -> super.onOptionsItemSelected(item)
    }

    private fun refreshArtists() {
        binding.actorProgressBar.visibility = View.VISIBLE
        actorViewModel.updateActors().observe(this) { artists ->
            renderArtists(artists)
            if (artists.isEmpty()) {
                Toast.makeText(this, R.string.update_failed, Toast.LENGTH_LONG).show()
            }
        }
    }
}
