# Especificação oficial do telaCopy

**telaCopy — by @crabgrassbr** · com.crabgrassbr.telacopy · GNU GPL-3.0

Repositório público previsto em https://github.com/crabgrassbr/telaCopy, branch main. Distribuição pelo GitHub Releases. Orçamento adicional planejado de R$ 0. Interface e documentação em português brasileiro. Primeira versão alpha funcional prevista para v0.1.0-alpha.

Descrição oficial preservada no idioma original

> Advanced open-source website archiving and analysis suite for Android, powered by HTTrack. Developed by @crabgrassbr.

Produto independente para arquivar sites públicos ou expressamente autorizados, consultar conteúdo offline, analisar recursos e comparar versões. Reconhecer Xavier Roche e demais autores. Não se apresentar como versão oficial do HTTrack. Não prometer reprodução de backends, bancos, serviços remotos ou aplicações dinâmicas.

## Contrato de produto

- Android 10 ou superior (minSdk 29), compileSdk 36 e targetSdk 36 planejados, exclusivamente arm64-v8a. Usuário final sem necessidade de root ou Termux.
- O escopo congelado corresponde aos 54 itens da [matriz](FEATURE_MATRIX.md). Mudanças exigem autorização. Sem Telegram, pagamentos, assinaturas ou monetização nesta fase.
- Respeitar o [modelo de segurança](SECURITY_MODEL.md). Proibidos contorno de controles, phishing, coleta de credenciais e envio de dados sensíveis capturados.
- A [arquitetura](ARCHITECTURE.md) orienta a implementação futura. Os marcos e respectivos critérios constam no [roteiro](ROADMAP.md).

## Interface planejada

Estética Hacker / Red Team profissional, Material 3 com Dark AMOLED padrão. Nome e assinatura visíveis, ícones técnicos consistentes, navegação intuitiva, painel com progresso, estatísticas, gráficos e logs legíveis. Prever estados vazios, carregamento e erros, acessibilidade, telas pequenas e animações discretas adequadas ao Galaxy A12. Evitar efeitos pesados, imitação enganosa e marcas ou imagens sem licença.

| Uso | Cor |
|---|---|
| Fundo principal | #000000 |
| Fundo secundário | #080808 |
| Superfícies | #121212 |
| Cards | #171717 |
| Vermelho principal | #DC2626 |
| Destaque | #FF3030 |
| Texto principal | #F5F5F5 |
| Texto secundário | #A3A3A3 |
| Bordas | #262626 |
| Sucesso | #22C55E |
| Aviso | #EAB308 |
| Erro | #EF4444 |
