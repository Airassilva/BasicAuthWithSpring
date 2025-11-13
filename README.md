# Estudos sobre segurança
- OAuth 2.0 com google 
- Tipos de criprtografia 

# 🔐 OAuth 2.0 e OAuth 2.0 com Google (Spring)

## ⚙️ 1. OAuth 2.0

**O que é:**  
OAuth 2.0 é um protocolo padrão para **autenticação e autorização**.  
Ele permite que usuários concedam acesso limitado aos seus dados em um serviço (como um servidor ou API) **sem precisar compartilhar a senha**.

**Como funciona:**
1. O usuário tenta acessar um recurso protegido.
2. O servidor de autorização emite um **token de acesso**.
3. O cliente usa esse token para acessar os recursos em nome do usuário.

**Exemplo de uso:**  
APIs REST que exigem login com autenticação via token.

**Características:**
- 🔒 Usa *access tokens* em vez de credenciais diretas.
- 🧩 Permite controle granular de permissões (escopos).
- ⚙️ Amplamente suportado em aplicações web e mobile.

---

## 🌐 2. OAuth 2.0 com Google (Spring Boot)

**O que é:**  
É a implementação do OAuth 2.0 usando o **provedor do Google** como servidor de autenticação.  
O usuário faz login com sua conta Google, e o Spring Security cuida de todo o fluxo de autenticação.

**Como funciona no Spring:**
1. O usuário clica em “Login com Google”.
2. O Spring redireciona para o Google para autenticação.
3. Após o login, o Google retorna um token e informações do perfil.
4. O Spring cria uma sessão autenticada automaticamente.

**Características:**
- 🚀 Implementação simples com `spring-boot-starter-oauth2-client`.
- 🔐 O Spring gerencia tokens e dados do usuário.
- ✅ Ideal para login social rápido e seguro.

---

## 📘 Resumo Comparativo

| Tipo                     | Função Principal             | Autenticação Externa | Exemplo de Uso            |
|---------------------------|------------------------------|----------------------|---------------------------|
| **OAuth 2.0**             | Autenticação genérica via token | ❌ Não obrigatória   | APIs e microserviços      |
| **OAuth 2.0 com Google**  | Login social via Google        | ✅ Sim (Google)      | Login com conta Google    |


# 🔐 Tipos de Criptografia e Hash Utilizados

## 🧩 1. Criptografia Simétrica (AES)

**O que é:**  
A criptografia simétrica utiliza **a mesma chave** para **criptografar e descriptografar** os dados.  
É rápida e eficiente, ideal para proteger grandes volumes de informação.

**Exemplo:**
- **Algoritmo:** AES (Advanced Encryption Standard)
- **Uso:** sistemas que armazenam ou transmitem dados sensíveis internamente.

**Características:**
- 🔑 Uma única chave secreta.
- ⚡ Alta performance.
- 🚫 Necessário proteger bem a chave, pois quem a obtiver pode descriptografar os dados.

---

## 🔑 2. Criptografia Assimétrica (RSA)

**O que é:**  
A criptografia assimétrica usa **duas chaves diferentes**:
- **Chave pública:** usada para criptografar.
- **Chave privada:** usada para descriptografar.

**Exemplo:**
- **Algoritmo:** RSA (Rivest–Shamir–Adleman)
- **Uso:** autenticação, troca de chaves, certificados digitais.

**Características:**
- 🗝️ Par de chaves (pública/privada).
- 🛡️ Aumenta a segurança na troca de informações.
- 🐢 Mais lenta que a simétrica, usada geralmente para proteger pequenas mensagens ou chaves de sessão.

---

## 🔐 3. Hashing (BCrypt)

**O que é:**  
O hashing transforma um texto (como uma senha) em uma sequência **irreversível** de caracteres.  
Diferente da criptografia, **não é possível descriptografar** um hash.

**Exemplo:**
- **Algoritmo:** BCrypt
- **Uso:** armazenamento seguro de senhas em bancos de dados.

**Características:**
- 🔄 Sempre gera um hash diferente, mesmo para a mesma senha (usa *salt* aleatório).
- 🧱 Unidirecional — não há como obter o texto original.
- 🧠 Ideal para autenticação segura de usuários.

---

## 📘 Resumo Comparativo

| Tipo                | Pode ser revertido? | Chaves usadas         | Exemplo de uso              | Desempenho |
|---------------------|--------------------|------------------------|-----------------------------|-------------|
| **Simétrica (AES)** | ✅ Sim              | 1 (mesma chave)        | Criptografar dados locais   | ⚡ Rápido   |
| **Assimétrica (RSA)** | ✅ Sim            | 2 (pública/privada)    | Troca segura de chaves, API | 🐢 Lento    |
| **Hash (BCrypt)**   | 🚫 Não              | Nenhuma                | Armazenar senhas            | ⚡ Rápido (com custo ajustável) |
