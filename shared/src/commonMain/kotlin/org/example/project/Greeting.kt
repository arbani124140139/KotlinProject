package org.example.project



    class Greeting {
        private val platform = getPlatform()

        fun greet(): String {
            return """
            Halo, Arbani Hafizh Saragih!
            NIM: 124140139
            Platform: ${platform.name}
        """.trimIndent()
        }
    }

