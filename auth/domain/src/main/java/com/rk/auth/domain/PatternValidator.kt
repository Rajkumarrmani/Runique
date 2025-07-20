package com.rk.auth.domain

interface PatternValidator {
    fun matches(value: String): Boolean
}