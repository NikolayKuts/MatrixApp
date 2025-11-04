package com.app.presentation.favorites

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.app.presentation.R
import com.app.presentation.common.AppsAdapter
import com.app.presentation.databinding.FragmentFavoritesBinding
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class FavoritesFragment : Fragment() {

    private var _viewBinding: FragmentFavoritesBinding? = null
    private val viewBinding: FragmentFavoritesBinding
        get() = requireNotNull(_viewBinding)

    private val viewModel by viewModel<FavoritesViewModel>()

    private val favoritesAdapter = AppsAdapter(
        layoutResId = R.layout.item_favorite_app,
        onFavoriteClicked = { appItemUi -> viewModel.onFavoriteClicked(appItemUi) }
    )


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? = FragmentFavoritesBinding.inflate(
        inflater,
        container,
        false
    ).also { _viewBinding = it }.root

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecycler()
        observeViewModel()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _viewBinding = null
    }

    private fun setupRecycler() {
        viewBinding.recyclerFavorites.apply {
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