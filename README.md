# Procuder

Consumer 1 (mesmo do módulo 3)
https://github.com/servicos-spring/modulo3/

Consumer 2
https://github.com/servicos-spring/modulo4.2


## config

KafkaTopicConfig → responsável por configurar os tópicos utilizados pelo produtor, garantindo que eles sejam criados com as partições e replicações desejadas quando a aplicação inicia.

## entity

Person → classe que representa o modelo de dados enviado pelo produtor.
É o objeto que será serializado e enviado para o tópico Kafka.

## event

EventProducer → classe responsável por publicar eventos no Kafka.
Ela recebe o objeto Person, transforma em mensagem e envia para o tópico configurado.

<img width="1899" height="1015" alt="image" src="https://github.com/user-attachments/assets/f4ff6342-7a4d-437e-b6d5-26484615bacf" />
