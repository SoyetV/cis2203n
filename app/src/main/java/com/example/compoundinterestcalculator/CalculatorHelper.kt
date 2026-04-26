package com.example.compoundinterestcalculator

import kotlin.math.pow

/**
 * CalculatorHelper.kt
 *
 * Utility object that encapsulates the compound interest business logic,
 * keeping it separate from the UI layer (MainActivity).
 *
 * Compound Interest Formula:  A = P * (1 + r/n)^(n*t)
 * Effective Annual Rate:      EAR = (1 + r/n)^n - 1
 */
object CalculatorHelper {

    /**
     * Computes compound interest results.
     *
     * @param principal      The initial amount (P), must be > 0
     * @param annualRatePct  Annual interest rate as a percentage (e.g., 5.5 for 5.5%)
     * @param n              Compounding frequency per year (1, 2, 4, 12, 365)
     * @param timeYears      Time in years (fractional values allowed)
     * @return               A [CompoundResult] data class with all computed values
     */
    fun calculate(
        principal: Double,
        annualRatePct: Double,
        n: Int,
        timeYears: Double
    ): CompoundResult {
        require(principal > 0)     { "Principal must be positive" }
        require(annualRatePct > 0) { "Rate must be positive" }
        require(n > 0)             { "Compounding frequency must be positive" }
        require(timeYears > 0)     { "Time must be positive" }

        val r  = annualRatePct / 100.0
        val nD = n.toDouble()

        val totalAmount          = principal * (1.0 + r / nD).pow(nD * timeYears)
        val totalInterest        = totalAmount - principal
        val effectiveAnnualRate  = (1.0 + r / nD).pow(nD) - 1.0

        return CompoundResult(
            principal           = principal,
            totalAmount         = totalAmount,
            totalInterest       = totalInterest,
            effectiveAnnualRate = effectiveAnnualRate,
            annualRateDecimal   = r,
            compoundingFrequency = n,
            timeYears           = timeYears
        )
    }

    fun monthsToYears(months: Double): Double = months / 12.0
}

data class CompoundResult(
    val principal: Double,
    val totalAmount: Double,
    val totalInterest: Double,
    val effectiveAnnualRate: Double,
    val annualRateDecimal: Double,
    val compoundingFrequency: Int,
    val timeYears: Double
)
