package jetbrains.kotlin.course.almost.done


fun trimPicture(picture: String): String = picture.trimIndent()


fun applyBordersFilter(picture: String): String{
    val list = picture.lines()
    val maxWidth = getPictureWidth(picture)
    val sb = StringBuilder()

    sb.append(borderSymbol.toString().repeat(maxWidth + 4))
    sb.append(newLineSymbol)

    for (item in list){
        sb.append("$borderSymbol$separator$item")
        if (item.length < maxWidth){
            sb.append(separator.toString().repeat(maxWidth - item.length))
        }

        sb.append("$separator$borderSymbol$newLineSymbol")
    }
    sb.append(borderSymbol.toString().repeat(maxWidth + 4))
    sb.append(newLineSymbol)
    return sb.toString()
}


fun applySquaredFilter(picture: String): String {
    val rows = picture.lines()
    val width = getPictureWidth(picture)
    val horizontalBorder = borderSymbol.toString().repeat((width + 4) * 2)

    val sb = StringBuilder().apply {
        append(horizontalBorder).append(newLineSymbol)

        for (row in rows) {
            val paddedRow = buildString {
                append(borderSymbol).append(separator).append(row)
                append(separator.toString().repeat(width - row.length))
                append(separator).append(borderSymbol)
            }
            append(paddedRow.repeat(2)).append(newLineSymbol)
        }
    }

    return buildString {
        append(sb.toString().repeat(2))
        append(horizontalBorder).append(newLineSymbol)
    }
}


fun applyFilter(picture: String, filter: String): String {
    return when (filter) {
        "borders" -> applyBordersFilter(trimPicture(picture))
        "squared" -> applySquaredFilter(trimPicture(picture))
        else -> error("error")
    }
}


fun safeReadLine(): String = readlnOrNull() ?: error("Null value received")


fun chooseFilter(): String {
    while (true) {
        println("Please choose the filter: 'borders' or 'squared'")
        val input = safeReadLine()
        when (input){
            "borders" -> return "borders"
            "squared" -> return "squared"
            else -> println("Please input 'borders' or 'squared'")
        }
    }
}


fun choosePicture(): String {
    val pictures = allPictures()
    while (true) {
        println("Please choose a picture. The possible options are: $pictures")
        val input = safeReadLine()
        getPictureByName(input)?.let {
            return@choosePicture it
        }
    }
}


fun getPicture(): String {
    while (true) {
        println("Do you want to use a predefined picture or a custom one? Please input 'yes' for a predefined image or 'no' for a custom one")
        val answer = safeReadLine()
        when (answer) {
            "yes" -> return choosePicture()
            "no" -> {
                println("Please input a custom picture")
                val pic = safeReadLine()
                return pic
            }

            else -> println("Please input 'yes' or 'no'")
        }
    }
}


fun photoshop(): Unit {
    val picture = getPicture()
    val filter = chooseFilter()
    println("The old image:")
    println(picture)
    println("The transformed picture:")
    println(applyFilter(picture, filter))
}


fun main() {
    // Uncomment this code on the last step of the game

    photoshop()
}
