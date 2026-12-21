# Componentes de terceiros

Inventário inicial, sujeito à conferência dos artefatos resolvidos antes da distribuição.

- AndroidX (Core, SplashScreen, Compose, Material 3, Activity, Lifecycle, Navigation, DataStore e Test), Kotlin, Compose Compiler, Coroutines, AGP e Gradle — Apache-2.0. Versões em gradle/libs.versions.toml. Wrapper do projeto Gradle, https://github.com/gradle/gradle/tree/v8.13.0, distribuição estável 8.13. Preservar avisos e conferir transitivas antes de distribuir.
- JUnit 4.13.2 — EPL-1.0, somente testes. JDK Temurin 17 para CI, conferir termos da distribuição OpenJDK e exceção Classpath.
- Space Grotesk — [origem](https://github.com/google/fonts/tree/00a38a53f92aef923b9353f40128e8f4552ddae4/ofl/spacegrotesk), [SIL OFL 1.1](licenses/SpaceGrotesk-OFL.txt).
- JetBrains Mono — [origem](https://github.com/google/fonts/tree/5b2a790a0441798066e4271b1052c4aa2237eeee/ofl/jetbrainsmono), [SIL OFL 1.1](licenses/JetBrainsMono-OFL.txt).

Arquivos de fontes sem modificação, renomeados para recursos Android. Hashes dos arquivos incorporados em gradle/artifacts.sha256. Os vetores Archive e da navegação foram desenhados para o telaCopy. Sem incorporação do HTTrack nesta etapa.

## Transitivas da configuração debugRuntimeClasspath — b91a2dc

O [inventário do CI](https://github.com/crabgrassbr/telaCopy/actions/runs/50698740458) lista dependências e restrições de versão. Não é uma lista de arquivos efetivamente empacotados. Conferência por amostragem dos metadados publicados.

| Componente e versão | Licença declarada | Evidência |
|---|---|---|
| DataStore Preferences External Protobuf 1.1.7 | BSD-3-Clause | [POM AndroidX](https://dl.google.com/dl/android/maven2/androidx/datastore/datastore-preferences-external-protobuf/1.1.7/datastore-preferences-external-protobuf-1.1.7.pom) |
| ListenableFuture 1.0 | Apache-2.0 herdada | [POM pai Guava 26.0-android](https://repo.maven.apache.org/maven2/com/google/guava/guava-parent/26.0-android/guava-parent-26.0-android.pom) |
| Okio JVM 3.4.0, JetBrains Annotations 23.0.0 e JSpecify 1.0.0 | Apache-2.0 | POMs de com.squareup.okio, org.jetbrains e org.jspecify no Maven Central |
| Kotlin Stdlib 2.2.21, Parcelize Runtime 1.9.22, Coroutines Core JVM 1.10.2 e Serialization Core JVM 1.7.3 | Apache-2.0 | POMs de org.jetbrains.kotlin e org.jetbrains.kotlinx no Maven Central |

Consultar [Apache-2.0](licenses/Apache-2.0.txt). A licença BSD do Protobuf deve ser tratada separadamente. Antes da distribuição, identificar a revisão incorporada, preservar o texto e os avisos de copyright correspondentes e conferir sua inclusão com o binário. Verificar também os avisos dos demais componentes resolvidos e as fontes na distribuição final. A inspeção do Build 03 encontrou cinco textos Apache em META-INF de AndroidX. Isso não comprova conformidade integral.
