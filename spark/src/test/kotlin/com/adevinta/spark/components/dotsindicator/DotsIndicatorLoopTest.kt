/*
 * Copyright (c) 2026 Adevinta
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package com.adevinta.spark.components.dotsindicator

import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class DotsIndicatorLoopTest {

    @Test
    fun restart_goes_forward_then_back_to_the_first_page() {
        assertEquals(listOf(1, 2, 0, 1), sequence(DotsIndicatorLoop.Restart, steps = 4))
    }

    @Test
    fun reverse_turns_at_both_ends() {
        assertEquals(listOf(1, 2, 1, 0, 1, 2), sequence(DotsIndicatorLoop.Reverse, steps = 6))
    }

    @Test
    fun stop_ends_on_the_last_page() {
        assertEquals(listOf(1, 2), sequence(DotsIndicatorLoop.Stop, steps = 5))
    }

    @Test
    fun reverse_on_the_last_page_goes_backward() {
        assertEquals(AutoStep(page = 1, forward = false), nextAutoStep(2, 3, DotsIndicatorLoop.Reverse, true))
    }

    @Test
    fun reverse_on_the_first_page_going_backward_goes_forward() {
        assertEquals(AutoStep(page = 1, forward = true), nextAutoStep(0, 3, DotsIndicatorLoop.Reverse, false))
    }

    @Test
    fun page_above_the_range_is_clamped_to_the_last_page() {
        assertEquals(AutoStep(page = 0, forward = true), nextAutoStep(10, 3, DotsIndicatorLoop.Restart, true))
        assertNull(nextAutoStep(10, 3, DotsIndicatorLoop.Stop, true))
        assertEquals(AutoStep(page = 1, forward = false), nextAutoStep(10, 3, DotsIndicatorLoop.Reverse, true))
    }

    @Test
    fun page_below_the_range_is_clamped_to_the_first_page() {
        assertEquals(AutoStep(page = 1, forward = true), nextAutoStep(-5, 3, DotsIndicatorLoop.Restart, true))
        assertEquals(AutoStep(page = 1, forward = true), nextAutoStep(-5, 3, DotsIndicatorLoop.Stop, true))
        assertEquals(AutoStep(page = 1, forward = true), nextAutoStep(-5, 3, DotsIndicatorLoop.Reverse, false))
    }

    @Test
    fun no_step_for_zero_or_one_page() {
        DotsIndicatorLoop.entries.forEach { loop ->
            listOf(0, 1).forEach { pageCount ->
                listOf(true, false).forEach { forward ->
                    assertNull(nextAutoStep(0, pageCount, loop, forward), "$loop with $pageCount pages")
                }
            }
        }
    }

    /** Follows the steps from page 0 of 3 pages, as the indicator does, until no step remains. */
    private fun sequence(loop: DotsIndicatorLoop, steps: Int): List<Int> {
        val pages = mutableListOf<Int>()
        var page = 0
        var forward = true
        repeat(steps) {
            val step = nextAutoStep(page, 3, loop, forward) ?: return pages
            pages += step.page
            page = step.page
            forward = step.forward
        }
        return pages
    }
}
