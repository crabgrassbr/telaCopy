# telaCopy — by @crabgrassbr

Guia permanente para o Codex. Trabalhe em português brasileiro, de forma incremental, com segurança e integridade. A identidade é independente do HTTrack. Não amplie nem reduza as 54 funcionalidades sem autorização.

## Antes de agir

1. Leia este guia, [estado](docs/PROJECT_STATUS.md), [especificação](docs/PROJECT_SPEC.md), [roteiro](docs/ROADMAP.md) e documentos pertinentes. Confira raiz, branch, versão e `git --no-optional-locks status --short --branch`. Preserve mudanças do proprietário.
2. Consulte [ambiente](docs/DEVELOPMENT_ENVIRONMENT.md), [arquitetura](docs/ARCHITECTURE.md), [decisões](docs/DECISIONS.md), [dependências](docs/DEPENDENCIES.md), [segurança](docs/SECURITY_MODEL.md) e [matriz](docs/FEATURE_MATRIX.md).
3. Identifique riscos, dependências e lacunas. Apresente plano resumido antes do módulo. Proponha a menor solução para dependências ausentes. Aguarde autorizações exigidas. Não antecipe prompts futuros.

## Supervisão obrigatória

- O sandbox falha no PRoot. Estas regras orientam a operação e não fornecem isolamento. Explique cada comando sensível e solicite aprovação individual para cada operação fora do sandbox. Nunca desative proteções, use `dangerously-bypass-approvals-and-sandbox` ou altere configurações globais do Codex sem autorização. O modo de desativação das proteções é sempre proibido. Se houver dúvida sobre segurança, pare e consulte o proprietário.
- Restrinja escritas ao projeto autorizado em ~/projects/telaCopy-workspace/telaCopy/. Nunca acesse arquivos pessoais alheios, ~/.codex/auth.json, credenciais do GitHub CLI ou chaves SSH privadas. Nunca leia nem imprima tokens de autenticação. Não transmita arquivos a serviços não autorizados. Não inclua segredos, dados pessoais ou capturas no repositório.
- Os dois clones em ../upstream/ são somente leitura. Não modifique, copie em massa, faça pull, checkout, reset ou atualize submódulos. Qualquer exceção exige autorização explícita prévia. Registre origem, licença e revisão de cada componente necessário.
- Não execute comandos destrutivos indiscriminados nem scripts remotos por pipeline. Exija autorização explícita para instalar qualquer dependência, inclusive Gradle, SDK e NDK. Builds Android pesados somente no GitHub Actions. Não use serviços pagos sem autorização.
- Nunca altere a visibilidade. Alterações administrativas, commits, pushes e releases exigem autorização explícita para cada ação. Não crie secrets automaticamente. Não crie tags ou versões para simular progresso.
- P00 é exclusivamente documental. Preserve README.md e LICENSE. Sem implementação, workflows, binários, temporários, instalações, builds, commits ou pushes. Aguarde o próximo prompt.

## Execução e encerramento

Implemente incrementalmente apenas o módulo autorizado. Aplique segurança desde a fundação, preserve compatibilidade, teste casos positivos e negativos autorizados, corrija falhas e atualize documentação e decisões. Não use módulos vazios, código fictício ou simulações silenciosas em produção. Não suprima erros nem remova testes para obter sucesso. Não invente versões, logs, testes, benchmarks ou builds.

Separe PLANEJADO, EM DESENVOLVIMENTO, IMPLEMENTADO, TESTADO LOCALMENTE, VALIDADO NO GITHUB ACTIONS, VALIDADO NO DISPOSITIVO REAL e BLOQUEADO. Registre evidências e limitações. Código escrito sozinho não comprova funcionamento.

Informe arquivos criados e modificados, dependências, testes e resultados reais, testes omitidos e motivos, riscos, funcionalidades afetadas, `git diff --stat` e `git status --short`. Confira também arquivos não rastreados. Aguarde autorizações distintas para commit e push e o próximo prompt.
