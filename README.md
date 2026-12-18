# StockMaster CLI

Aplicação de consola em Java para gestão de categorias, produtos, stock e vendas. Projecto de aprendizagem de POO, colecções e BigDecimal.

## Requisitos
JDK 17 ou superior. Sem dependências externas.

## Executar no Windows (PowerShell)
```powershell
$fontes = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $fontes
java -cp out stockmaster.Main
```

## Linux/macOS
```sh
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out stockmaster.Main
```

Também podes abrir a pasta num IDE, marcar `src` como pasta de código-fonte e executar `stockmaster.Main`.

## Experimentar
Regista a categoria Informática, depois um Teclado por 19,99 EUR com stock 10. Vende 3 unidades. O resumo deverá indicar receita de 59,97 EUR e stock avaliado em 139,93 EUR.

## Limitações
Dados em memória; sem persistência, autenticação, impostos ou tratamento avançado de erros. O valor de stock usa o preço de venda, não o custo de aquisição. O resumo é receita bruta, não lucro. Projecto didáctico; adapta e compreende o código antes de o apresentar no portefólio.
