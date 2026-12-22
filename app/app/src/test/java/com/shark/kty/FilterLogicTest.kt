package com.selach.kty

import org.junit.Assert.assertEquals
import org.junit.Test

class FilterLogicTest {
    @Test
    fun logFilterByQueryAndLevel() {
        val lines = listOf("boot ok", "ERROR failed", "warning slow", "root success")
        assertEquals(listOf("ERROR failed"), filterLogLines(lines, "", "error"))
        assertEquals(listOf("warning slow"), filterLogLines(lines, "slow", "warning"))
        assertEquals(lines, filterLogLines(lines, "", "all"))
    }

    @Test
    fun historyFilterByResult() {
        val entries = listOf(
            HistoryEntry("a.log", "t", "KernelSU", "x", "SUCCESS", 1L, "k", "m"),
            HistoryEntry("b.log", "t", "KernelSU", "x", "FAIL", 1L, "k", "m"),
        )
        assertEquals(1, filterHistoryEntries(entries, "SUCCESS").size)
        assertEquals(2, filterHistoryEntries(entries, "all").size)
    }
}
