# Validação da fundação

Resultados do Build 03 em [estado do projeto](PROJECT_STATUS.md). Associar cada evidência ao SHA compilado, aparelho e versão do sistema.

## CI manual

Após autorizações de revisão, staging, commit e push, executar separadamente security, tests e build. Usar JDK Temurin 17, SDK 36, Build Tools 35.0.0 e Gradle 8.13. Conferir gradle/artifacts.sha256 antes do Wrapper. Manter cache isolado no runner efêmero. Revisar dependências e avisos, testes unitários, lint, compilação dos testes de interface, assinatura debug, permissões, lista de arquivos e SHA-256. Não confundir montagem do APK de testes com execução instrumentada. A tarefa connectedDebugAndroidTest requer dispositivo autorizado.

## Roteiro manual no Galaxy A12

1. Conferir SHA-256 do APK, instalar somente o debug revisado e registrar Android e orientação.
2. Abrir offline a frio. Conferir máscara do ícone, splash preta, marca e entrada sem espera artificial.
3. Visitar os cinco destinos e Sobre, navegar de volta e conferir que motor e terminal permanecem indisponíveis, sem progresso ou valores inventados.
4. Alternar quatro temas e três perfis. Ativar redução de movimento em Immersive. Encerrar e reabrir para confirmar persistência.
5. Testar rolagem, retrato, paisagem, fonte ampliada, gestos, três botões, TalkBack e foco. Verificar alvos de 48 dp, texto normal com contraste de 4,5:1 e ausência de recortes.
6. Registrar falhas e repetir após correção. Medir separadamente tempo a frio, quadros e PSS ocioso. Metas iniciais de até 3 s, 60 FPS e até 150 MB, sem crashes. Não inferir medições de percepção visual.

## Pendências após o Build 03

- UI-ISSUE-001, corte inferior em investigação. O Scaffold aplica safeDrawing externamente, zera os insets internos e entrega o espaço da barra inferior ao NavHost. Page usa rolagem vertical com margem interna de 16 dp. Sem evidência de controle inacessível, manter o layout. No A12 em retrato, testar com gestos e três botões, fonte padrão e ampliada. Rolar até o fim e tocar Sobre na Central e em Sistema, depois Voltar em Sobre. Registrar captura e configuração se houver sobreposição. Corrigir antes do encerramento se impedir interação.
- Ainda pendentes os três perfis e sua persistência, redução de movimento e persistência, ícone adaptativo, TalkBack, uso offline e estabilidade. Executar testes instrumentados em ambiente autorizado ou registrar a lacuna. Verificar as exclusões de dados de nuvem e migração, inclusive preferências, em ambiente de teste controlado.
- P03 poderá tratar o qualificador v26 redundante, o vetor compacto sem uso, o aviso monocromático da variante v26 (já existe uma variante v33) e ampliar os testes Compose. Nenhum aviso foi suprimido.
- P14 deverá consolidar benchmarks de tempo a frio, quadros e PSS, inventário final, avisos de terceiros e auditoria de distribuição. Revisar as 17 sugestões de atualização em manutenção controlada, antecipando correções de segurança se necessário.
