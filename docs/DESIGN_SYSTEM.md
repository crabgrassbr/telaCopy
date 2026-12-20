# Sistema visual Crimson

CrimsonTokens e Palette centralizam cores e formas Compose. O vetor do launcher e o tema da inicialização usam recursos XML para funcionar antes de Compose.

| Uso | Valor padrão |
|---|---|
| Fundo, superfície e elevação | #000000, #101012, #19191D |
| Destaque e vermelho profundo | #FF3030, #A6192E |
| Borda | #303036 |
| Texto principal, secundário e atenuado | #F5F5F5, #A1A1AA, #71717A |
| Sucesso, atenção, erro e informação | #22C55E, #EAB308, #EF4444, #38BDF8 |

Reservar atenuado e vermelho profundo para decoração. Usar texto secundário legível e preto em botões claros. Alvos de 48 dp ou maiores. Escala de 4, 8, 12, 16, 24 e 32 dp. Cards com raio de 16 dp. Space Grotesk para interface e JetBrains Mono para informações técnicas, ambas locais. Movimento em 0, 160 ou 240 ms para seleção e entrada da marca. HUD sem atualização automática.

## Catálogo

Presentes em código, sujeitos a testes Android — CrimsonTheme, CrimsonTokens, CrimsonScaffold, CrimsonCard, CrimsonButton, CrimsonNavigationBar, CrimsonStatusBar, CrimsonBentoGrid, CrimsonEmptyState, CrimsonErrorState e CrimsonHUD básico.

Planejados para P03 conforme uso — CrimsonTextField, CrimsonDialog, CrimsonBottomSheet, CrimsonCommandDock, CrimsonCommandPalette, CrimsonChart, CrimsonGauge e CrimsonSkeleton. Comandos novos exigem aprovação. P04 cuidará de CrimsonMiniHUD. P07 de CrimsonHeatmap, CrimsonGraph, CrimsonCodeViewer e CrimsonDiffViewer. P09 de CrimsonTerminal. P10 de CrimsonTimeline e CrimsonNotification. P12 de CrimsonTreemap.
