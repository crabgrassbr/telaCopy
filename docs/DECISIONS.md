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
