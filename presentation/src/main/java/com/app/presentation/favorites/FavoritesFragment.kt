package com.app.presentation.favorites

import android.os.Bundle
import android.view.View
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.app.presentation.R
import com.app.presentation.common.AppsAdapter
import com.app.presentation.common.BaseFragment
import com.app.presentation.databinding.FragmentFavoritesBinding
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class FavoritesFragment : BaseFragment<FragmentFavoritesBinding>(
    bindingInflater = FragmentFavoritesBinding::inflate
) {

    private val viewModel by viewModel<FavoritesViewModel>()

    private val favoritesAdapter = AppsAdapter(
        layoutResId = R.layout.item_favorite_app,
        onFavoriteClicked = { appItemUi -> viewModel.onFavoriteClicked(appItemUi) }
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler()
        observeViewModel()
    }

    private fun setupRecycler() {
        binding.recyclerFavorites.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = favoritesAdapter
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                favoritesAdapter.submitList(state.apps)
            }
        }
    }
}