# Regras do Sistema de Controle de Pagamentos

## Regras de Negócio
1. Cada obrigação (conta) deve ter:
   - Descrição
   - Valor
   - Data de vencimento
   - Status de pagamento
   - Categoria (ex: moradia, transporte, alimentação)
   - Prioridade

2. Regras de Pagamento:
   - Uma obrigação pode estar: PENDENTE, PAGA, ATRASADA ou CANCELADA
   - Uma obrigação não pode ser excluída se já estiver paga
   - O sistema deve alertar sobre vencimentos próximos
   - Deve ser possível parcelar uma obrigação

3. Regras de Usuário:
   - O usuário deve poder definir um orçamento mensal
   - O sistema deve mostrar um resumo dos gastos por categoria
   - O usuário deve poder gerar relatórios de pagamentos

4. Validações:
   - Valores não podem ser negativos
   - Data de vencimento não pode ser anterior à data atual
   - Toda obrigação deve ter uma categoria associada

## Requisitos Técnicos
1. Segurança:
   - Validação de dados de entrada
   - Tratamento adequado de exceções

2. Performance:
   - Consultas otimizadas
   - Cache quando apropriado

3. Usabilidade:
   - Interface intuitiva
   - Feedback claro para o usuário