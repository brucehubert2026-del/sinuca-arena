# SINUCA ARENA — Projeto Java completo

Projeto base de jogo de sinuca online com:
- Cadastro e login por e-mail/senha
- BCrypt para senhas
- Lobby
- Criação e entrada em salas
- Sala 1x1
- WebSocket/STOMP para sincronizar tacadas
- Mesa HTML5 Canvas
- Design responsivo
- H2 para desenvolvimento

## Requisitos
Java 17+ e Maven.

## Executar
mvn spring-boot:run

Acesse http://localhost:8080

## Hospedagem
Envie o projeto para um servidor que suporte Java 17+ e rode:
mvn clean package
java -jar target/sinuca-online-completo-1.0.0.jar

Para produção, recomenda-se PostgreSQL/MySQL, HTTPS, domínio e configuração de CORS/origens do WebSocket.

## Observação
Esta é uma base funcional completa de arquitetura. Para um jogo comercial, ainda é recomendável implementar servidor autoritativo de física, reconexão, matchmaking, ranking, anti-cheat, persistência das partidas e gerenciamento de salas.
