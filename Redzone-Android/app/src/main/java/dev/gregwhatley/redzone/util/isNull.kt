package dev.gregwhatley.redzone.util

import kotlin.contracts.ExperimentalContracts
import kotlin.contracts.contract

@OptIn(ExperimentalContracts::class)
val <T> T?.isNull: Boolean
    get() {
        contract {
            returns(true) implies (this@isNull == null)
            returns(false) implies (this@isNull != null)
        }
        return this == null
    }
