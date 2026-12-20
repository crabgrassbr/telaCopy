# Componentes de terceiros

Inventário inicial, sujeito à conferência dos artefatos resolvidos antes da distribuição.

- AndroidX (Core, SplashScreen, Compose, Material 3, Activity, Lifecycle, Navigation, DataStore e Test), Kotlin, Compose Compiler, Coroutines, AGP e Gradle — Apache-2.0. Versões em gradle/libs.versions.toml. Wrapper do projeto Gradle, https://github.com/gradle/gradle/tree/v8.13.0, distribuição estável 8.13. Preservar avisos e conferir transitivas antes de distribuir.
- JUnit 4.13.2 — EPL-1.0, somente testes. JDK Temurin 17 para CI, conferir termos da distribuição OpenJDK e exceção Classpath.
- Space Grotesk — [origem](https://github.com/google/fonts/tree/00a38a53f92aef923b9353f40128e8f4552ddae4/ofl/spacegrotesk), [SIL OFL 1.1](licenses/SpaceGrotesk-OFL.txt).
- JetBrains Mono — [origem](https://github.com/google/fonts/tree/5b2a790a0441798066e4271b1052c4aa2237eeee/ofl/jetbrainsmono), [SIL OFL 1.1](licenses/JetBrainsMono-OFL.txt).

Arquivos de fontes sem modificação, renomeados para recursos Android. Hashes dos arquivos incorporados em gradle/artifacts.sha256. Os vetores Archive e da navegação foram desenhados para o telaCopy. Sem incorporação do HTTrack nesta etapa.
