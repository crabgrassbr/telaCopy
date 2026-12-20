# Ambiente de desenvolvimento do telaCopy

Auditoria local do P00. Samsung Galaxy A12, Termux e Debian PRoot informados pelo proprietário. Modelo físico e camada de execução sem verificação independente. Raiz Git e diretório atual observados em /root/projects/telaCopy-workspace/telaCopy. Referências somente leitura em ../upstream/httrack/ e ../upstream/httrack-android/.

## Medição pontual

- Debian GNU/Linux 13 Trixie, aarch64, 8 processadores disponíveis.
- RAM de 3,7 GiB, 2,7 GiB usados, 257 MiB livres, 844 MiB em buffers e cache, 945 MiB disponíveis. Swap de 4,0 GiB com 2,0 GiB usados.
- Volume de 52 GiB, 35 GiB usados, 17 GiB disponíveis, ocupação de 69%. Reavaliar antes de operações grandes.
- OpenJDK 21.0.13.1 e Codex CLI 0.179.0 consultados diretamente. javac, Python 3, Node.js, npm, Git, GitHub CLI, CMake, Ninja, GCC, G++, make, jq, tree, ripgrep, pkg-config e adb encontrados no PATH. Presença não comprova funcionamento.
- adb em /usr/bin/adb. ANDROID_HOME e ANDROID_SDK_ROOT apontavam para diretórios existentes. ANDROID_NDK_HOME e ANDROID_NDK_ROOT indefinidas ou sem diretório existente. gradle, sdkmanager e ndk-build ausentes do PATH. SDK, API 36, Build Tools, NDK e compatibilidade local sem validação.

## Limitações

O root simulado não concede privilégios reais no Android. Não depender de Docker local, systemd, montagens, namespaces privilegiados ou virtualização. O proprietário relatou falhas do Bubblewrap com /dev/null, /proc/self/fd e montagens, além de isolamento insuficiente com Landlock legado. A tentativa inicial da auditoria terminou com código 101 por exigir Bubblewrap para isolar sockets do app-server. Duas consultas de leitura foram realizadas sob aprovação individual fora do sandbox. Manter supervisão conforme [AGENTS.md](../AGENTS.md).

## Integração contínua planejada

Reservar builds Android pesados para runners padrão hospedados no GitHub Actions. Repositório público, Actions habilitado e permissões padrão de leitura conforme proprietário, sem consulta remota no P00. Separar testes, build, segurança e release. Começar com builds manuais, verificações leves em pull requests e releases controladas por tags e autorização.

Fixar Actions por SHA completo e dependências por versão. Verificar Gradle Wrapper, hashes e caches. Executar testes, lint, análise de segurança e inventário. Guardar artefatos e logs sanitizados. Verificar bibliotecas nativas, alinhamento de 16 KB e ABI arm64-v8a do APK.

Usar permissões mínimas e contents: write apenas no job que publica releases. Nunca executar código externo não confiável com segredos nem usar pull_request_target para executar contribuições arbitrárias. Não publicar chaves nem criar secrets automaticamente. Definir assinatura antes da distribuição estável.
