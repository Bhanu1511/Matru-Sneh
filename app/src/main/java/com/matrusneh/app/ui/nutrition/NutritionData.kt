package com.matrusneh.app.ui.nutrition

data class FoodItem(
    val kannada: String,
    val english: String,
    val emoji: String,
    val category: String
)

data class FoodCategory(
    val kannadaName: String,
    val englishName: String,
    val emoji: String,
    val color: Long,
    val items: List<FoodItem>
)

val foodCategories = listOf(
    FoodCategory(
        kannadaName = "ಧಾನ್ಯಗಳು",
        englishName = "Grains",
        emoji = "🌾",
        color = 0xFFFAEEDA,
        items = listOf(
            FoodItem("ರಾಗಿ", "Ragi", "🌾", "Grains"),
            FoodItem("ಅಕ್ಕಿ", "Rice", "🍚", "Grains"),
            FoodItem("ಗೋಧಿ", "Wheat", "🍞", "Grains")
        )
    ),
    FoodCategory(
        kannadaName = "ಪ್ರೋಟೀನ್",
        englishName = "Proteins",
        emoji = "🥚",
        color = 0xFFE1F5EE,
        items = listOf(
            FoodItem("ಬೇಳೆ", "Pulses / Dal", "🫘", "Proteins"),
            FoodItem("ಮೊಟ್ಟೆ", "Eggs", "🥚", "Proteins"),
            FoodItem("ಹಾಲು", "Milk", "🥛", "Proteins")
        )
    ),
    FoodCategory(
        kannadaName = "ತರಕಾರಿಗಳು",
        englishName = "Vegetables",
        emoji = "🥬",
        color = 0xFFEAF3DE,
        items = listOf(
            FoodItem("ಸೊಪ್ಪು", "Leafy Greens", "🥬", "Vegetables"),
            FoodItem("ನುಗ್ಗೆ ಸೊಪ್ಪು", "Drumstick Leaves", "🌿", "Vegetables"),
            FoodItem("ಕ್ಯಾರೆಟ್", "Carrot", "🥕", "Vegetables")
        )
    ),
    FoodCategory(
        kannadaName = "ಹಣ್ಣುಗಳು",
        englishName = "Fruits",
        emoji = "🍌",
        color = 0xFFFCEBEB,
        items = listOf(
            FoodItem("ಬಾಳೆಹಣ್ಣು", "Banana", "🍌", "Fruits"),
            FoodItem("ಪಪ್ಪಾಯಿ", "Papaya", "🍈", "Fruits"),
            FoodItem("ಸೇಬು", "Apple", "🍎", "Fruits")
        )
    )
)