package com.example.electricitybill.constants

import com.example.electricitybill.model.Slab

object AppConstants {
    // Configurable Slab Table [cite: 4, 13]
    val SLAB_CONFIG = listOf(
        Slab(1, 100, 5.0),    // 1-100 units @ $5 [cite: 6, 10]
        Slab(101, 500, 8.0),  // 101-500 units @ $8 [cite: 7, 11]
        Slab(501, null, 10.0) // > 500 units @ $10 [cite: 8, 12]
    )
}