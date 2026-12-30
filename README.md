# Café V60

Receitas e temporizador para café de filtro em V60, feito para telemóvel.

- `index.html`: a app toda (estilos, desenho, cafés, métodos e temporizador)
- `manifest.webmanifest`, `sw.js` e `icon-*.png`: permitem instalar no ecrã principal e usar sem internet

Os ajustes e notas ficam guardados só no telemóvel de cada pessoa.

## App Android

A pasta `android/` tem uma app pequena que abre o site em ecrã inteiro, mantém o ecrã ligado durante o café e funciona sem internet. Constrói-se com `android/build.sh chave.jks senha`.
