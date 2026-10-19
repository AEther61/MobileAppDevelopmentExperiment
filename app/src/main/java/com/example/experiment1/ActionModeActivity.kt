package com.example.experiment1

import android.os.Bundle
import android.view.ActionMode
import android.view.Menu
import android.view.MenuItem
import android.widget.AbsListView
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.activity.ComponentActivity

/**
 * 实验三 · 4. 创建上下文操作模式（ActionMode）的上下文菜单
 *
 * ListView 设置 setMultiChoiceModeListener 后会自动进入
 * CHOICE_MODE_MULTIPLE_MODAL：长按某一项，顶部 ActionBar 变成上下文操作栏，
 * 显示「N selected」和一个删除按钮。
 */
class ActionModeActivity : ComponentActivity() {

    private val items = mutableListOf("One", "Two", "Three", "Four", "Five")
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_action_mode)

        val listView = findViewById<ListView>(R.id.listView)
        adapter = ArrayAdapter(this, R.layout.item_action_mode, R.id.tvName, items)
        listView.adapter = adapter

        // setMultiChoiceModeListener 只负责注册回调，必须显式切到多选模态，
        // 否则长按不会进入 ActionMode。
        listView.choiceMode = ListView.CHOICE_MODE_MULTIPLE_MODAL

        listView.setMultiChoiceModeListener(object : AbsListView.MultiChoiceModeListener {

            override fun onCreateActionMode(mode: ActionMode, menu: Menu): Boolean {
                mode.menuInflater.inflate(R.menu.action_mode, menu)
                return true
            }

            override fun onPrepareActionMode(mode: ActionMode, menu: Menu): Boolean = false

            override fun onActionItemClicked(mode: ActionMode, item: MenuItem): Boolean {
                if (item.itemId != R.id.action_delete) return false

                // 从后往前删，避免下标错位
                for (index in adapter.count - 1 downTo 0) {
                    if (listView.isItemChecked(index)) items.removeAt(index)
                }
                adapter.notifyDataSetChanged()
                mode.finish()
                return true
            }

            override fun onItemCheckedStateChanged(
                mode: ActionMode,
                position: Int,
                id: Long,
                checked: Boolean,
            ) {
                mode.title = getString(R.string.action_mode_selected, listView.checkedItemCount)
            }

            override fun onDestroyActionMode(mode: ActionMode) = Unit
        })
    }
}
