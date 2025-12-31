package com.example.petrolcost

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    
    private lateinit var etPrice: TextInputEditText
    private lateinit var etDistance: TextInputEditText
    private lateinit var etConsumption: TextInputEditText
    private lateinit var tvResult: TextView
    private lateinit var btnCalculate: Button
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        // 初始化视图
        etPrice = findViewById(R.id.et_price)
        etDistance = findViewById(R.id.et_distance)
        etConsumption = findViewById(R.id.et_consumption)
        tvResult = findViewById(R.id.tv_result)
        btnCalculate = findViewById(R.id.btn_calculate)
        
        // 设置计算按钮点击事件
        btnCalculate.setOnClickListener {
            calculateCost()
        }
    }
    
    private fun calculateCost() {
        try {
            // 获取输入值
            val priceStr = etPrice.text.toString().trim()
            val distanceStr = etDistance.text.toString().trim()
            val consumptionStr = etConsumption.text.toString().trim()
            
            // 验证输入是否为空
            if (priceStr.isEmpty() || distanceStr.isEmpty() || consumptionStr.isEmpty()) {
                Toast.makeText(this, "请填写所有字段", Toast.LENGTH_SHORT).show()
                return
            }
            
            // 转换为数值
            val price = priceStr.toDouble()
            val distance = distanceStr.toDouble()
            val consumption = consumptionStr.toDouble()
            
            // 验证数值是否有效
            if (price <= 0 || distance <= 0 || consumption <= 0) {
                Toast.makeText(this, "请输入大于0的数值", Toast.LENGTH_SHORT).show()
                return
            }
            
            // 计算油费
            // 公式：油费 = (公里数 / 100) * 百公里油耗 * 油价
            val cost = (distance / 100) * consumption * price
            
            // 显示结果，保留两位小数
            tvResult.text = String.format("油费：%.2f 元", cost)
            
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "请输入有效的数字", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Toast.makeText(this, "计算错误：${e.message}", Toast.LENGTH_SHORT).show()
        }
    }
}

