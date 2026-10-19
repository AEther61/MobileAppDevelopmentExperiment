package com.example.experiment1

import android.graphics.Color
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity

/**
 * 实验三 · 3. 使用 XML 定义菜单
 *
 * 菜单定义在 res/menu/menu_test.xml：
 * 字体大小（小/中/大 → 10/16/20sp）、普通菜单项（Toast）、字体颜色（红/黑）。
 */
class MenuActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_test, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // 注意：子菜单的点击同样会回调到这里
        val testText = findViewById<EditText>(R.id.tvTest)
        return when (item.itemId) {
            R.id.menu_font_small -> {
                testText.textSize = 10f
                true
            }

            R.id.menu_font_medium -> {
                testText.textSize = 16f
                true
            }

            R.id.menu_font_large -> {
                testText.textSize = 20f
                true
            }

            R.id.menu_color_red -> {
                testText.setTextColor(Color.RED)
                true
            }

            R.id.menu_color_black -> {
                testText.setTextColor(Color.BLACK)
                true
            }

            R.id.menu_normal -> {
                Toast.makeText(this, R.string.menu_normal_toast, Toast.LENGTH_SHORT).show()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}
