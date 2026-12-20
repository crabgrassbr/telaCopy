# Arquitetura planejada do telaCopy

Android 10 ou superior (minSdk 29), compileSdk 36 e targetSdk 36 planejados. ABI exclusiva arm64-v8a. Aplicar as [decisões](DECISIONS.md) e o [modelo de segurança](SECURITY_MODEL.md). Nenhum módulo implementado no P00.

## Componentes e fluxo

- app compõe navegação e injeção de dependências. Kotlin, Jetpack Compose e Material 3 apresentam estado via Flow e StateFlow. Coroutines para trabalho assíncrono, sem bloquear a interface.
- core agrupa contratos comuns, segurança, rede, armazenamento e persistência Room. Separar interfaces testáveis dos adaptadores Android. Persistir estado suficiente para reconciliar interrupções.
- engine reúne HTTrack, integração nativa e captura dinâmica. Funcionalidades de painel, captura, projetos, análise, relatórios, terminal, automação, armazenamento, servidor local e configurações usam contratos explícitos. A API REST pertence às integrações. Introduzir módulos Gradle apenas com responsabilidades concretas.
- Fluxo previsto da captura estática segue validação de URLs e recursos, fila persistida, coordenação por Binder IPC, JNI no processo :engine, área privada de trabalho, verificação e sincronização com destino autorizado. Limitar atualizações de estado e tamanho das mensagens.

## Motor

Usar Android NDK e ndk-build com as [referências fixadas](DEPENDENCIES.md). Preservar quando aplicável proteção de branches ARM64, ARMv8.0 sem elevar instruções mínimas, alinhamento de 16 KB, mapeamento de prefixos para reprodutibilidade e tratamento de falhas nativas.

Auditar assinaturas, retornos, propriedade de memória e sincronização diretamente na revisão aprovada antes de integrar. Examinar hts_init, hts_create_opt, hts_main2, hts_free_opt, hts_get_stats_copy, hts_get_transfers, hts_setpause, hts_request_stop, hts_wait_stopped e hts_has_stopped. Verificar keep_resume em hts_request_stop sem presumir equivalência com force da JNI original.

Permitir uma sessão nativa ativa. Distinguir pausa temporária, retomada, cancelamento, interrupção recuperável, falha nativa e recuperação após encerramento do aplicativo. Após solicitar parada, confirmar término e ausência de threads e leitores antes de liberar opções. Reconciliar estado após morte do processo. Descartar sessão gravemente comprometida e exigir recuperação segura.

## Armazenamento e execução

Usar Storage Access Framework (SAF) para diretório padrão ou destino por projeto, subpastas, memória interna e cartão SD quando disponível. Persistir permissões URI quando suportado e permitir nova seleção após revogação. Nunca converter content:// diretamente em caminho POSIX. Avaliar custo de duplicação na movimentação e exportação. Consultar espaço quando possível e impor limites mesmo sem estimativa. Preservar origem até verificar destino.

Usar WorkManager quando apropriado para agendamentos. Para capturas longas e visíveis, avaliar serviços em primeiro plano conforme Android 10 até o alvo adotado. Respeitar restrições de segundo plano, notificações, rede, bateria e espaço. Não garantir horários exatos. Monitoramento deve respeitar intervalos, limites de requisições e políticas de acesso.

## Perfis iniciais

| Perfil | Conexões | Sessões nativas | Velocidade | Gráficos | Captura dinâmica |
|---|---:|---:|---|---|---|
| Econômico | 2 | 1 | 512 KB/s | 5 s | Manual |
| Equilibrado | 4 | 1 | 2 MB/s | 2 s | Sob demanda |
| Desempenho | 8 | 1 | Configurável | 1 s | Habilitável |

Valores de referência sujeitos a testes reais. Evitar ANR, vazamentos, threads abandonadas, leitura integral de arquivos grandes, logs e requisições ilimitados.

## Fundação P01

O [desenho atual](CRIMSON_INTERFACE.md) distribui apresentação, estado e persistência por cinco módulos. A integração futura do motor continua separada. Pacotes informativos em app serão extraídos quando houver lógica de domínio própria. Sem Room, WorkManager, JNI ou serviços Android próprios no P01.
