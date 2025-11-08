package com.tuusuario.pokedexretrofit

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.tuusuario.pokedexretrofit.databinding.ActivityMainBinding
import com.tuusuario.pokedexretrofit.ui.DetailUiState
import com.tuusuario.pokedexretrofit.ui.MainViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private var currentId: Int = 25

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.state.observe(this) { state ->
            when (state) {
                is DetailUiState.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                }
                is DetailUiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    val data = state.data
                    binding.tvName.text = data.name.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
                    binding.tvId.text = "#${data.id}"
                    binding.tvHeight.text = "Altura: ${data.height}"
                    binding.ivSprite.load(data.sprites.front_default)
                }
                is DetailUiState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.tvName.text = "Error"
                    binding.tvId.text = ""
                    binding.tvHeight.text = state.message
                    binding.ivSprite.setImageDrawable(null)
                }
                else -> {}
            }
        }

        binding.btnPrev.setOnClickListener {
            if (currentId > 1) {
                currentId -= 1
                viewModel.loadPokemon(currentId)
            }
        }
        binding.btnNext.setOnClickListener {
            if (currentId < 1010) {
                currentId += 1
                viewModel.loadPokemon(currentId)
            }
        }

        viewModel.loadPokemon(currentId)
    }
}
