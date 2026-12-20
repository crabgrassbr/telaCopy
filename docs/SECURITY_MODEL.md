# Modelo de segurança do telaCopy

Requisitos planejados desde a fundação. Proteger arquivos, permissões, segredos, recursos do dispositivo e privacidade. Tratar URLs, respostas, arquivos importados, páginas arquivadas e clientes locais como não confiáveis. Aplicar menor privilégio. O processo :engine compartilha o UID do aplicativo. Localhost também não garante isolamento completo.

## Rede e TLS

- Capturar apenas sites públicos ou expressamente autorizados. Validar esquema, URL, resolução, destino e cada redirecionamento antes de conectar. Restringir acesso a serviços locais e redes não autorizadas. Limitar profundidade, tráfego, tempo e conexões. Respeitar bloqueios e limites. Proibido contornar autenticação, CAPTCHA, antifraude ou controles de acesso.
- TLS Security Level 2 por padrão. Não herdar automaticamente -DOPENSSL_TLS_SECURITY_LEVEL=1. Validar separadamente cadeia, validade e nome do host. Nunca aceitar indiscriminadamente certificados inválidos.
- Modo legado desligado por padrão, com aviso e confirmação explícita por contexto autorizado. Manter validação de certificados, evitar alteração global permanente e registrar uso sem segredos.

## Arquivos e recuperação

Rejeitar travessia de diretórios (Path Traversal), Zip Slip, caminhos absolutos indevidos, links simbólicos que escapem do destino e arquivos com expansão excessiva. Validar caminhos normalizados dentro da raiz autorizada e limitar volume e quantidade durante extração. Tratar arquivos suspeitos sem prometer antivírus infalível. Evitar MANAGE_EXTERNAL_STORAGE por padrão.

Verificar espaço antes de capturar, tratar disco cheio e revogação de acesso. Registrar operações interrompidas e impedir que cópias parciais substituam dados válidos. Verificar integridade da exportação antes de remover a cópia de trabalho. Exigir confirmação para exclusões.

## WebView e conteúdo offline

Isolar dados por projeto e limpar sessões. Limitar tempo, memória e recursos, permitir cancelamento, tratar falhas, capturar DOM quando aplicável e registrar dependências ausentes ou externas sem segredos. Não expor pontes JavaScript privilegiadas, liberar arquivos locais indiscriminadamente, ignorar erros SSL ou importar cookies de outros aplicativos. Não prometer funcionamento integral de SPAs.

Proibir phishing, coleta de credenciais e encaminhamento de formulários para coleta de dados. Não capturar tokens ou dados pessoais sem necessidade e autorização. Não enviar capturas a servidores externos nem publicar dados de usuários no GitHub. Sem telemetria obrigatória. Sanitizar e limitar logs, inclusive URLs e cabeçalhos sensíveis.

## Servidor, administração e terminal

- NanoHTTPD de visualização sob demanda em 127.0.0.1, porta inicial 8080 configurável. Sem exposição Wi-Fi por padrão. Encerramento manual ou por inatividade. Servir arquivos locais sem internet, com catálogo explícito, MIME correto, estatísticas, logs, detecção de 404 e dependências externas, integridade e relatório de fidelidade. Compatibilidade SPA quando viável.
- Separar origens dos projetos, preferencialmente por portas distintas. Caminhos no mesmo esquema, host e porta compartilham origem. Validar Host contra DNS rebinding. Limitar requisições. Negar listagem indevida, arquivos privados, links indevidos e execução de backends PHP, CGI, Python ou Node.js. No navegador padrão, a execução de JavaScript depende das políticas dele.
- API REST administrativa separada em loopback com autenticação obrigatória, token aleatório seguro, armazenamento protegido e rotação. Validar entradas, aplicar política explícita de origem, rejeitar chamadas de páginas arquivadas e limitar requisições. Não registrar segredos.
- Terminal limitado a comandos e argumentos HTTrack permitidos. Validar caminhos dentro dos diretórios autorizados. Sem shell irrestrito, concatenação de comandos ou execução arbitrária.

## Testes negativos previstos

Usar apenas dados de teste, sites próprios ou ambientes expressamente autorizados. Cobrir certificados expirados, host incompatível, cadeias inválidas, TLS incompatível, redirecionamentos proibidos, arquivos maliciosos, acesso entre projetos, Host inesperado, chamadas sem autenticação, injeção de comandos, esgotamento de recursos e recuperação de falhas. Registrar evidências antes de declarar controles validados.
