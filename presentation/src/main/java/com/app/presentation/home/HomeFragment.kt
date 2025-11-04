package com.app.presentation.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.presentation.R
import com.app.presentation.common.AppItemUi
import com.app.presentation.common.AppsAdapter
import com.app.presentation.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class HomeFragment : Fragment() {

    private var _viewBinding: FragmentHomeBinding? = null
    private val viewBinding: FragmentHomeBinding
        get() = requireNotNull(_viewBinding)

    private val viewModel by viewModel<HomeViewModel>()

    private val freeAppsAdapter = AppsAdapter(
        layoutResId = R.layout.item_app_free,
        onFavoriteClicked = { appItemUi -> onFavoriteIconClicked(appItemUi) }
    )

    private val paidAppsAdapter = AppsAdapter(
        layoutResId = R.layout.item_app_paid,
        onFavoriteClicked = { appItemUi -> onFavoriteIconClicked(appItemUi) }
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? = inflater.inflate(
        R.layout.fragment_home,
        container,
        false
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _viewBinding = FragmentHomeBinding.bind(view)

        setupFreeAppsRecyclerView()
        setupPaidAppsRecyclerView()
        observeViewModel()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _viewBinding = null
    }

    private fun setupFreeAppsRecyclerView() {
        viewBinding.recyclerFree.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = freeAppsAdapter
        }
    }

    private fun setupPaidAppsRecyclerView() {
        viewBinding.recyclerPaid.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = paidAppsAdapter
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                freeAppsAdapter.submitList(state.freeApps)
                paidAppsAdapter.submitList(state.paidApps)
            }
        }
    }

    private fun onFavoriteIconClicked(appItemUi: AppItemUi) {
        viewModel.onFavoriteClicked(appItemUi)
    }
}