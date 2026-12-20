# Dependências e proveniência do telaCopy

Referências do P00 para análise futura. Nenhuma dependência incorporada nesta etapa. Licenças e origens indicadas exigem conferência por componente antes da distribuição.

| Componente | Referência | Origem de referência | Licença ou condição |
|---|---|---|---|
| HTTrack | 4c6c0f3cdeeb153e9743415e1a6aaeaa423abe21 | https://github.com/xroche/httrack | GPLv3 |
| HTTrack Android | 1422c28104329cb30691dc9a0cce3785c9776878 | https://github.com/xroche/httrack-android | Referência de integração, conferir avisos por arquivo |
| CoffeeCatch | b14cdb0e76a26f92bf6d097c88e6bc2ea9a747ef | Submódulo app/src/main/jni/coffeecatch do HTTrack Android | BSD-2-Clause |
| Coucal | 1f70f0464af66c1ef52111fdf7bcee26d7ea6621 | Submódulo src/coucal do HTTrack | BSD-3-Clause |
| OpenSSL | 3.5.8 | https://openssl-library.org/ | Apache-2.0, vinculação estática de libssl.a e libcrypto.a |
| GNU libiconv | 1.17 | https://www.gnu.org/software/libiconv/ | LGPL/GPL conforme componentes |
| NanoHTTPD | 2.3.1 | https://github.com/NanoHttpd/nanohttpd | BSD-3-Clause, auditar manutenção e vulnerabilidades |
| Public Suffix List | Revisão a fixar | https://publicsuffix.org/ | MPL-2.0 |
| Android NDK | 27.3.13750724 | https://developer.android.com/ndk | Referência para ndk-build, conferir termos |

## SHA-256 informados a partir do script upstream

- OpenSSL 3.5.8 — `a8f84a39918ec6415ce765d9b429d313ba97b8143169c172e734b9514464f5b2`
- GNU libiconv 1.17 — `8f74213b56238c85a50a5329f77e06198771e70dd9a739779f4c02f65d971313`

Confirmar hashes, artefatos e origens oficiais independentemente antes de distribuir binários. Não presumir ausência de vulnerabilidades. Não substituir revisões aprovadas nem atualizar dependências críticas automaticamente. Conferir os [checkouts locais](PROJECT_STATUS.md).

## Política de integração

Verificar compatibilidade de Kotlin, Compose, Material 3, Coroutines, Room, WorkManager, AGP, Gradle, Java e SDK antes de fixar versões. Proibidas versões abertas ou inventadas. Registrar origem, versão, licença, integridade e alterações de cada componente.

Preservar GPL-3.0 do projeto, avisos, cabeçalhos e créditos de Xavier Roche e demais autores. A assinatura by @crabgrassbr identifica o telaCopy. Manter LICENSE e preparar oportunamente NOTICE, THIRD_PARTY_NOTICES.md, licenses/, seção no aplicativo, instruções de compilação e código-fonte correspondente. Auditar obrigações inclusive da vinculação estática. Esta relação preliminar não atesta conformidade jurídica.

## P01 — declarações locais

Consultar [catálogo](../gradle/libs.versions.toml), [avisos](../THIRD_PARTY_NOTICES.md) e [hashes](../gradle/artifacts.sha256). Conferir com `sha256sum -c gradle/artifacts.sha256`. Scripts e JAR do Gradle v8.13.0. Validar distribuição BIN 8.13 por distributionSha256Sum em gradle-wrapper.properties contra https://gradle.org/release-checksums/. O Compose BOM 2025.07.00 referencia UI 1.8.3 e Material 3 1.3.2. Conferir versões transitivas no CI antes de declarar compatibilidade prática. A versão de correção de Temurin 17 depende do runner e deve ser registrada no log.
