# Settings App - Jetpack Compose

Este é um projeto de estudo focado na implementação de uma tela de configurações utilizando **Jetpack Compose**, seguindo boas práticas de UI reativa e modularização.

## 📸 Screenshot

![Settings Screen Screenshot](app/src/main/res/drawable/screenshot.png)

## 🚀 Tecnologias e Conceitos Utilizados
- **Jetpack Compose**: UI declarativa e moderna.
- **Scaffold**: Estrutura base da tela com suporte a componentes de layout.
- **State Management**: Uso de `remember`, `mutableStateOf` e `mutableFloatStateOf` para garantir a reatividade da interface.
- **Material Design 3**: Implementação de componentes como `Slider`, `Switch`, `Checkbox`, `RadioButton` e `AlertDialog`.
- **Modularização**: Funções `@Composable` independentes e organizadas para facilitar a manutenção e o aprendizado.
- **Recursos Externos**: Localização e gerenciamento de strings via `strings.xml`.
- **Clean Code**: Código comentado e estruturado de forma profissional.

## 🛠️ Como rodar
1. Clone o repositório: `git clone https://github.com/ictydiego/settings.git`
2. Abra o projeto no **Android Studio Ladybug** ou superior.
3. Sincronize o Gradle e execute no seu dispositivo ou emulador.

## 📁 Estrutura de Arquivos Relevantes
- `MainActivity.kt`: Contém a lógica de estado e a composição da tela.
- `strings.xml`: Centralização de todos os textos do aplicativo.
- `drawable/screenshot.png`: Demonstração visual da tela finalizada.
