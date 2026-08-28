package com.example.movietvartist.presentation.details

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.databinding.DataBindingUtil
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.movietvartist.R
import com.example.movietvartist.databinding.ActivityDetailsBinding
import com.example.movietvartist.presentation.applySystemBarInsets
import com.example.movietvartist.presentation.configureEdgeToEdge

class DetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureEdgeToEdge()
        binding = DataBindingUtil.setContentView(this, R.layout.activity_details)

        setSupportActionBar(binding.detailsToolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.detailsToolbarContainer.applySystemBarInsets(applyTop = true)
        binding.detailsScrollView.applySystemBarInsets(applyBottom = true)

        val content = intent.readDetailsContent() ?: run {
            finish()
            return
        }
        render(content)
    }

    private fun render(content: DetailsContent) {
        val type = content.type
        val title = content.title.takeIf(String::isNotBlank)
            ?: getString(type.titleFallbackRes)
        val accentColor = ContextCompat.getColor(this, type.accentColorRes)

        supportActionBar?.title = getString(type.toolbarTitleRes)
        binding.detailsEyebrow.setText(type.eyebrowRes)
        binding.detailsEyebrow.setTextColor(accentColor)
        binding.detailsTitle.text = title
        binding.detailsMetadataLabel.setText(type.metadataLabelRes)
        binding.detailsMetadataValue.text = content.metadataValue
            ?.takeIf(String::isNotBlank)
            ?: getString(type.metadataFallbackRes)
        binding.detailsImageCard.strokeColor = accentColor
        binding.detailsMetadataCard.strokeColor = accentColor

        binding.detailsOverviewCard.isVisible = type.showsOverview
        if (type.showsOverview) {
            binding.detailsOverviewText.text = content.overview
                ?.takeIf(String::isNotBlank)
                ?: getString(R.string.no_description)
        }

        binding.detailsImage.contentDescription = getString(
            R.string.details_image_description,
            title
        )
        val imageUrl = content.imagePath?.let { IMAGE_BASE_URL + it }
        Glide.with(binding.detailsImage)
            .load(imageUrl)
            .placeholder(R.drawable.image_placeholder)
            .error(R.drawable.image_placeholder)
            .centerCrop()
            .transition(DrawableTransitionOptions.withCrossFade())
            .into(binding.detailsImage)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    companion object {
        private const val EXTRA_TYPE = "details_type"
        private const val EXTRA_TITLE = "details_title"
        private const val EXTRA_IMAGE_PATH = "details_image_path"
        private const val EXTRA_OVERVIEW = "details_overview"
        private const val EXTRA_METADATA_VALUE = "details_metadata_value"
        private const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w780"

        fun createIntent(context: Context, content: DetailsContent) =
            Intent(context, DetailsActivity::class.java).apply {
                putExtra(EXTRA_TYPE, content.type.name)
                putExtra(EXTRA_TITLE, content.title)
                putExtra(EXTRA_IMAGE_PATH, content.imagePath)
                putExtra(EXTRA_OVERVIEW, content.overview)
                putExtra(EXTRA_METADATA_VALUE, content.metadataValue)
            }

        private fun Intent.readDetailsContent(): DetailsContent? {
            val typeName = getStringExtra(EXTRA_TYPE) ?: return null
            val type = DetailsType.entries.firstOrNull { it.name == typeName } ?: return null
            return DetailsContent(
                type = type,
                title = getStringExtra(EXTRA_TITLE).orEmpty(),
                imagePath = getStringExtra(EXTRA_IMAGE_PATH),
                overview = getStringExtra(EXTRA_OVERVIEW),
                metadataValue = getStringExtra(EXTRA_METADATA_VALUE)
            )
        }
    }
}
