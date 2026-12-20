# telaCopy — Crimson Interface

Fundação 0.0.1-dev em desenvolvimento, by @crabgrassbr. A Crimson evolui a paleta inicial do P00 sem alterar as funcionalidades aprovadas. O símbolo Archive combina hexágono e três camadas. O launcher e a inicialização compartilham o vetor sobre preto. Há recursos monocromático e compacto. Variações futuras Crimson, Graphite, Ghost, Terminal, Ember e Stealth dependem da avaliação do launcher.

A Central organiza estado, motor, cards e atalhos. Workspace, Análise e Console explicam integrações ausentes. Sistema concentra aparência e Sobre. A barra flutuante marca a seleção com traço e cor. Em largura compacta os ícones têm nomes acessíveis. A tela Sobre usa retorno próprio e do sistema.

Crimson AMOLED é o padrão preto com vermelho. Crimson Graphite usa superfícies grafite, Ghost Protocol usa cinzas e Terminal Classic usa verde e monoespaçada. Eco mantém o logo estático sem brilho, Balanced é o padrão com entrada discreta e Immersive aumenta traços e luz. Reduzir movimentos prevalece. As metas futuras de 5, 2 e 1 segundo não ativam coleta periódica. Perfis de captura continuam separados.

## Organização

app conecta Activity, ViewModel, navegação e telas informativas. core:preferences mantém uma instância de DataStore e publica Flow. O ViewModel expõe StateFlow e trata falhas de E/S. core:designsystem compartilha aparência entre features:dashboard e features:settings. Nenhum módulo nativo, servidor ou banco de projetos nesta fase. Aplicar os controles do [modelo de segurança](SECURITY_MODEL.md). Ver [matriz](VISUAL_COMPONENT_MATRIX.md).
