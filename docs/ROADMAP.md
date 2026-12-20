# Roteiro do telaCopy

Marcos planejados. Exigir evidências reproduzíveis antes de declarar aceitação. Não gerar tags automaticamente. Consultar a [matriz](FEATURE_MATRIX.md) e o [estado atual](PROJECT_STATUS.md).

| Marco | Critério de aceitação proposto |
|---|---|
| v0.0.1-dev | Fundação documentada, estrutura necessária revisada e infraestrutura inicial verificada com resultados registrados. |
| v0.0.2-dev | Compilar HTTrack e dependências em CI, verificar origem, hashes, ABI arm64-v8a e alinhamento de 16 KB nos artefatos. |
| v0.0.3-dev | Capturar página autorizada via JNI e Binder em :engine e demonstrar controle de sessão e recuperação de falha. |
| v0.1.0-alpha | Instalar APK em dispositivo real e concluir captura básica pela interface em português brasileiro. |
| v0.2.0-alpha | Criar, reabrir e exportar projetos, verificar integridade e testar permissão revogada e disco cheio. |
| v0.3.0-alpha | Conferir inventário, comparação e indicadores do painel contra dados de teste conhecidos. |
| v0.4.0-alpha | Capturar DOM controlado, testar cancelamento, limites e separação de sessões. |
| v0.5.0-alpha | Servir projetos isolados offline via NanoHTTPD, verificar erros 404, fidelidade e relatórios PDF e JSON. |
| v0.6.0-alpha | Testar agendamento, monitoramento e notificações sob restrições, rejeitar comandos e chamadas de API indevidos. |
| v0.9.0-beta | Vincular testes das 54 funcionalidades aos resultados e registrar limitações e regressões. |
| v1.0.0 | Revalidar escopo e correções, concluir auditorias, verificar assinatura, fontes correspondentes e instalação do artefato final. |

## Sequência de prompts

- P00 — Prompt Master
- P01 — Foundation
- P02 — Native Engine
- P03 — UI System
- P04 — Capture Manager
- P05 — Project Manager
- P06 — Dynamic Engine
- P07 — Web Intelligence
- P08 — Report Center
- P09 — Remote Control
- P10 — Automation
- P11 — Security
- P12 — Storage Manager
- P13 — Local Server
- P14 — Release Engineering

A ordem identifica responsabilidades. Cada prompt exige análise de dependências antes de iniciar. P00 cobre apenas auditoria e documentação. P01 depende de nova instrução. A segurança acompanha todos os módulos desde a fundação, com revisão dedicada em P11. Projetos e capturas precisam de contratos mínimos de armazenamento antes de P12. O servidor depende de destinos verificados e a automação depende de controle de sessão. Registrar lacunas sem simular funcionalidades.
