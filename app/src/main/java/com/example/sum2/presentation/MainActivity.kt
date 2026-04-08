package com.example.sum2.presentation

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.sum2.R
import com.example.sum2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var shopListAdapter: ShopListAdapter
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        shopListAdapter = ShopListAdapter()
        viewModel = ViewModelProvider(this)[MainViewModel::class.java]
        setupRecyclerView()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        viewModel.shopList.observe(this) {
            shopListAdapter.submitList(it)
        }
    }

    fun setupRecyclerView() {

        binding.recyclerView.apply {
            adapter = shopListAdapter
            recycledViewPool.setMaxRecycledViews(
                ShopListAdapter.ITEM_SHOP_ENABLED,
                ShopListAdapter.MAX_PULL_SIZE
            )
            recycledViewPool.setMaxRecycledViews(
                ShopListAdapter.ITEM_SHOP_DISABLED,
                ShopListAdapter.MAX_PULL_SIZE
            )
        }

        setupClickHandlers()

    }

    private fun setupClickHandlers() {
        shopListAdapter.setOnClickListener = { shopItem ->
            Log.d("Main", "Clicked: ${shopItem.name}")
        }

        shopListAdapter.setOnLongClickListener = {
            viewModel.changeEnableState(it)
            true
        }
    }
}