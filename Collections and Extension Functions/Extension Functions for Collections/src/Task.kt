fun List<Int>.sumOdd(): Int {
    return this.filter { it % 2 != 0 }.sum()
}