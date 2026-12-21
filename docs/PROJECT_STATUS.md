# Estado do telaCopy

P00 — preparação documental. Sem versão funcional ou tag local identificada. O marco v0.0.1-dev continua planejado. Das 54 funcionalidades, 54 planejadas e 0 implementadas. Nenhum build, teste de aplicativo ou validação em dispositivo ou CI nesta etapa.

## Auditoria inicial registrada antes da criação documental

Raiz e diretório atual em /root/projects/telaCopy-workspace/telaCopy. Branch main e referências locais origin/main e origin/HEAD no commit a16758a0cd425a8b0703a65f3e5215f010ea1865. Somente LICENSE e README.md versionados. Sem alterações em git status --short ou git diff --stat. AGENTS.md e docs/ ausentes inicialmente. README com nome e descrição oficiais. Cabeçalho da licença GNU GPL versão 3 conferido, sem comparação integral com fonte externa. Sem consulta ao GitHub.

Os dois clones existem em ../upstream/. HEAD de httrack-android em 1422c28104329cb30691dc9a0cce3785c9776878. Em app/src/main/jni/ os checkouts de httrack e coffeecatch coincidiram com as referências registradas no clone Android. Coucal em src/coucal de ambos os checkouts do motor estava na revisão aprovada. Ver [revisões completas](DEPENDENCIES.md) e [medições e ferramentas](DEVELOPMENT_ENVIRONMENT.md).

## Divergências e pontos de atenção

| ID | Observação inicial | Impacto e encaminhamento |
|---|---|---|
| D-001 | HTTrack independente em 6ae1984fcf7acdbee4fb5c9a31d21a9274b5b83e, diferente de 4c6c0f3cdeeb153e9743415e1a6aaeaa423abe21 | Médio. Preservar o clone e usar o submódulo aprovado como referência de leitura. |
| D-002 | git ls-tree da revisão fixada no clone independente retornou “fatal: not a tree object” | Médio. Causa indeterminada. Investigar futuramente sem atualizar o clone. |
| D-003 | Diretórios indicados pelo SDK existentes e adb disponível | Baixo. Instalação Android não validada. |
| D-004 | gradle, sdkmanager e ndk-build ausentes do PATH | Baixo no P00. Manter builds pesados remotos. |
| D-005 | Sandbox falhou com código 101 por exigência de Bubblewrap | Alto operacional. Aprovação individual fora do sandbox. |
| D-006 | Apenas 945 MiB de RAM disponíveis na medição | Médio. Evitar cargas locais pesadas. |

Nenhuma correção automática. A auditoria inicial incluiu inspeção local do Git, revisões, ferramentas, memória e disco. Os hashes de distribuição, segurança das dependências e APIs nativas permanecem sem validação independente.

## Encerramento documental

Conferir os dez arquivos, referências internas, 54 itens numerados com estado inicial, 15 prompts, identidade, parâmetros Android, revisões, segurança, limitações e preservação dos originais. Registrar os resultados efetivos no relatório de encerramento. A documentação não comprova implementação. Aguardar autorização do proprietário antes de P01 — Foundation. Commit e push dependem de autorizações próprias.

## P01 — Crimson Interface em desenvolvimento

O P00 foi publicado em 038b659. A fundação 0.0.1-dev possui fontes locais para cinco módulos, quatro temas, três perfis, redução de movimento, cinco destinos e preferências. Os três workflows são manuais. Até a Etapa D, houve inspeção estática de hashes, XML, TOML, YAML, scripts e matrizes. Não houve execução de Gradle, testes Android, lint, CI ou instalação no Galaxy A12. O motor continua não integrado. As 54 funcionalidades originais mantêm o estado histórico da matriz até validação e autorização de atualização.

Ver [interface](CRIMSON_INTERFACE.md), [sistema visual](DESIGN_SYSTEM.md), [catálogo](SCREEN_CATALOG.md), [matriz](VISUAL_COMPONENT_MATRIX.md) e [critérios](UI_ACCEPTANCE_CRITERIA.md). Próximo controle obrigatório antes de staging e commit. Cada operação remota depende de autorização individual.

## P01 — resultados da revisão b91a2dc e FIX 003 local

- [Build 03](https://github.com/crabgrassbr/telaCopy/actions/runs/50697167901) gerou o APK debug 0.0.1-dev, código 1, API mínima 29, alvo 36, 27.275.871 bytes. SHA-256 `149b13a83e89111cb0e6529d22dc52db2e5a75207c406d36f040bed23947ea2d`.
- [Testes](https://github.com/crabgrassbr/telaCopy/actions/runs/50698713006) confirmaram dois testes unitários aprovados, um de movimento e um de preferências. Testes instrumentados apenas compilados. Lint com zero erros e 21 avisos, incluindo 17 de versões, DataExtractionRules e três de recursos. [Segurança](https://github.com/crabgrassbr/telaCopy/actions/runs/50698740458) passou sem falha de resolução. Não houve varredura completa de vulnerabilidades.
- O proprietário confirmou no Galaxy A12 com Android 12 a instalação, inicialização e marca, cinco destinos, quatro temas, persistência do tema após reabertura, identidade Crimson, Sobre e créditos, estados indisponíveis, navegação em paisagem, Central em três colunas e rolagem da Central em paisagem.

### FIX 003 — ainda sem build ou validação no dispositivo

O Manifest mesclado extraído do APK do Build 03 exportava MainActivity e androidx.activity.ComponentActivity. O Manifest do AAR ui-test-manifest 1.8.3 declara a segunda Activity. O único teste de interface usa createAndroidComposeRule<MainActivity>(), que fornece a Activity real. Removida a inclusão exclusiva de debug e o alias correspondente. A classe base ComponentActivity continua necessária. Ver [orientação oficial](https://developer.android.com/develop/ui/compose/testing).

Mantido allowBackup=false com exclusões explícitas na nuvem e transferência entre dispositivos no Android 12 ou posterior. Conferir o Manifest mesclado do próximo APK, a ausência da Activity auxiliar e o comportamento de backup e transferência. Repetir lint, CI e validações afetadas antes de encerrar. Nenhum dos resultados de b91a2dc comprova o FIX 003.
