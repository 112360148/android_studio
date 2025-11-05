package com.example.lab3

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val 系統邊界 = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(系統邊界.left, 系統邊界.top, 系統邊界.right, 系統邊界.bottom)
            insets
        }


        val 姓名輸入框: EditText = findViewById(R.id.edName)
        val 提示文字: TextView = findViewById(R.id.tvText)
        val 出拳選項: RadioGroup = findViewById(R.id.radioGroup)
        val 猜拳按鈕: Button = findViewById(R.id.btnMora)
        val 顯示姓名: TextView = findViewById(R.id.tvName)
        val 勝利者文字: TextView = findViewById(R.id.tvWinner)
        val 我方出拳文字: TextView = findViewById(R.id.tvMyMora)
        val 電腦出拳文字: TextView = findViewById(R.id.tvTargetMora)

        // 🎮 點擊事件
        猜拳按鈕.setOnClickListener {
            val 玩家姓名 = 姓名輸入框.text.toString().trim()

            if (玩家姓名.isEmpty()) {
                提示文字.text = "請輸入玩家姓名"
                return@setOnClickListener
            }

            val 我方出拳 = when (出拳選項.checkedRadioButtonId) {
                R.id.btnScissor -> 0 // 剪刀
                R.id.btnStone -> 1   // 石頭
                else -> 2            // 布
            }

            val 電腦出拳 = (0..2).random()

            顯示姓名.text = "名字\n$玩家姓名"
            我方出拳文字.text = "我方出拳\n${出拳名稱(我方出拳)}"
            電腦出拳文字.text = "電腦出拳\n${出拳名稱(電腦出拳)}"

            val 結果文字 = 判定結果(我方出拳, 電腦出拳)
            val 勝利者 = when (結果文字) {
                "平手" -> "平手"
                "你贏了！" -> 玩家姓名
                else -> "電腦"
            }

            勝利者文字.text = "勝利者\n$勝利者"
            提示文字.text = 結果文字
        }
    }


    private fun 出拳名稱(代碼: Int): String = when (代碼) {
        0 -> "剪刀"
        1 -> "石頭"
        else -> "布"
    }


    private fun 判定結果(我方: Int, 電腦: Int): String = when {
        我方 == 電腦 -> "平手"
        (我方 == 0 && 電腦 == 2) ||
                (我方 == 1 && 電腦 == 0) ||
                (我方 == 2 && 電腦 == 1) -> "你贏了！"
        else -> "電腦贏了！"
    }
}
