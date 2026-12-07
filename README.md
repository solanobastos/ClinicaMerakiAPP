# ClinicaMerakiAPP

Aplicativo Android desenvolvido para auxiliar terapeutas no acompanhamento e registro dos atendimentos realizados em uma clínica multidisciplinar.

O aplicativo funciona como um apoio ao profissional durante a rotina de atendimentos, permitindo consultar os pacientes do dia, registrar o status de cada sessão e lançar a evolução do atendimento.

## O que o app faz

- Exibe os atendimentos do dia.
- Permite alterar o status de cada atendimento entre:
  - Realizado
  - Falta
  - Cancelado
  - Pendente
- Permite lançar uma evolução para cada atendimento.
- Exibe os detalhes e a evolução registrada.
- Mostra um resumo dos atendimentos por status.
- Permite registrar uma foto opcional relacionada à sessão utilizando a câmera do dispositivo.
- Mantém a última aba utilizada por meio do DataStore.
- Armazena os atendimentos, status e evoluções localmente utilizando Room.
- Mantém os dados mesmo após o aplicativo ser fechado e aberto novamente.

## Telas

O aplicativo possui quatro telas principais:

### Home

Exibe os atendimentos do dia e permite alterar o status, lançar uma evolução e acessar os detalhes de cada atendimento.

### Resumo

Apresenta a quantidade de atendimentos realizados, faltas, cancelamentos e atendimentos pendentes.

### Evolução

Mostra os dados do atendimento, a evolução registrada e permite realizar um registro fotográfico opcional da sessão.

### Sobre

Apresenta informações sobre o aplicativo, seu objetivo, tecnologias utilizadas e autoria do projeto.

## Como rodar

1. Instale uma versão atual do Android Studio.

2. Clone este repositório:

```bash
git clone https://github.com/SEU-USUARIO/ClinicaMerakiAPP.git
```

3. Abra a pasta `ClinicaMerakiAPP` no Android Studio.

4. Aguarde a sincronização do Gradle.

5. Crie ou selecione um emulador Android.

6. Clique em **Run** para executar o aplicativo.

O aplicativo utiliza recursos locais e não exige uma API externa para seu funcionamento principal.

## Tecnologias utilizadas

- Kotlin
- Jetpack Compose
- Material 3
- Navigation Compose
- Room
- Flow
- Coroutines
- DataStore Preferences
- Activity Result API
- TakePicturePreview
- KSP

## Persistência de dados

O aplicativo utiliza duas formas de persistência:

- **DataStore:** utilizado para guardar preferências simples do usuário, como a última aba acessada.
- **Room:** utilizado para armazenar os atendimentos, seus status e as evoluções registradas.

## Câmera

O registro fotográfico é opcional.

A câmera é aberta utilizando `TakePicturePreview`, através do aplicativo de câmera do sistema. Por esse motivo, não é necessário declarar a permissão `CAMERA` no manifesto.

## Autor

Solano Prevosti Bastos

Programação para Dispositivos Móveis  
ULBRA — 2026/2
