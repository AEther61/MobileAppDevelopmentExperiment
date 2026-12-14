package com.example.experiment1

import android.content.ActivityNotFoundException
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts

/**
 * 实验四 · 实验一：使用系统 Photo Picker 选择并预览图片。
 *
 * 通过 ActivityResultContracts.PickVisualMedia 调起系统图片选择器，
 * 返回的 content:// URI 交给 ImageView 直接显示；再次选择时更新预览。
 */
class PhotoPickerActivity : ComponentActivity() {

    private lateinit var ivPreview: ImageView
    private lateinit var tvPlaceholder: TextView
    private lateinit var btnPick: Button

    private var selectedUri: Uri? = null

    // 属性初始化时注册：Activity 重建后会自动重新绑定，onCreate 里不必重复注册
    private val pickImage =
        registerForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            // 用户取消时 uri == null：保留当前图片和按钮状态不变
            if (uri != null) render(uri)
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_photo_picker)

        ivPreview = findViewById(R.id.ivPreview)
        tvPlaceholder = findViewById(R.id.tvPlaceholder)
        btnPick = findViewById(R.id.btnPick)

        // 旋转屏幕后恢复上次选择的图片；URI 授权失效时 render 会回退到占位状态
        render(savedInstanceState?.getString(KEY_URI)?.let(Uri::parse))

        btnPick.setOnClickListener {
            try {
                pickImage.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                )
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(this, R.string.photo_no_picker, Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        selectedUri?.let { outState.putString(KEY_URI, it.toString()) }
    }

    /** 统一刷新界面：uri 为空或读取失败时回到「暂无图片」状态。 */
    private fun render(uri: Uri?) {
        ivPreview.setImageDrawable(null)

        val loaded = uri != null && runCatching {
            ivPreview.setImageURI(uri)
            ivPreview.drawable != null
        }.getOrDefault(false)

        selectedUri = if (loaded) uri else null
        ivPreview.visibility = if (loaded) View.VISIBLE else View.GONE
        tvPlaceholder.visibility = if (loaded) View.GONE else View.VISIBLE
        btnPick.setText(if (loaded) R.string.photo_repick else R.string.photo_pick)
    }

    private companion object {
        const val KEY_URI = "selected_image_uri"
    }
}
