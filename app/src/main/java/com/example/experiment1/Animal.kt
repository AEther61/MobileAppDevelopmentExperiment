package com.example.experiment1

import androidx.annotation.DrawableRes

/** 实验三用到的动物数据，ListView 与 RecyclerView 共用。 */
data class Animal(
    val name: String,
    @param:DrawableRes val imageRes: Int,
)

/** 顺序与实验指导书截图一致：Lion、Tiger、Monkey、Dog、Cat、Elephant。 */
val defaultAnimals = listOf(
    Animal("Lion", R.drawable.animal_lion),
    Animal("Tiger", R.drawable.animal_tiger),
    Animal("Monkey", R.drawable.animal_monkey),
    Animal("Dog", R.drawable.animal_dog),
    Animal("Cat", R.drawable.animal_cat),
    Animal("Elephant", R.drawable.animal_elephant),
)
