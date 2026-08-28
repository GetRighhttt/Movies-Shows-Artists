package com.example.movietvartist.presentation

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityOptionsCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.databinding.DataBindingUtil
import com.example.movietvartist.R
import com.example.movietvartist.databinding.ActivityMainBinding
import com.example.movietvartist.presentation.actor.ActorActivity
import com.example.movietvartist.presentation.movie.MovieActivity
import com.example.movietvartist.presentation.tvshow.TvShowActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        splashScreen.setOnExitAnimationListener { provider ->
            provider.view.animate()
                .alpha(0f)
                .setDuration(180L)
                .withEndAction(provider::remove)
                .start()
        }
        configureEdgeToEdge()
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        binding.root.applySystemBarInsets(applyTop = true, applyBottom = true)
        binding.root.requestFocus()

        binding.movieButton.setOnClickListener {
            openCollection(MovieActivity::class.java, R.anim.slide_in_left_animation, R.anim.slide_out_left)
        }
        binding.tvshowButton.setOnClickListener {
            openCollection(TvShowActivity::class.java, R.anim.slide_in_right, R.anim.slide_out_right)
        }
        binding.actorButton.setOnClickListener {
            openCollection(ActorActivity::class.java, R.anim.open_entry, R.anim.close_entry)
        }
    }

    private fun openCollection(
        destination: Class<out AppCompatActivity>,
        enterAnimation: Int,
        exitAnimation: Int
    ) {
        val intent = Intent(this, destination)
        val options = ActivityOptionsCompat.makeCustomAnimation(
            this,
            enterAnimation,
            exitAnimation
        )
        startActivity(intent, options.toBundle())
    }
}
