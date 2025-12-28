package englishmobile.com

import englishmobile.com.models.ImageData
import englishmobile.com.models.ImageTestData
import englishmobile.com.models.WordTestData

object Constants {
    val testList = listOf(
        WordTestData(
            0,
            "Я сломал руку",
            "I have broken my arm",
            listOf("I", "my", "have", "mine", "broken", "arm", "broke", "was")
        ),
        WordTestData(
            1,
            "Я редко смотрю телевизор",
            "I rarely watch TV",
            listOf(
                "I", "TV", "watch", "My", "see",
                "rarely", "watching", "are",
            )
        ),
        WordTestData(
            2,
            "Вчера я уехал на такси",
            "I took a cab yesterday",
            listOf(
                "took", "I", "a", "cab",
                "yesterday", "ago", "taken", "taked"
            )
        ),
        WordTestData(
            3,
            "Эта зима будет холодной",
            "This winter will be cold",
            listOf(
                "The", "be", "cold", "frosty",
                "will", "winter", "freezing", "This"
            )
        ),
        WordTestData(
            4,
            "На следующей неделе мне исполнится 18 лет",
            "I will turn 18 next week",
            listOf(
                "I", "shift", "will", "18",
                "turn", "next", "week", "have"
            )
        ),
        WordTestData(
            5,
            "Этот тест проще простого",
            "This task is a piece of cake",
            listOf(
                "This", "task", "is", "a",
                "pie", "cake", "piece", "of"
            )
        ),
        WordTestData(
            6,
            "Ну, ты смотришь на следующего производителя паники",
            "Well, you are looking at panic's next producer",
            listOf(
                "Well,", "you", "are", "looking", "last",
                "at", "panic's", "next", "producer", "is", "user"
            )
        ),
        WordTestData(
            7,
            "Значит, вам нужен черный ход в их программном обеспечении",
            "You are gonna have to program in a trap door",
            listOf("You", "are", "gonna", "have", "to", "in", "a", "trap", "door", "at", "has", "program")
        ),
        WordTestData(
            8,
            "Запрос по ним отмечен как срочный",
            "They are flagged urgent",
            listOf("They", "are", "flagged", "urgent", "important", "how")
        ),
        WordTestData(
            9,
            "Леди Мэри рассказывала мне о съезде",
            "Lady Mary is been telling me all about her conference",
            listOf("Lady Mary", "is", "been", "her", "his",
                "telling", "telled", "me", "all about", "conference"
            )
        ),
        WordTestData(
            10,
            "Как так, вы - стюардесса и боитесь летать?",
            "How is it that, being a stewardess, you are scared to fly?",
            listOf(
                "How", "is", "it", "that,", "being", "a stewardess,",
                "you", "are", "scared", "to fly?", "Are", "was", "women",
            )
        ),
    )

    private val imageDataList = listOf(
        ImageData(0, "Apple", R.drawable.ic_apple),
        ImageData(1, "Orange", R.drawable.ic_orange),
        ImageData(2, "Flower", R.drawable.ic_flower),
        ImageData(3, "Dog", R.drawable.ic_dog),
        ImageData(4, "Cat", R.drawable.ic_cat),
        ImageData(5, "Berries", R.drawable.yagods),
        ImageData(6, "Owl", R.drawable.sova),
        ImageData(7, "Kiwi", R.drawable.kiwi)
    )

    val imageTestDataList = listOf(
        ImageTestData(
            0,
            imageDataList[0],
            listOf(imageDataList[0], imageDataList[1], imageDataList[2], imageDataList[3])
        ),
        ImageTestData(
            1,
            imageDataList[1],
            listOf(imageDataList[1], imageDataList[2], imageDataList[3], imageDataList[4])
        ),
        ImageTestData(
            2,
            imageDataList[2],
            listOf(imageDataList[2], imageDataList[3], imageDataList[4], imageDataList[1])
        ),
        ImageTestData(
            3,
            imageDataList[3],
            listOf(imageDataList[3], imageDataList[4], imageDataList[5], imageDataList[2])
        ),
        ImageTestData(
            4,
            imageDataList[4],
            listOf(imageDataList[4], imageDataList[1], imageDataList[6], imageDataList[3])
        ),
        ImageTestData(
            5,
            imageDataList[5],
            listOf(imageDataList[4], imageDataList[5], imageDataList[2], imageDataList[3])
        ),
        ImageTestData(
            6,
            imageDataList[6],
            listOf(imageDataList[4], imageDataList[6], imageDataList[5], imageDataList[3])
        ),
    )
}