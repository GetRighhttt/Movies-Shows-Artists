package com.example.movietvartist.presentation.actor

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.movietvartist.R
import com.example.movietvartist.data.model.actors.Actor
import com.example.movietvartist.databinding.ListItemBinding

class ActorAdapter(
    private val onActorClick: (Actor) -> Unit
) : ListAdapter<Actor, ActorAdapter.ActorViewHolder>(DIFF_CALLBACK) {

    fun setList(actors: List<Actor>) {
        submitList(actors.toList())
    }

    class ActorViewHolder(
        private val binding: ListItemBinding,
        private val onActorClick: (Actor) -> Unit
    ) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(actor: Actor) {
            binding.apply {
                titleTextView.text = actor.name?.takeIf { it.isNotBlank() }
                    ?: root.context.getString(R.string.unknown_artist)
                cardView.contentDescription = root.context.getString(
                    R.string.open_details,
                    titleTextView.text
                )
                cardView.setOnClickListener { onActorClick(actor) }
                descriptionLabel.visibility = View.GONE
                descriptionTextView.visibility = View.GONE
                releaseDateLabel.visibility = View.GONE
                releaseDateTextView.visibility = View.GONE

                val profileUrl = actor.profilePath?.let { IMAGE_BASE_URL + it }
                Glide.with(imageView)
                    .load(profileUrl)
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
                onActorClick: (Actor) -> Unit
            ): ActorViewHolder {
                val binding: ListItemBinding = DataBindingUtil.inflate(
                    LayoutInflater.from(parent.context),
                    R.layout.list_item,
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
        const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"

        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Actor>() {
            override fun areItemsTheSame(oldItem: Actor, newItem: Actor): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Actor, newItem: Actor): Boolean =
                oldItem == newItem
        }
    }
}
