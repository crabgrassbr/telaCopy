# Validação da fundação

Nenhum resultado Android registrado ainda. Associar cada evidência ao SHA compilado, aparelho e versão do sistema.

## CI manual

Após autorizações de revisão, staging, commit e push, executar separadamente security, tests e build. Usar JDK Temurin 17, SDK 36, Build Tools 35.0.0 e Gradle 8.13. Conferir gradle/artifacts.sha256 antes do Wrapper. Manter cache isolado no runner efêmero. Revisar dependências e avisos, testes unitários, lint, compilação dos testes de interface, assinatura debug, permissões, lista de arquivos e SHA-256. Não confundir montagem do APK de testes com execução instrumentada. A tarefa connectedDebugAndroidTest requer dispositivo autorizado.

## Roteiro manual no Galaxy A12

1. Conferir SHA-256 do APK, instalar somente o debug revisado e registrar Android e orientação.
2. Abrir offline a frio. Conferir máscara do ícone, splash preta, marca e entrada sem espera artificial.
3. Visitar os cinco destinos e Sobre, navegar de volta e conferir que motor e terminal permanecem indisponíveis, sem progresso ou valores inventados.
4. Alternar quatro temas e três perfis. Ativar redução de movimento em Immersive. Encerrar e reabrir para confirmar persistência.
5. Testar rolagem, retrato, paisagem, fonte ampliada, gestos, três botões, TalkBack e foco. Verificar alvos de 48 dp, texto normal com contraste de 4,5:1 e ausência de recortes.
6. Registrar falhas e repetir após correção. Medir separadamente tempo a frio, quadros e PSS ocioso. Metas iniciais de até 3 s, 60 FPS e até 150 MB, sem crashes. Não inferir medições de percepção visual.
