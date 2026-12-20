# Matriz visual do telaCopy

V identifica apresentação, E estende o escopo atual e N identifica proposta. Referências numéricas apontam para F001–F054 ou propostas provisórias. Os grupos A, B, C e D ocupam respectivamente 001–010, 011–023, 024–039 e 040–057. Impactos são estimativas e limites de projeto. Em desenvolvimento indica código sem validação Android. São 23 V, 22 E e 12 N.

| ID | Nome | Classe | F | Prompt | Descrição | Dependência | Aceitação | Desempenho | Segurança | Estado |
|---|---|---|---|---|---|---|---|---|---|---|
| UI-001 | Bento Grid | V | 041 | 01 | Distribuir cards | Grade | Refluir com fonte ampliada | Limitar composição | Só dados reais | Em desenvolvimento |
| UI-002 | Indicadores HUD | V | 041 | 01/04 | Sinalizar estado | Canvas | Distinguir motor ausente | Traços limitados | Sem progresso falso | Em desenvolvimento |
| UI-003 | Barra de navegação flutuante | V | — | 01 | Trocar destinos | Navigation | Visitar cinco áreas | Preservar estado | Sem links externos | Em desenvolvimento |
| UI-004 | Logo animado | V | — | 01 | Apresentar marca | Vetor | Entrada única | Escala breve | Respeitar movimento reduzido | Em desenvolvimento |
| UI-005 | Tipografia personalizada | V | 039 | 01 | Diferenciar títulos e dados | Fontes locais | Renderizar acentos | Dois arquivos | Conferir OFL | Em desenvolvimento |
| UI-006 | Gráficos personalizados | V | 041 | 03 | Exibir séries | Canvas | Escala legível | Limitar amostras | Ocultar dados privados | Planejado |
| UI-007 | Mapa interativo de conexões | E | 013/019 | 07 | Explorar links | Inventário | Selecionar nó | Limitar nós | Não acessar URLs | Planejado |
| UI-008 | Terminal estilizado | V | 029 | 01/09 | Apresentar console | Mono | Indicar indisponibilidade | Texto estático | Sem shell | Em desenvolvimento |
| UI-009 | Microanimações | V | — | 01 | Comunicar seleção | Compose | Cessar após transição | Até 240 ms | Sem flashes | Em desenvolvimento |
| UI-010 | Neon vermelho controlado | V | 039 | 01 | Destacar HUD | Gradiente | Desligar em Eco | Sem blur | Preservar contraste | Em desenvolvimento |
| UI-011 | Command Palette | N | 055 | 03 | Localizar ações | Registro | Invocar ação permitida | Filtrar localmente | Lista permitida | Proposto |
| UI-012 | Quick Actions | E | 001–006 | 01/04 | Atalhos da Central | Rotas | Abrir aparência e Sobre | Sem tarefas contínuas | Sem captura falsa | Em desenvolvimento |
| UI-013 | Focus Mode | V | — | 03 | Reduzir distrações | Layout | Restaurar controles | Menos elementos | Manter alertas | Planejado |
| UI-014 | Live Telemetry | E | 041/046 | 04 | Exibir consumo | Motor | Refletir medições | Amostragem limitada | Sanitizar | Planejado |
| UI-015 | Timeline | E | 018/032 | 10 | Ordenar eventos | Histórico | Ordem cronológica | Paginar | Retenção limitada | Planejado |
| UI-016 | Project Covers | E | 026/027 | 05 | Identificar projetos | Projetos | Exibir capa correta | Miniaturas | Sem carregamento remoto | Planejado |
| UI-017 | Status Bar | V | 041 | 01 | Exibir perfil e tema | Preferências | Atualizar após seleção | Recomposição local | Sem segredos | Em desenvolvimento |
| UI-018 | Skeleton Loading | V | — | 03 | Sinalizar leitura | Estado | Somente durante leitura | Sem loop contínuo | Sem conteúdo antigo | Planejado |
| UI-019 | Dynamic HUD | E | 041 | 04 | Adaptar indicadores | Motor | Atualizar por estado | Limitar frequência | Sem URLs privadas | Planejado |
| UI-020 | Fullscreen Console | V | 029 | 09 | Ampliar console | Terminal | Voltar sem perda | Paginar | Sem privilégios | Planejado |
| UI-021 | Adaptive Layout | V | — | 01 | Adaptar largura | Restrições | Girar sem corte | Grade pequena | Controles acessíveis | Em desenvolvimento |
| UI-022 | Reduced Motion | V | — | 01 | Suprimir decoração | DataStore | Prevalecer sobre Immersive | Sem animação decorativa | Evitar flashes | Em desenvolvimento |
| UI-023 | Privacy Mode | N | 056 | 11 | Ocultar detalhes | Política visual | Mascarar campos | Custo baixo | Não é criptografia | Proposto |
| UI-024 | Workspace Switcher | E | 026/027 | 05 | Trocar projetos | Projetos | Manter seleção | Carga sob demanda | Isolar projetos | Planejado |
| UI-025 | Mini HUD | V | 041 | 04 | Resumir estado | Motor | Mostrar estado atual | Compacto | Sem sobreposição externa | Planejado |
| UI-026 | Notification Center | E | 033 | 10 | Agrupar avisos | Eventos | Abrir evento existente | Paginar | Sanitizar | Planejado |
| UI-027 | File Explorer | E | 012/017/028 | 12 | Navegar arquivos | SAF | Respeitar raiz | Paginar | Bloquear traversal | Planejado |
| UI-028 | Code Editor UI | V | 012 | 07 | Ler código | Arquivo | Somente leitura | Limite de bytes | Nunca executar scripts | Planejado |
| UI-029 | Diff Viewer | E | 018 | 07 | Comparar revisões | Versões | Destacar alterações | Limitar memória | Escapar conteúdo | Planejado |
| UI-030 | Command History | N | 057 | 09 | Persistir comandos | Terminal | Excluir histórico | Limitar retenção | Remover segredos | Proposto |
| UI-031 | Dashboard Customizer | N | 058 | 03 | Reordenar cards | Preferências | Restaurar ordem | Persistir só mudanças | Validar IDs | Proposto |
| UI-032 | Accent Customizer | E | 039 | 03 | Selecionar destaque | Tokens | Manter contraste | Paleta limitada | Validar cor | Planejado |
| UI-033 | Onboarding | V | — | 03 | Orientar uso | Navegação | Permitir pular | Sem rede | Sem coleta | Planejado |
| UI-034 | Empty States | V | — | 01 | Explicar lacunas | Estado | Exibir motivo | Estático | Sem registros fictícios | Em desenvolvimento |
| UI-035 | Project Health | E | 016/052/053 | 07 | Resumir integridade | Análise | Indicar falhas reais | Cálculo incremental | Sem falsa garantia | Planejado |
| UI-036 | Error Inspector | E | 016/047 | 07 | Detalhar falhas | Logs | Identificar causa | Limitar logs | Sanitizar | Planejado |
| UI-037 | Live HTTP Inspector | E | 014/045 | 07/13 | Examinar HTTP próprio | Cabeçalhos | Ocultar autenticação | Buffer limitado | Excluir cookies, tokens e parâmetros sensíveis, sem interceptação global | Planejado |
| UI-038 | Contextual Actions | E | — | 03 | Mostrar ações válidas | Seleção | Atualizar por contexto | Filtrar local | Revalidar autorização | Planejado |
| UI-039 | Session Summary | E | 017/020 | 04 | Consolidar sessão | Motor | Conferir totais | Agregar incrementalmente | Omitir segredos | Planejado |
| UI-040 | Command Dock | N | 059 | 03 | Fixar ações | Registro | Persistir atalhos | Lista curta | Sem comandos arbitrários | Proposto |
| UI-041 | Gesture Navigation | V | — | 03 | Atalhos por gesto | Navegação | Oferecer botão equivalente | Sem sondagem | Evitar acionamento acidental | Planejado |
| UI-042 | Project Pinning | E | 026 | 05 | Fixar projetos | Favoritos | Persistir ordem | Índice pequeno | Validar projeto | Planejado |
| UI-043 | Capture Presets | N | 060 | 04 | Reutilizar parâmetros | Motor | Aplicar limites válidos | Configuração leve | Validar argumentos | Proposto |
| UI-044 | Quick Capture | E | 001–003 | 04 | Iniciar fluxo curto | Captura | Validar destino | Respeitar limites | Exigir escopo autorizado | Planejado |
| UI-045 | Smart Search | N | 061 | 05 | Pesquisar localmente | Índice | Encontrar dados autorizados | Limitar índice | Excluir segredos | Proposto |
| UI-046 | Resource Heatmap | E | 017/041 | 07 | Distribuir consumo | Inventário | Comparar volumes | Agrupar recursos | Sem URLs privadas | Planejado |
| UI-047 | Storage Treemap | E | 017/037 | 12 | Representar espaço | SAF | Conferir totais | Limitar profundidade | Respeitar permissões | Planejado |
| UI-048 | Technology Cards | V | 011 | 07 | Exibir tecnologias | Inventário | Mostrar evidências | Lista lazy | Não executar código | Planejado |
| UI-049 | TLS Inspector UI | V | 015 | 07 | Apresentar certificado | TLS | Mostrar validade real | Sob demanda | Nível 2 e validação de host | Planejado |
| UI-050 | Dependency Graph | E | 013/019/048 | 07 | Relacionar recursos | Grafo | Identificar dependências | Limitar arestas | Sem conexão automática | Planejado |
| UI-051 | Report Preview | E | 020/022 | 08 | Pré-visualizar relatório | Relatório | Corresponder à exportação | Paginar | Sanitizar | Planejado |
| UI-052 | Capture Replay | N | 062 | 04 | Rever eventos locais | Histórico | Reproduzir offline | Fluxo limitado | Nunca repetir requisições | Proposto |
| UI-053 | System Diagnostics | N | 063 | 14 | Exibir diagnóstico | Medições | Identificar origem | Coleta sob demanda | Sem identificadores privados | Proposto |
| UI-054 | Developer Mode | N | 064 | 11/14 | Exibir controles técnicos | Políticas | Manter restrições | Sem monitoramento permanente | Sem elevação de privilégios | Proposto |
| UI-055 | Interface Density | V | 039 | 03 | Ajustar espaçamento | Tokens | Manter toque de 48 dp | Recompor ao mudar | Preservar acessibilidade | Planejado |
| UI-056 | Theme Import/Export | N | 065 | 03 | Transferir tema | Esquema | Rejeitar formato inválido | Limitar tamanho | Declarativo sem execução | Proposto |
| UI-057 | Custom App Icons | N | 066 | 03 | Trocar ícone | Launcher | Restaurar padrão | Vetores locais | Evitar perda do acesso | Proposto |

## Ampliação separada do escopo oficial

As 54 funcionalidades de [FEATURE_MATRIX.md](FEATURE_MATRIX.md) permanecem inalteradas. As 12 propostas abaixo dependem de aprovação formal. O total potencial de 66 não foi adotado.

- F055 — Command Palette
- F056 — Privacy Mode
- F057 — Histórico persistente de comandos
- F058 — Dashboard Customizer
- F059 — Command Dock configurável
- F060 — Presets personalizados de captura
- F061 — Pesquisa global indexada
- F062 — Capture Replay
- F063 — System Diagnostics
- F064 — Developer Mode
- F065 — Theme Import/Export
- F066 — Custom App Icons

Compartilhar ações validadas entre F055 e F059. Separar F057 da execução do terminal, F058 da aparência e F060 dos perfis de consumo. F061 e F063 devem aproveitar dados locais sanitizados. F065 e F066 complementam F039 sem autorizar importação de código.
