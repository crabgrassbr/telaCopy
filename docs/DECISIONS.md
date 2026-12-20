# Decisões arquiteturais do telaCopy

Diretrizes aprovadas no P00 para implementação futura. Alterações relevantes devem registrar motivação, impacto, evidências e autorização aplicável.

| ID | Decisão | Fundamentação e consequência |
|---|---|---|
| ADR-001 | Kotlin, Compose e módulos sob demanda | Contratos explícitos favorecem testes e evolução incremental. Evitar módulos vazios. |
| ADR-002 | HTTrack na revisão fixada, JNI, ndk-build e arm64-v8a | Manter a base auditada e compatibilidade ARMv8.0. Verificar hashes, ABI e alinhamento de 16 KB. |
| ADR-003 | Binder IPC com :engine e uma sessão nativa ativa | Conter falhas do motor e evitar concorrência não demonstrada como segura. O UID é compartilhado. |
| ADR-004 | Área privada de trabalho e exportação via SAF | O motor exige caminhos convencionais. Orçar espaço adicional e verificar cópia antes da remoção. |
| ADR-005 | TLS Security Level 2 e validação de identidade | Nível criptográfico e validação de certificado e host exigem controles separados. Legado somente confirmado e contextual. |
| ADR-006 | WebView controlada para conteúdo dinâmico | Limitar recursos, separar sessões e explicitar dependências remotas. |
| ADR-007 | Visualização em loopback separada da API administrativa | Conteúdo arquivado é hostil em potencial. Separar origens e exigir autenticação administrativa. |
| ADR-008 | Builds Android pesados no GitHub Actions | PRoot e memória limitada restringem compilação local. Aplicar menor privilégio e verificar artefatos. |
| ADR-009 | WorkManager quando aplicável | Agendamentos dependem das restrições do Android. Não garantir precisão de horário. |

Detalhes em [arquitetura](ARCHITECTURE.md), [segurança](SECURITY_MODEL.md) e [dependências](DEPENDENCIES.md).

## P01 — implementação inicial sujeita a validação

- ADR-010 — A identidade Crimson evolui a paleta do P00. Restringir texto atenuado e vermelho profundo a usos com contraste adequado.
- ADR-011 — AGP 8.11.1, Kotlin e Compose Compiler 2.2.21, SDK 36 e JDK 17 para manter a compatibilidade documentada.
- ADR-012 — Wrapper oficial verificado com distribuição estável Gradle 8.13. O arquivo de propriedades da árvore upstream apontava para RC e foi substituído por configuração própria.
- ADR-013 — Cinco módulos com responsabilidades atuais. Adiar módulos vazios e separar preferências do desenho.
- ADR-014 — DataStore Preferences local para três valores sem segredos.
- ADR-015 — Fluxo unidirecional via ViewModel e StateFlow para evitar estado duplicado em telas.
- ADR-016 — Canvas e vetores locais para limitar dependências e trabalho em segundo plano.
- ADR-017 — Perfis visuais independentes dos limites de captura. Redução de movimento prevalece.
- ADR-018 — Sem permissões declaradas no Manifest da aplicação. Conferir permissões resultantes no APK.
- ADR-019 — Workflows manuais de leitura, com artefatos debug temporários e sem cache compartilhado.
- ADR-020 — Catálogo visual separado das 54 funcionalidades. F055–F066 continuam propostas.
