package com.example.movietvartist.presentation.actor

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.movietvartist.R
import com.example.movietvartist.data.model.actors.Actor
import com.example.movietvartist.databinding.ListItemArtistBinding
import com.example.movietvartist.presentation.tmdbImageUrl
import java.util.Locale

class ActorAdapter(
    private val onActorClick: (Actor) -> Unit
) : ListAdapter<Actor, ActorAdapter.ActorViewHolder>(DIFF_CALLBACK) {

    fun setList(actors: List<Actor>) {
        submitList(actors.toList())
    }

    class ActorViewHolder(
        private val binding: ListItemArtistBinding,
        private val onActorClick: (Actor) -> Unit
    ) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(actor: Actor) {
            binding.apply {
                artistName.text = actor.name?.takeIf { it.isNotBlank() }
                    ?: root.context.getString(R.string.unknown_artist)
                cardView.contentDescription = root.context.getString(
                    R.string.open_details,
                    artistName.text
                )
                cardView.setOnClickListener { onActorClick(actor) }
                artistPopularity.text = actor.popularity
                    ?.let { String.format(Locale.US, "%.1f", it) }
                    ?: root.context.getString(R.string.popularity_unknown)

                Glide.with(artistImage)
                    .load(tmdbImageUrl(actor.profilePath))
                    .placeholder(R.drawable.image_placeholder)
                    .error(R.drawable.image_placeholder)
                    .centerCrop()
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .into(artistImage)
            }
        }

        companion object {
            fun inflateFrom(
                parent: ViewGroup,
                onActorClick: (Actor) -> Unit
            ): ActorViewHolder {
                val binding = ListItemArtistBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
                return ActorViewHolder(binding, onActorClick)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ActorViewHolder =
        ActorViewHolder.inflateFrom(parent, onActorClick)

    override fun onBindViewHolder(holder: ActorViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Actor>() {
            override fun areItemsTheSame(oldItem: Actor, newItem: Actor): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Actor, newItem: Actor): Boolean =
                oldItem == newItem
        }
    }
}
