package com.example.movietvartist.presentation.tvshow

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.movietvartist.R
import com.example.movietvartist.data.model.tvshow.TvShow
import com.example.movietvartist.databinding.ListItemBinding

class TvShowAdapter(
    private val onTvShowClick: (TvShow) -> Unit
) : ListAdapter<TvShow, TvShowAdapter.TvShowViewHolder>(DIFF_CALLBACK) {

    fun setList(tvShows: List<TvShow>) {
        submitList(tvShows.toList())
    }

    class TvShowViewHolder(
        private val binding: ListItemBinding,
        private val onTvShowClick: (TvShow) -> Unit
    ) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(tvShow: TvShow) {
            binding.apply {
                titleTextView.text = tvShow.name?.takeIf { it.isNotBlank() }
                    ?: root.context.getString(R.string.untitled_show)
                cardView.contentDescription = root.context.getString(
                    R.string.open_details,
                    titleTextView.text
                )
                cardView.setOnClickListener { onTvShowClick(tvShow) }
                descriptionTextView.text = tvShow.overview?.takeIf { it.isNotBlank() }
                    ?: root.context.getString(R.string.no_description)
                releaseDateTextView.text = tvShow.firstAirDate?.takeIf { it.isNotBlank() }
                    ?: root.context.getString(R.string.release_date_unknown)

                val posterUrl = tvShow.posterPath?.let { IMAGE_BASE_URL + it }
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
                onTvShowClick: (TvShow) -> Unit
            ): TvShowViewHolder {
                val binding: ListItemBinding = DataBindingUtil.inflate(
                    LayoutInflater.from(parent.context),
                    R.layout.list_item,
                    parent,
                    false
                )
                return TvShowViewHolder(binding, onTvShowClick)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TvShowViewHolder =
        TvShowViewHolder.inflateFrom(parent, onTvShowClick)

    override fun onBindViewHolder(holder: TvShowViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private companion object {
        const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"

        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<TvShow>() {
            override fun areItemsTheSame(oldItem: TvShow, newItem: TvShow): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: TvShow, newItem: TvShow): Boolean =
                oldItem == newItem
        }
    }
}
