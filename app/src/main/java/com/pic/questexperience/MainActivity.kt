package com.pic.questexperience

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val bg = Color.rgb(12, 15, 24)
    private val panel = Color.rgb(27, 33, 48)
    private val accent = Color.rgb(112, 126, 255)
    private val muted = Color.rgb(177, 186, 207)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        @Suppress("DEPRECATION")
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or
            View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        )
        showHome()
    }

    private fun showHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(34, 24, 34, 24)
            setBackgroundColor(bg)
        }

        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        top.addView(label("PICO QUEST EXPERIENCE", 23f, Color.WHITE, true),
            LinearLayout.LayoutParams(0, -2, 1f))
        top.addView(label("PICO 4  •  PREVIEW", 13f, muted, false))
        root.addView(top)

        root.addView(label("가상 현실을 위한 나만의 공간", 29f, Color.WHITE, true).apply {
            setPadding(0, 30, 0, 6)
        })
        root.addView(label("Quest 스타일 인터페이스 컨셉 · 독립 실행 앱", 15f, muted, false))

        val scroll = ScrollView(this)
        val grid = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, 24, 0, 0)
        }
        grid.addView(card("앱 라이브러리", "PICO에 설치된 앱을 확인하는 공간", "앱 목록"))
        grid.addView(card("빠른 메뉴", "밝기, 볼륨, 연결 상태를 확인하는 메뉴 컨셉", "메뉴 보기"))
        grid.addView(card("가상 공간", "나중에 3D 홈 공간으로 확장할 시작 화면", "공간 미리보기"))
        grid.addView(card("Quest 호환성 안내", "Quest 전용 앱은 별도 호환 여부 확인이 필요해요", "안내 보기"))
        scroll.addView(grid)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        root.addView(label("이 앱은 PICO 시스템 홈을 교체하지 않으며, Horizon OS를 설치하지 않습니다.",
            12f, muted, false).apply { setPadding(0, 14, 0, 0) })
        setContentView(root)
    }

    private fun card(title: String, description: String, action: String): View {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 18, 22, 18)
            setBackgroundColor(panel)
        }
        box.addView(label(title, 21f, Color.WHITE, true))
        box.addView(label(description, 14f, muted, false).apply {
            setPadding(0, 8, 0, 12)
        })
        val button = Button(this).apply {
            text = action
            isAllCaps = false
            setTextColor(Color.WHITE)
            setBackgroundColor(accent)
            setOnClickListener {
                showMessage("$title\n\n첫 번째 버전의 미리보기입니다. 다음 업데이트에서 기능을 연결할 예정입니다.")
            }
        }
        box.addView(button, LinearLayout.LayoutParams(-1, -2))
        val params = LinearLayout.LayoutParams(-1, -2)
        params.bottomMargin = 14
        return box.also { it.layoutParams = params }
    }

    private fun label(text: String, size: Float, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
        }

    private fun showMessage(message: String) {
        val dialog = android.app.AlertDialog.Builder(this)
            .setMessage(message)
            .setPositiveButton("확인", null)
            .create()
        dialog.show()
    }
}
