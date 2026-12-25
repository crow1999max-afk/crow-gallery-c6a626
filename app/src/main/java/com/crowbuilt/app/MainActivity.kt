package com.crowbuilt.app

import android.app.Activity
import android.app.AlertDialog
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.HorizontalScrollView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var content: LinearLayout
    private lateinit var bottomBar: LinearLayout
    private val screens = listOf("الصور", "الألبومات", "المفضلة")
    private val purpose = "أكمل مهمتي السابقة من حيث توقفت دون إعادة من الصفر: بناء تطبيق «Velora Studio»: أكمل مهمتي السابقة من حيث توقفت دون إعادة من الصفر: بناء تطبيق «Velora Studio»: أكمل مهمتي السابقة من حيث توقفت دون إعادة من الصفر: بناء تطبيق «Prism Gallery»: انشئ مستودع جديد بأسم Zacxxxxxxoi  ابني تطبيق فكرته عن تعديل"
    private var screen = 0
    private var category = "الكل"
    private var query = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        CrowDesign.loadArabicFont(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(CrowDesign.bg)
            CrowDesign.rtl(this) }
        val scroll = ScrollView(this)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 40, 36, 36) }
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))
        bottomBar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(20, 14, 20, 22)
            background = CrowDesign.card() }
        root.addView(bottomBar)
        setContentView(root)
        seedIfFirstRun()
        render()
    }

    private fun key() = "items_v2"
    private fun load(): List<String> =
        getSharedPreferences("workspace", MODE_PRIVATE)
            .getString(key(), "")!!.split("\n")
            .filter { it.isNotBlank() }
    private fun save(items: List<String>) =
        getSharedPreferences("workspace", MODE_PRIVATE).edit()
            .putString(key(), items.joinToString("\n")).apply()

    private fun parts(item: String): List<String> {
        val p = item.split("|")
        return listOf(p.getOrElse(0) { item },
            p.getOrElse(1) { "" }, p.getOrElse(2) { "عام" },
            p.getOrElse(3) { "0" }, p.getOrElse(4) { "" })
    }
    private fun isStore() = listOf("متجر", "تسوق", "store",
        "shopping", "منتجات").any { purpose.contains(it, true) }
    private fun isDreams() = listOf("أحلام", "احلام", "حلم",
        "dream").any { purpose.contains(it, true) }
    private fun isMaps() = listOf("خرائط", "خريطة", "maps",
        "map", "كنوز").any { purpose.contains(it, true) }
    private fun favLabel() = when {
        isStore() -> "السلة"
        isMaps() -> "المواقع المحفوظة"
        else -> "المفضلة" }

    private fun seedIfFirstRun() {
        val prefs = getSharedPreferences("workspace", MODE_PRIVATE)
        if (prefs.getBoolean("seeded_v2", false)) return
        prefs.edit().putBoolean("seeded_v2", true).apply()
        if (load().isNotEmpty()) return
        val seeds = when {
            isMaps() -> listOf(
                "خريطة بغداد — موقع الكنز الأول|33.3|خرائط|0|4.9",
                "علامة marker عند ضفة دجلة|12|مواقع|0|4.8",
                "مسار route إلى الباب الذهبي|7|مسارات|0|5.0",
                "موقع location قمر فوق البحر|21|مواقع|0|4.7",
                "خريطة البصرة — علامة الميناء|9|خرائط|0|4.8",
                "مسار الحديقة بعد المطر|4|مسارات|0|4.9")
            isDreams() -> listOf(
                "الطيران فوق مدينة مضيئة||رموز|0|4.9",
                "ماء صافٍ يجري بهدوء||رموز|0|4.8",
                "باب ذهبي يُفتح على نور||رموز|0|5.0",
                "قمر مكتمل فوق البحر||رموز|0|4.7",
                "مفتاح فضي في يدك||رموز|0|4.8",
                "حديقة بعد المطر||رموز|0|4.9")
            isStore() -> listOf(
                "سماعات لاسلكية فاخرة|149|إلكترونيات|0|4.9",
                "ساعة ذكية رياضية|229|إلكترونيات|0|4.8",
                "حقيبة جلدية أنيقة|189|أزياء|0|4.9",
                "عطر شرقي فخم|119|جمال|0|5.0",
                "حذاء رياضي خفيف|139|أزياء|0|4.7",
                "مصباح مكتب ذكي|79|المنزل|0|4.8")
            listOf("مطعم", "طعام", "أكل", "food", "restaurant")
                .any { purpose.contains(it, true) } -> listOf(
                "برغر لحم فاخر|18|رئيسي|0|4.9",
                "بيتزا نابوليتانا|22|رئيسي|0|4.8",
                "سلطة سيزر|12|مقبلات|0|4.7",
                "تشيز كيك التوت|9|حلويات|0|5.0",
                "عصير برتقال طازج|6|مشروبات|0|4.8",
                "باستا ألفريدو|20|رئيسي|0|4.9")
            else -> listOf(
                "البدء بالمهمة الأولى|1|اليوم|0|",
                "مراجعة التقدم الأسبوعي|2|الأسبوع|0|",
                "هدف هذا الشهر|3|أهداف|0|",
                "فكرة تستحق التنفيذ|4|أفكار|0|")
        }
        save(seeds)
    }

    private fun label(t: String, size: Float = 16f,
                      color: Int = CrowDesign.dim,
                      bold: Boolean = false) =
        TextView(this).apply { text = t; textSize = size
            setTextColor(color)
            typeface = if (bold) CrowDesign.arabicFontBold
                else CrowDesign.arabicFont
            setPadding(0, 10, 0, 6) }

    private fun animateIn(view: View, index: Int) {
        view.alpha = 0f; view.translationY = 46f
        view.animate().alpha(1f).translationY(0f)
            .setDuration(420).setStartDelay(index * 55L).start()
    }

    private fun render() {
        content.removeAllViews()
        val items = load()
        val filtered = items.filter { item ->
            val p = parts(item)
            val matchCat = category == "الكل" || p[2] == category
            val matchQuery = query.isBlank() || p[0].contains(query, true)
            val matchScreen = when (screen) {
                2 -> p[3] == "1"
                else -> true
            }
            matchCat && matchQuery && matchScreen
        }

        val titleText = when (screen) {
            0 -> "الصور"
            1 -> "الألبومات"
            else -> favLabel()
        }
        content.addView(label(titleText, 24f, CrowDesign.text, true))
        content.addView(label("إدارة معرض الصور وملفات الوسائط بذكاء", 14f, CrowDesign.dim, false))

        bottomBar.removeAllViews()
        val navs = listOf("الصور", "الألبومات", favLabel())
        navs.forEachIndexed { i, title ->
            val btn = Button(this).apply {
                text = title
                textSize = 13f
                setTextColor(if (screen == i) CrowDesign.accent else CrowDesign.dim)
                setBackgroundColor(Color.TRANSPARENT)
                setOnClickListener { screen = i; render() }
            }
            val params = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            bottomBar.addView(btn, params)
        }
    }
}
