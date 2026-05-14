package com.matrusneh.app.ui.growth

data class WeeklyGrowthData(
    val week: Int,
    val sizeKannada: String,
    val sizeEnglish: String,
    val weightKannada: String,
    val weightEnglish: String,
    val descriptionKannada: String,
    val descriptionEnglish: String,
    val emoji: String
)

val babyGrowthData = listOf(
    WeeklyGrowthData(
        week = 4,
        sizeKannada = "ಗಸಗಸೆ ಬೀಜದ ಗಾತ್ರ",
        sizeEnglish = "Size of a poppy seed",
        weightKannada = "1 ಗ್ರಾಂ",
        weightEnglish = "1 gram",
        descriptionKannada = "ಭ್ರೂಣ ರಚನೆ ಆರಂಭವಾಗಿದೆ. ಹೃದಯ ಬಡಿತ ಪ್ರಾರಂಭವಾಗುತ್ತಿದೆ.",
        descriptionEnglish = "Embryo is forming. Heart is beginning to beat.",
        emoji = "🌱"
    ),
    WeeklyGrowthData(
        week = 8,
        sizeKannada = "ಹಣ್ಣಿನ ಗಾತ್ರ",
        sizeEnglish = "Size of a raspberry",
        weightKannada = "1 ಗ್ರಾಂ",
        weightEnglish = "1 gram",
        descriptionKannada = "ಬೆರಳುಗಳು ರೂಪುಗೊಳ್ಳುತ್ತಿವೆ. ಕಣ್ಣುಗಳು ಅಭಿವೃದ್ಧಿ ಹೊಂದುತ್ತಿವೆ.",
        descriptionEnglish = "Fingers are forming. Eyes are developing.",
        emoji = "🫐"
    ),
    WeeklyGrowthData(
        week = 12,
        sizeKannada = "ನಿಂಬೆ ಹಣ್ಣಿನ ಗಾತ್ರ",
        sizeEnglish = "Size of a lime",
        weightKannada = "14 ಗ್ರಾಂ",
        weightEnglish = "14 grams",
        descriptionKannada = "ಮಗುವಿನ ಮೂಳೆಗಳು ಗಟ್ಟಿಯಾಗುತ್ತಿವೆ. ಉಗುರುಗಳು ಬೆಳೆಯುತ್ತಿವೆ.",
        descriptionEnglish = "Baby's bones are hardening. Nails are growing.",
        emoji = "🍋"
    ),
    WeeklyGrowthData(
        week = 16,
        sizeKannada = "ಆವಕಾಡೊ ಗಾತ್ರ",
        sizeEnglish = "Size of an avocado",
        weightKannada = "100 ಗ್ರಾಂ",
        weightEnglish = "100 grams",
        descriptionKannada = "ಮಗು ಕೇಳಲು ಆರಂಭಿಸಬಹುದು. ತಾಯಿಯ ಧ್ವನಿ ಗುರುತಿಸುತ್ತದೆ.",
        descriptionEnglish = "Baby may start hearing. Recognizes mother's voice.",
        emoji = "🥑"
    ),
    WeeklyGrowthData(
        week = 20,
        sizeKannada = "ಬಾಳೆಹಣ್ಣಿನ ಗಾತ್ರ",
        sizeEnglish = "Size of a banana",
        weightKannada = "300 ಗ್ರಾಂ",
        weightEnglish = "300 grams",
        descriptionKannada = "ಒದೆತಗಳು ಅನುಭವಿಸಬಹುದು. ಮಗು ನಿದ್ರೆ ಮತ್ತು ಎಚ್ಚರ ಆಗುತ್ತದೆ.",
        descriptionEnglish = "You may feel kicks. Baby sleeps and wakes.",
        emoji = "🍌"
    ),
    WeeklyGrowthData(
        week = 24,
        sizeKannada = "ಕಿತ್ತಳೆ ಹಣ್ಣಿನ ಗಾತ್ರ",
        sizeEnglish = "Size of a corn cob",
        weightKannada = "600 ಗ್ರಾಂ",
        weightEnglish = "600 grams",
        descriptionKannada = "ಮಗುವಿನ ಶ್ವಾಸಕೋಶ ಅಭಿವೃದ್ಧಿ ಹೊಂದುತ್ತಿದೆ. ಕಣ್ಣು ತೆರೆಯಬಹುದು.",
        descriptionEnglish = "Baby's lungs are developing. Eyes may open.",
        emoji = "🌽"
    ),
    WeeklyGrowthData(
        week = 28,
        sizeKannada = "ಬದನೆಕಾಯಿ ಗಾತ್ರ",
        sizeEnglish = "Size of an eggplant",
        weightKannada = "1 ಕೆಜಿ",
        weightEnglish = "1 kilogram",
        descriptionKannada = "ಮಗು ಕನಸು ಕಾಣಬಹುದು. ಮೆದುಳು ವೇಗವಾಗಿ ಬೆಳೆಯುತ್ತಿದೆ.",
        descriptionEnglish = "Baby may dream. Brain is growing rapidly.",
        emoji = "🍆"
    ),
    WeeklyGrowthData(
        week = 32,
        sizeKannada = "ತೆಂಗಿನಕಾಯಿ ಗಾತ್ರ",
        sizeEnglish = "Size of a coconut",
        weightKannada = "1.8 ಕೆಜಿ",
        weightEnglish = "1.8 kilograms",
        descriptionKannada = "ಮಗು ತಲೆಕೆಳಗಾಗಿ ತಿರುಗುತ್ತಿದೆ. ಚರ್ಮ ತುಂಬುತ್ತಿದೆ.",
        descriptionEnglish = "Baby is turning head down. Skin is filling out.",
        emoji = "🥥"
    ),
    WeeklyGrowthData(
        week = 36,
        sizeKannada = "ಪೇರಲ ಹಣ್ಣಿನ ಗಾತ್ರ",
        sizeEnglish = "Size of a papaya",
        weightKannada = "2.6 ಕೆಜಿ",
        weightEnglish = "2.6 kilograms",
        descriptionKannada = "ಮಗು ಹೆರಿಗೆಗೆ ಸಿದ್ಧವಾಗುತ್ತಿದೆ. ಶ್ವಾಸಕೋಶ ಪಕ್ವವಾಗಿದೆ.",
        descriptionEnglish = "Baby is preparing for birth. Lungs are mature.",
        emoji = "🍈"
    ),
    WeeklyGrowthData(
        week = 40,
        sizeKannada = "ಕಲ್ಲಂಗಡಿ ಗಾತ್ರ",
        sizeEnglish = "Size of a watermelon",
        weightKannada = "3.4 ಕೆಜಿ",
        weightEnglish = "3.4 kilograms",
        descriptionKannada = "ಮಗು ಹೆರಿಗೆಗೆ ಸಂಪೂರ್ಣ ಸಿದ್ಧ! ತಾಯಿಯನ್ನು ಭೇಟಿ ಮಾಡಲು ಕಾಯುತ್ತಿದೆ.",
        descriptionEnglish = "Baby is fully ready for birth! Waiting to meet you.",
        emoji = "🍉"
    )
)

fun getGrowthForWeek(week: Int): WeeklyGrowthData {
    return babyGrowthData.minByOrNull { kotlin.math.abs(it.week - week) }
        ?: babyGrowthData.last()
}