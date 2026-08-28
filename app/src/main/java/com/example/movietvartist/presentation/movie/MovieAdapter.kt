package com.example.movietvartist.presentation.movie

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.movietvartist.R
import com.example.movietvartist.data.model.movie.Movie
import com.example.movietvartist.databinding.ListItemBinding

class MovieAdapter(
    private val onMovieClick: (Movie) -> Unit
) : ListAdapter<Movie, MovieAdapter.MovieViewHolder>(DIFF_CALLBACK) {

    fun setList(movies: List<Movie>) {
        submitList(movies.toList())
    }

    class MovieViewHolder(
        private val binding: ListItemBinding,
        private val onMovieClick: (Movie) -> Unit
    ) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(movie: Movie) {
            binding.apply {
                titleTextView.text = movie.title?.takeIf { it.isNotBlank() }
                    ?: root.context.getString(R.string.untitled_movie)
                cardView.contentDescription = root.context.getString(
                    R.string.open_details,
                    titleTextView.text
                )
                cardView.setOnClickListener { onMovieClick(movie) }
                descriptionTextView.text = movie.overview?.takeIf { it.isNotBlank() }
                    ?: root.context.getString(R.string.no_description)
                releaseDateTextView.text = movie.releaseDate?.takeIf { it.isNotBlank() }
                    ?: root.context.getString(R.string.release_date_unknown)

                val posterUrl = movie.posterPath?.let { IMAGE_BASE_URL + it }
                Glide.with(imageView)
                    .load(posterUrl)
                    .placeholder(R.drawable.movie)
                    .error(R.drawable.movie)
                    .centerCrop()
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .into(imageView)
            }
        }

        companion object {
            fun inflateFrom(
                parent: ViewGroup,
                onMovieClick: (Movie) -> Unit
            ): MovieViewHolder {
                val binding: ListItemBinding = DataBindingUtil.inflate(
                    LayoutInflater.from(parent.context),
                    R.layout.list_item,
                    parent,
                    false
                )
                return MovieViewHolder(binding, onMovieClick)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder =
        MovieViewHolder.inflateFrom(parent, onMovieClick)

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private companion object {
        const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"

        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Movie>() {
            override fun areItemsTheSame(oldItem: Movie, newItem: Movie): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Movie, newItem: Movie): Boolean =
                oldItem == newItem
        }
    }
}
