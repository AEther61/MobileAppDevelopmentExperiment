package com.example.experiment1

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity

/**
 * 实验四 · 实验二：用隐式 Intent 调用系统应用（Intent 工具箱）。
 *
 * 所有按钮共用 bind()：点击时构造并启动隐式 Intent；
 * 若设备上没有匹配的 Activity，捕获 ActivityNotFoundException 并弹 Toast。
 */
class IntentToolboxActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_intent_toolbox)

        // 打开网页：ACTION_VIEW + http(s) 数据
        bind(R.id.btnWeb, R.string.exp4_btn_web) {
            Intent(Intent.ACTION_VIEW, Uri.parse(getString(R.string.exp4_web_url)))
        }

        // 打开拨号界面：ACTION_DIAL 只填入号码，不会直接拨打（无需 CALL_PHONE 权限）
        bind(R.id.btnDial, R.string.exp4_btn_dial) {
            Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:${getString(R.string.exp4_phone_number)}"),
            )
        }

        // 编辑短信：ACTION_SENDTO + smsto:，预填收件人和内容，不会发送（无需 SEND_SMS 权限）
        // 正文同时放在 URI 的 body 参数和 sms_body extra 里：
        // Google Messages 认 body 参数，AOSP 等其他短信应用认 sms_body。
        bind(R.id.btnSms, R.string.exp4_btn_sms) {
            val body = Uri.encode(getString(R.string.exp4_sms_body))
            Intent(
                Intent.ACTION_SENDTO,
                Uri.parse("smsto:${getString(R.string.exp4_phone_number)}?body=$body"),
            ).putExtra("sms_body", getString(R.string.exp4_sms_body))
        }

        // 打开地图：geo:0,0?q=地址，按地址搜索位置
        bind(R.id.btnMap, R.string.exp4_btn_map) {
            val query = Uri.encode(getString(R.string.exp4_map_address))
            Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=$query"))
        }

        // 编辑邮件：ACTION_SENDTO + mailto:，预填收件人、主题和正文
        bind(R.id.btnMail, R.string.exp4_btn_mail) {
            val to = Uri.encode(getString(R.string.exp4_mail_to))
            Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$to")).apply {
                putExtra(Intent.EXTRA_SUBJECT, getString(R.string.exp4_mail_subject))
                putExtra(Intent.EXTRA_TEXT, getString(R.string.exp4_mail_body))
            }
        }

        // 分享文本：ACTION_SEND + text/plain，外面再包一层系统分享选择器
        bind(R.id.btnShare, R.string.exp4_btn_share) {
            val send = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, getString(R.string.exp4_share_text))
            }
            Intent.createChooser(send, getString(R.string.exp4_share_chooser))
        }

        // 打开系统设置
        bind(R.id.btnSettings, R.string.exp4_btn_settings) {
            Intent(Settings.ACTION_SETTINGS)
        }
    }

    /** 绑定按钮：点击时启动隐式 Intent，目标应用不存在时用 Toast 提示。 */
    private fun bind(buttonId: Int, labelRes: Int, build: () -> Intent) {
        findViewById<Button>(buttonId).setOnClickListener {
            try {
                startActivity(build())
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(
                    this,
                    getString(R.string.exp4_no_target, getString(labelRes)),
                    Toast.LENGTH_SHORT,
                ).show()
            }
        }
    }
}
