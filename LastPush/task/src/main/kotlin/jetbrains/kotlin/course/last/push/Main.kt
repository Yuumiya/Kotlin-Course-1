package jetbrains.kotlin.course.last.push

// You will use this function later
fun getPattern(): String {
    println(
        "Do you want to use a pre-defined pattern or a custom one? " +
                "Please input 'yes' for a pre-defined pattern or 'no' for a custom one"
    )
    do {
        when (safeReadLine()) {
            "yes" -> {
                return choosePattern()
            }
            "no" -> {
                println("Please, input a custom picture")
                return safeReadLine()
            }
            else -> println("Please input 'yes' or 'no'")
        }
    } while (true)
}

// You will use this function later
fun choosePattern(): String {
    do {
        println("Please choose a pattern. The possible options: ${allPatterns().joinToString(", ")}")
        val name = safeReadLine()
        val pattern = getPatternByName(name)
        pattern?.let {
            return@choosePattern pattern
        }
    } while (true)
}

fun dropTopLine(image: String, width: Int, patternHeight: Int, patternWidth: Int): String {
    if (patternHeight <= 1) {
        return image
    }
    val firstNewLineIndex = image.indexOf('\n')
    if (firstNewLineIndex == -1) {
        return image
    }
    val charsToDrop = firstNewLineIndex + 1
    return image.drop(charsToDrop)
}

// You will use this function later
fun chooseGenerator(): String {
    var toContinue = true
    var generator = ""
    println("Please choose the generator: 'canvas' or 'canvasGaps'.")
    do {
        when (val input = safeReadLine()) {
            "canvas", "canvasGaps" -> {
                toContinue = false
                generator = input
            }
            else -> println("Please, input 'canvas' or 'canvasGaps'")
        }
    } while (toContinue)
    return generator
}

fun getPatternHeight(pattern: String): Int {
    val lines = pattern.lines()
    return lines.size
}

fun fillPatternRow(patternRow: String, patternWidth: Int): String {
    check(patternRow.length <= patternWidth) { "Pattern row is longer than the allowed pattern width." }

    val spacesToAdd = patternWidth - patternRow.length
    return patternRow + separator.toString().repeat(spacesToAdd)
}

fun repeatHorizontally(pattern: String, n: Int, patternWidth: Int): String {
    val lines = pattern.lines()
    return lines.joinToString(newLineSymbol) { line ->
        val filled = fillPatternRow(line, patternWidth)
        filled.repeat(n)
    }
}

fun canvasGenerator(pattern: String, width: Int, height: Int): String {
    val patternWidth = getPatternWidth(pattern)
    val patternHeight = getPatternHeight(pattern)

    val horizontalRepeated = repeatHorizontally(pattern, width, patternWidth)

    val result = StringBuilder()

    for (level in 0 until height) {
        val levelImage = if (level == 0) {
            horizontalRepeated
        } else {
            dropTopLine(horizontalRepeated, width, patternHeight, patternWidth)
        }
        if (level > 0) {
            result.append(newLineSymbol)
        }
        result.append(levelImage)
    }

    return result.toString()
}

fun canvasWithGapsGenerator(pattern: String, width: Int, height: Int): String {
    val patternLines = pattern.lines()
    val patternHeight = patternLines.size
    val patternWidth = patternLines.maxOfOrNull { it.length } ?: 0
    val result = StringBuilder()

    for (level in 0 until height) {
        val isEvenLevel = level % 2 == 0
        val levelLines = Array(patternHeight) { StringBuilder() }

        for (position in 0 until width) {
            val isGap = if (isEvenLevel) position % 2 != 0 else position % 2 == 0

            for (lineIndex in 0 until patternHeight) {
                val line = patternLines.getOrElse(lineIndex) { "" }
                val filledLine = line.padEnd(patternWidth, ' ')
                if (isGap) {
                    levelLines[lineIndex].append(" ".repeat(patternWidth))
                } else {
                    levelLines[lineIndex].append(filledLine)
                }
            }
        }
        if (level > 0) {
            result.append(newLineSymbol)
        }
        result.append(levelLines.joinToString(newLineSymbol))
    }

    return result.toString()
}




// You will use this function later
fun safeReadLine(): String = readlnOrNull() ?: error("Your input is incorrect, sorry")

fun main() {
    // Uncomment this code on the last step of the game

    // val pattern = getPattern()
    // val generatorName = chooseGenerator()
    // println("Please input the width of the resulting picture:")
    // val width = safeReadLine().toInt()
    // println("Please input the height of the resulting picture:")
    // val height = safeReadLine().toInt()

    // println("The pattern:$newLineSymbol${pattern.trimIndent()}")

    // println("The generated image:")
    // println(applyGenerator(pattern, generatorName, width, height))
}
