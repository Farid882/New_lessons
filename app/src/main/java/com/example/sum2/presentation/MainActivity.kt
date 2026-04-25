package com.example.sum2.presentation

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.DefaultItemAnimator
import com.example.sum2.R
import com.example.sum2.databinding.ActivityMainBinding
import com.example.sum2.presentation.ShopItemActivity.Companion.newIntentAddItem
import com.example.sum2.presentation.ShopItemActivity.Companion.newIntentEditItem

class MainActivity : AppCompatActivity() {

    private val shopListAdapter by lazy { ShopListAdapter() }
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupRecyclerView()
        observeViewModel()
        setupWindowInsets()
        setupClickListener()
        buttonAdd()
    }


    private fun setupWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun buttonAdd() {
        binding.addShopItem.setOnClickListener {
            val intent = newIntentAddItem(this)
            startActivity(intent)
        }
    }

    fun setupRecyclerView() {

        binding.recyclerView.apply {
            adapter = shopListAdapter
            itemAnimator = DefaultItemAnimator()
            recycledViewPool.apply {

                setMaxRecycledViews(
                    ShopListAdapter.ITEM_SHOP_ENABLED,
                    ShopListAdapter.MAX_PULL_SIZE
                )

                setMaxRecycledViews(
                    ShopListAdapter.ITEM_SHOP_DISABLED,
                    ShopListAdapter.MAX_PULL_SIZE
                )
            }
        }

    }

    private fun setupClickListener() {
        shopListAdapter.setOnClickListener = {
            Log.d("Main", it.toString())
            val intent = newIntentEditItem(this,it.id)
            startActivity(intent)

        }

        shopListAdapter.setOnLongClickListener = {
            viewModel.changeEnableState(it)
            true
        }
    }

    private fun observeViewModel() {
        viewModel.shopList.observe(this) { items ->
            shopListAdapter.submitList(items)
        }
    }
}