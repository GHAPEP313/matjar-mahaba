package com.banna.matjarmahaba

data class Item(val title: String, val subtitle: String, val tag: String, val category: String)
data class Cat(val name: String)

object D {
    const val APP_NAME = "متجر المحبة"
    const val TAGLINE = "تسوّق أفضل المنتجات بأسعار مناسبة"
    const val BADGE = "متجر إلكتروني"
    const val SEARCH_HINT = "ابحث في متجر المحبة"
    const val ALL_LABEL = "الكل"
    const val EMPTY = "ما في نتائج مطابقة. جرّب كلمة تانية."
    const val BROWSE_TITLE = "تصفّح الأقسام"
    const val BROWSE_SUB = "اختر قسم لعرض تفاصيله"
    const val COUNT_LABEL = "@@N@@ عنصر"
    const val NAV_HOME = "الرئيسية"
    const val NAV_BROWSE = "التصفح"
    const val NAV_ACCOUNT = "حسابي"
    const val NOTIF_LABEL = "الإشعارات"
    const val NOTIF_SUB = "تنبيهات العروض والجديد"
    const val ABOUT_LABEL = "عن التطبيق"
    const val ABOUT_BODY = "متجر المحبة — تسوّق أفضل المنتجات بأسعار مناسبة"
    const val VERSION = "الإصدار 1.0"
    const val OK = "تم"
    const val FOOTER = "صُنع بواسطة بنّاء"

    val CATS = listOf(
        Cat("الأكثر مبيعاً"),
        Cat("عروض"),
        Cat("وصل حديثاً")
    )

    val ITEMS = listOf(
        Item("ساعة ذكية", "شاشة AMOLED، بطارية 7 أيام", "٢٤٩ ر.س", "الأكثر مبيعاً"),
        Item("سماعات لاسلكية", "عزل ضجيج، 30 ساعة", "١٧٩ ر.س", "عروض"),
        Item("حقيبة ظهر", "مقاومة للماء، 20 لتر", "١٢٥ ر.س", "وصل حديثاً"),
        Item("شاحن سريع", "65 واط، منفذين", "٨٩ ر.س", "الأكثر مبيعاً"),
        Item("لوحة مفاتيح", "ميكانيكية، إضاءة خلفية", "٢١٩ ر.س", "عروض"),
        Item("حامل موبايل", "ألمنيوم قابل للتعديل", "٤٥ ر.س", "وصل حديثاً")
    )
}
