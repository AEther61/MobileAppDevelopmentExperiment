package com.example.experiment1

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity

/**
 * 实验三 · 2. 自定义布局的 AlertDialog
 *
 * 布局 dialog_sign_in.xml 通过 AlertDialog.Builder.setView() 塞进对话框，
 * 而不是用对话框自带的标题/按钮区域。
 */
class CustomDialogActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_custom_dialog)

        findViewById<Button>(R.id.btnShowDialog).setOnClickListener { showDialog() }
        showDialog()
    }

    private fun showDialog() {
        val content = layoutInflater.inflate(R.layout.dialog_sign_in, null)
        val dialog = AlertDialog.Builder(this)
            .setView(content)
            .create()

        content.findViewById<View>(R.id.btnCancel).setOnClickListener { dialog.dismiss() }
        content.findViewById<View>(R.id.btnSignIn).setOnClickListener {
            Toast.makeText(this, getString(R.string.dialog_sign_in), Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }
}
