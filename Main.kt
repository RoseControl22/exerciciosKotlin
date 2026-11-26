fun algoritmo1() {
    println("1. Pegar frigideira, ovo, óleo e sal")
    println("2. Colocar óleo na frigideira")
    println("3. Acender o fogo")
    println("4. Colocar a frigideira no fogo")
    println("5. Esperar o óleo esquentar")
    println("6. Colocar o ovo")
    println("7. Retirar quando pronto")
}

fun algoritmo2() {
    println("1. Pegar o chiclete")
    println("2. Retirar o papel")
    println("3. Mastigar")
    println("4. Jogar o papel no lixo")
}

fun algoritmo3(lampadaForaDeAlcance: Boolean, lampadaQuente: Boolean) {
    if (lampadaForaDeAlcance) {
        println("Pegar a escada")
    }
    println("Pegar a lâmpada")
    if (lampadaQuente) {
        println("Pegar pano")
    }
    println("Tirar lâmpada queimada")
    println("Colocar lâmpada boa")
}

fun algoritmo4(fizerSol: Boolean) {
    println("Vejo a previsão do tempo")
    if (fizerSol) {
        println("Vou à praia")
    } else {
        println("Vou estudar")
    }
    println("Almoçar")
    println("Ver televisão")
    println("Dormir")
}

fun algoritmo5(roupaBranca: Boolean, tiverBatedeira: Boolean) {
    println("Pegar os ingredientes")
    if (roupaBranca) println("Colocar avental")
    if (tiverBatedeira) {
        println("Bater os ingredientes na batedeira")
    } else {
        println("Bater os ingredientes à mão")
    }
    println("Colocar a massa na forma")
    println("Colocar a forma no forno")
    println("Aguardar o tempo necessário")
    println("Retirar o bolo")
}

fun algoritmo6(quantidadeBatatas: Int) {
    println("Pegar faca, bacia e batatas")
    println("Colocar água na bacia")
    var batatas = quantidadeBatatas
    while (batatas > 0) {
        println("Descascando batata ($batatas restantes)")
        batatas--
    }
}

fun algoritmo7(questoesEmBranco: Int, tempoRestante: Boolean, sabeQuestao: (Int) -> Boolean) {
    println("Ler a prova")
    println("Pegar a caneta")
    var q = 1
    while (q <= questoesEmBranco && tempoRestante) {
        if (sabeQuestao(q)) {
            println("Resolvendo questão $q")
        } else {
            println("Pular para outra questão")
        }
        q++
    }
    println("Entregar a prova")
}

fun algoritmo8() {
    println("1. Escolher a palavra")
    println("2. Montar o diagrama do jogo")
    println("3. Enquanto houver lacunas e corpo incompleto: tentar letras")
}

fun algoritmo9() {
    println("Estratégia de jogo da velha: centro -> defesa -> cantos")
}

fun algoritmo10() {
    println("1. Levar a cabra")
    println("2. Voltar sozinho")
    println("3. Levar o leão")
    println("4. Voltar com a cabra")
    println("5. Levar a grama")
    println("6. Voltar sozinho")
    println("7. Levar a cabra")
}

fun algoritmo11() { println("Aprendendo Algoritmo!!!") }

fun algoritmo12() { print("Aprendendo Algoritmo !!!"); print("Com Anita e Guto") }

fun algoritmo13() { print("Aprendendo Algoritmo!!!\nCom Anita e Guto") }

fun algoritmo14() { println("Aprendendo Algoritmo !!!"); print("Com Anita e Guto") }

fun algoritmo15() { println("Aprendendo Algoritmo \n Com Anita e Guto\n\n E implementando no UAL\n Fica muito mais fácil!! ") }

fun algoritmo16() {
    val x = 10
    println(x)
}

fun algoritmo17() {
    val x = 10
    println("Valor de X = $x")
}

fun algoritmo18() {
    val x = 10
    println("Valor de x = ${x + 1}")
}

fun algoritmo19() {
    println("Demonstração de funções matemáticas com Kotlin Math")
    println("raiz: ${sqrt(64.0)}")
    println("absoluto: ${abs(-8)}")
    println("seno 45°: ${sin(45.0 * PI / 180.0)}")
}

fun algoritmo20() {
    print("Digite palavra 1: ")
    val c = readLine() ?: ""
    print("Digite palavra 2: ")
    val c1 = readLine() ?: ""
    println("Tamanho: ${c.length}")
    println("Concatenando: $c$c1")
    println("Primeiro caractere: ${c.firstOrNull()}")
    println("Último caractere: ${c.lastOrNull()}")
}

fun algoritmo21() {
    println("Testando hierarquia de operações:")
    println("12 + 5/2 = ${12 + 5 / 2.0}")
    println("(12 + 5)/2 = ${(12 + 5) / 2.0}")
}

fun algoritmo22() {
    println("20 / 4 % 2 = ${(20 / 4) % 2}")
}

fun algoritmo23() {
    print("Digite número de três casas: ")
    val a = readLine()!!.toInt()
    val d = (a % 100) / 10
    println("Algarismo da casa das dezenas: $d")
}

fun algoritmo24() {
    print("Digite número de três casas: ")
    val a = readLine()!!.toInt()
    val d = (a / 10) % 10
    println("Algarismo da casa das dezenas: $d")
}

fun algoritmo25() {
    print("Digite data no formato ddmmaa: ")
    val data = readLine()!!.toInt()
    val dia = data / 10000
    val mes = (data % 10000) / 100
    val ano = data % 100
    println("DIA: $dia\nMES: $mes\nANO: $ano")
}

fun algoritmo26() {
    print("Digite data no formato DDMMAA: ")
    val data = readLine()!!.toInt()
    val dia = data / 10000
    val mes = (data % 10000) / 100
    val ano = data % 100
    val ndata = mes * 10000 + dia * 100 + ano
    println("DATA NO FORMATO MMDDAA: $ndata")
}

fun algoritmo27() {
    var x = 2
    var y = 5
    println("x = $x")
    x++
    println("y = $y")
    y--
    println("novo valor de x = $x")
    println("novo valor de y = $y")
}

fun algoritmo28() {
    println("É PRECISO FAZER TODOS OS ALGORITMOS PARA APRENDER")
}

fun algoritmo29() {
    print("Entre com seu nome: ")
    val nome = readLine()!!
    println(nome)
}

fun algoritmo30() {
    val produto = 28 * 43
    println("O produto entre os dois é: $produto")
}

fun algoritmo31() {
    val ma = (8.0 + 9.0 + 7.0) / 3.0
    println("A média aritmética é: $ma")
}

fun algoritmo32() {
    print("Entre com um número: ")
    val num = readLine()!!.toInt()
    println("Número: $num")
}

fun algoritmo33() {
    print("Entre com um número: ")
    val num1 = readLine()!!.toInt()
    print("Entre com outro número: ")
    val num2 = readLine()!!.toInt()
    println("Número 1: $num1\nNúmero 2: $num2")
}

fun algoritmo34() {
    print("Entre com um número: ")
    val numero = readLine()!!.toInt()
    println("O sucessor é ${numero + 1} e o antecessor é ${numero - 1}")
}

fun algoritmo35() {
    print("Entre com nome: ")
    val nome = readLine()!!
    print("Entre com endereço: ")
    val endereco = readLine()!!
    print("Entre com telefone: ")
    val telefone = readLine()!!
    println("Nome: $nome\nEndereço: $endereco\nTelefone: $telefone")
}

fun algoritmo36() {
    print("Entre com um número: ")
    val num1 = readLine()!!.toInt()
    print("Entre com outro número: ")
    val num2 = readLine()!!.toInt()
    println("Soma: ${num1 + num2}")
}

fun algoritmo37() {
    print("Entre com um número: ")
    val num1 = readLine()!!.toInt()
    print("Entre com outro número: ")
    val num2 = readLine()!!.toInt()
    println("Produto: ${num1 * num2}")
}

fun algoritmo38() {
    print("Entre com um número com ponto: ")
    val num = readLine()!!.toDouble()
    println("A terça parte é: ${num / 3.0}")
}

fun algoritmo39() {
    print("Digite 1ª nota: ")
    val nota1 = readLine()!!.toDouble()
    print("Digite 2ª nota: ")
    val nota2 = readLine()!!.toDouble()
    println("Média: ${(nota1 + nota2) / 2.0}")
}

fun algoritmo40() {
    print("Entre com o dividendo: ")
    val val1 = readLine()!!.toInt()
    print("Entre com divisor: ")
    val val2 = readLine()!!.toInt()
    println("Dividendo: $val1\nDivisor: $val2\nQuociente: ${val1 / val2}\nResto: ${val1 % val2}")
}

fun algoritmo41() {
    print("Entre com 1º número: ")
    val a = readLine()!!.toDouble()
    print("Entre com 2º número: ")
    val b = readLine()!!.toDouble()
    print("Entre com 3º número: ")
    val c = readLine()!!.toDouble()
    print("Entre com 4º número: ")
    val d = readLine()!!.toDouble()
    val mp = (a * 1 + b * 2 + c * 3 + d * 4) / 10.0
    println("Média ponderada: $mp")
}

fun algoritmo42() {
    print("Digite um ângulo em graus: ")
    val angulo = readLine()!!.toDouble()
    val rang = angulo * PI / 180.0
    println("Seno: ${sin(rang)}")
    println("Co-seno: ${cos(rang)}")
    println("Tangente: ${tan(rang)}")
    println("Co-secante: ${1.0 / sin(rang)}")
    println("Secante: ${1.0 / cos(rang)}")
    println("Cotangente: ${1.0 / tan(rang)}")
}

fun algoritmo43() {
    print("Entre com o logaritmando: ")
    val num = readLine()!!.toDouble()
    println("Logaritmo base 10: ${log10(num)}")
}

fun algoritmo44() {
    print("Entre com o logaritmando: ")
    val num = readLine()!!.toDouble()
    print("Entre com a base: ")
    val base = readLine()!!.toDouble()
    println("O logaritmo de $num na base $base é: ${log(num, base)}")
}

fun algoritmo45() {
    print("Digite número: ")
    val num = readLine()!!.toDouble()
    println("Número: $num\nQuadrado: ${num.pow(2)}\nRaiz quadrada: ${sqrt(num)}")
}

fun algoritmo46() {
    print("Digite saldo: ")
    val saldo = readLine()!!.toDouble()
    println("Novo saldo com reajuste de 1%: ${saldo * 1.01}")
}

fun algoritmo47() {
    print("Entre com um número de 3 dígitos: ")
    val num = readLine()!!.toInt()
    val c = num / 100
    val d = (num % 100) / 10
    val u = num % 10
    val num1 = u * 100 + d * 10 + c
    println("Número: $num\nInvertido: $num1")
}

fun algoritmo48() {
    print("Entre com o salário mínimo: ")
    val sm = readLine()!!.toDouble()
    print("Entre com a quantidade em quilowatt: ")
    val qtdade = readLine()!!.toDouble()
    val preco = sm / 700.0
    val vp = preco * qtdade
    val vd = vp * 0.9
    println("Preço do quilowatt: $preco\nValor a ser pago: $vp\nValor com desconto: $vd")
}

fun algoritmo49() {
    print("Entre com nome: ")
    val nome = readLine()!!
    println("Todo nome: $nome")
    println("Primeiro caractere: ${nome.firstOrNull()}")
    println("Último caractere: ${nome.lastOrNull()}")
    println("Primeiro ao terceiro: ${nome.take(3)}")
    println("Quarto caractere: ${nome.getOrNull(3)}")
    println("Todos menos o primeiro: ${nome.drop(1)}")
    println("Os dois últimos: ${nome.takeLast(2)}")
}

fun algoritmo50() {
    print("Digite base: ")
    val base = readLine()!!.toDouble()
    print("Digite altura: ")
    val altura = readLine()!!.toDouble()
    println("Perímetro = ${2 * (base + altura)}")
    println("Área = ${base * altura}")
    println("Diagonal = ${sqrt(base.pow(2) + altura.pow(2))}")
}

fun algoritmo51() {
    print("Digite raio: ")
    val raio = readLine()!!.toDouble()
    println("Perímetro: ${2 * PI * raio}")
    println("Área: ${PI * raio.pow(2)}")
}

fun algoritmo52() {
    print("Digite o lado do quadrado: ")
    val lado = readLine()!!.toDouble()
    println("Perímetro: ${4 * lado}")
    println("Área: ${lado.pow(2)}")
    println("Diagonal: ${lado * sqrt(2.0)}")
}

fun algoritmo53() {
    print("Entre com a base: ")
    val a = readLine()!!.toDouble()
    print("Entre com a altura: ")
    val b = readLine()!!.toDouble()
    print("Entre com a profundidade: ")
    val c = readLine()!!.toDouble()
    println("Diagonal: ${sqrt(a.pow(2) + b.pow(2) + c.pow(2))}")
}

fun algoritmo54() {
    print("Entre com a base: ")
    val a = readLine()!!.toDouble()
    print("Entre a altura de um triângulo: ")
    val b = readLine()!!.toDouble()
    println("Área: ${(a * b) / 2.0}")
}

fun algoritmo55() {
    print("Medida da diagonal maior: ")
    val diagmaior = readLine()!!.toDouble()
    print("Medida da diagonal menor: ")
    val diagmenor = readLine()!!.toDouble()
    println("Área = ${(diagmaior * diagmenor) / 2.0}")
}

fun algoritmo56() {
    print("Digite nome: ")
    val nome = readLine()!!
    print("Digite idade: ")
    val idade = readLine()!!.toInt()
    println("\n\nNome = $nome\nIdade = $idade")
}

fun algoritmo57() {
    print("Digite PR1: ")
    val pr1 = readLine()!!.toDouble()
    print("Digite PR2: ")
    val pr2 = readLine()!!.toDouble()
    val mf = (pr1 + pr2) / 2.0
    println("Média truncada = ${mf.toInt()}")
    println("Média arredondada = ${round(mf).toInt()}")
}

fun algoritmo58() {
    print("Entrar com 1º valor: ")
    val xnum1 = readLine()!!.toDouble()
    print("Entrar com 2º valor: ")
    val xnum2 = readLine()!!.toDouble()
    print("Entrar com 3º valor: ")
    val xnum3 = readLine()!!.toDouble()
    val x = xnum1 + xnum2 / (xnum3 + xnum1) + 2 * (xnum1 - xnum2) + log2(64.0)
    println("X = $x")
}

fun algoritmo59() {
    print("Entrar com 1º cateto: ")
    val b = readLine()!!.toDouble()
    print("Entrar com 2º cateto: ")
    val c = readLine()!!.toDouble()
    println("A hipotenusa é: ${sqrt(b.pow(2) + c.pow(2))}")
}

fun algoritmo60() {
    print("Entrar com o 1º termo: ")
    val termo = readLine()!!.toInt()
    print("Entrar com a razão: ")
    val razao = readLine()!!.toInt()
    println("O 10º termo desta P.A. é: ${termo + 9 * razao}")
}

fun algoritmo61() {
    print("Entre com o 1º termo: ")
    val termo = readLine()!!.toDouble()
    print("Entre com a razão: ")
    val razao = readLine()!!.toDouble()
    println("O 5º termo desta P.G. é: ${termo * razao.pow(4)}")
}

fun algoritmo62() {
    print("Digite valor do produto: ")
    val preco = readLine()!!.toDouble()
    println("Preço com desconto de 9%: ${preco * 0.91}")
}

fun algoritmo63() {
    print("Horas trabalhadas: ")
    val na = readLine()!!.toInt()
    print("Valor da hora-aula: ")
    val vha = readLine()!!.toDouble()
    print("Percentual de desconto do INSS: ")
    val pd = readLine()!!.toDouble()
    val sb = na * vha
    val td = (pd / 100.0) * sb
    val sl = sb - td
    println("Salário líquido: $sl")
}

fun algoritmo64() {
    print("Digite o valor da temperatura em graus centígrados: ")
    val c = readLine()!!.toDouble()
    val f = (9 * c + 160) / 5
    println("O valor da temperatura em graus Fahrenheit é = $f")
}

fun algoritmo65() {
    print("Digite a altura da lata: ")
    val altura = readLine()!!.toDouble()
    print("Digite o raio da lata: ")
    val raio = readLine()!!.toDouble()
    val volume = PI * raio.pow(2) * altura
    println("O volume da lata é = $volume")
}

fun algoritmo66() {
    print("Digite o tempo gasto: ")
    val tempo = readLine()!!.toDouble()
    print("Digite a velocidade média: ")
    val vel = readLine()!!.toDouble()
    val dist = tempo * vel
    val litros = dist / 12.0
    println("Velocidade = $vel\nTempo = $tempo\nDistância = $dist\nLitros = $litros")
}

fun algoritmo67() {
    print("Digite o valor da prestação: ")
    val valor = readLine()!!.toDouble()
    print("Digite a taxa: ")
    val taxa = readLine()!!.toDouble()
    print("Digite o tempo (número de meses): ")
    val tempo = readLine()!!.toInt()
    val prest = valor + (valor * (taxa / 100.0) * tempo)
    println("O valor da prestação em atraso é = $prest")
}

fun algoritmo68() {
    print("Digite 1º número com ponto: ")
    var a = readLine()!!.toDouble()
    print("Digite 2º número com ponto: ")
    var b = readLine()!!.toDouble()
    val aux = a
    a = b
    b = aux
    println("a = $a\nb = $b")
}

fun algoritmo69() {
    print("Digite numerador: ")
    val num = readLine()!!.toDouble()
    print("Digite denominador: ")
    val denom = readLine()!!.toDouble()
    println("Decimal: ${num / denom}")
}

fun algoritmo70() {
    print("Entre com o valor da conta: ")
    val cres = readLine()!!.toDouble()
    println("O valor da conta com a gorjeta será: ${cres * 1.1}")
}

fun algoritmo71() {
    print("Entre com hora atual: ")
    val hora = readLine()!!.toInt()
    print("Entre com minutos: ")
    val minuto = readLine()!!.toInt()
    println("Até agora se passaram: ${hora * 60 + minuto} minutos")
}

fun algoritmo72() {
    print("Entre com depósito: ")
    val deposito = readLine()!!.toDouble()
    print("Entre com a taxa de juros: ")
    val taxa = readLine()!!.toDouble()
    val valor = deposito * taxa / 100.0
    println("Rendimentos: $valor\nTotal: ${deposito + valor}")
}

fun algoritmo73() {
    print("Entre com um número com parte fracionária: ")
    val num = readLine()!!.toDouble()
    val numi = num.toInt()
    val numfrac = num - numi
    println("Parte inteira: $numi\nParte fracionária: $numfrac\nNúmero arredondado: ${round(num).toInt()}")
}

fun algoritmo74() {
    print("Entre com o salário mínimo: ")
    val salmin = readLine()!!.toDouble()
    print("Entre com o salário da pessoa: ")
    val salpe = readLine()!!.toDouble()
    println("A pessoa ganha ${salpe / salmin} salários mínimos")
}

fun algoritmo75() {
    print("Entre com seu peso (só parte inteira): ")
    val peso = readLine()!!.toInt()
    val pesogramas = peso * 1000
    println("Peso em gramas: $pesogramas\nNovo peso se engordar 12%:${pesogramas * 1.12}")
}

fun algoritmo76() {
    print("Digite número (0 a 60): ")
    val num = readLine()!!.toInt()
    println("Sucessor: ${(num + 1) % 61}")
}

fun algoritmo77() {
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    println("Quadrado da diferença: ${(a - b).pow(2)}\nDiferença dos quadrados: ${a.pow(2) - b.pow(2)}")
}

fun algoritmo78() {
    print("Digite o número de lados do polígono: ")
    val n = readLine()!!.toInt()
    val nd = n * (n - 3) / 2
    println("Número de diagonais: $nd")
}

fun algoritmo79() {
    print("Digite o valor da aplicação (P): ")
    val p = readLine()!!.toDouble()
    print("Digite a taxa (i) entre 0 e 1: ")
    val i = readLine()!!.toDouble()
    print("Digite o número de meses (n): ")
    val n = readLine()!!.toInt()
    val va = p * (((1.0 + i).pow(n)) - 1.0) / i
    println("O valor acumulado: $va")
}

fun algoritmo80() {
    print("Digite a quantidade de fitas: ")
    val quant = readLine()!!.toInt()
    print("Digite o valor do aluguel: ")
    val valAluguel = readLine()!!.toDouble()
    val fatAnual = (quant / 3.0) * valAluguel * 12.0
    val multas = valAluguel * 0.1 * (quant / 3.0) / 10.0
    val quantFinal = quant * 1.08
    println("Faturamento anual: $fatAnual\nMultas mensais: $multas\nQuantidade no final do ano:${quantFinal.toInt()}")
}

fun algoritmo81() {
    print("Digite conta de três dígitos: ")
    val conta = readLine()!!.toInt()
    val d1 = conta / 100
    val d2 = (conta % 100) / 10
    val d3 = conta % 10
    val inv = d3 * 100 + d2 * 10 + d1
    val soma = conta + inv
    val sd1 = (soma / 100) * 1
    val sd2 = ((soma % 100) / 10) * 2
    val sd3 = (soma % 10) * 3
    val digito = (sd1 + sd2 + sd3) % 10
    println("Dígito verificador: $digito")
}

fun algoritmo82() {
    print("Digite número: ")
    val numero = readLine()!!.toDouble()
    if (numero > 20.0) {
        println("Metade: ${numero / 2.0}")
    }
}

fun algoritmo83() {
    print("Digite número: ")
    val numero = readLine()!!.toDouble()
    if (numero > 0.0) {
        println("Inverso: ${1.0 / numero}")
    } else {
        println("Absoluto: ${abs(numero)}")
    }
}

fun algoritmo84() {
    print("Digite número: ")
    val a = readLine()!!.toInt()
    if (a % 2 == 0) {
        println("PAR")
    } else {
        println("ÍMPAR")
    }
}

fun algoritmo85() {
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    print("Digite 3º número: ")
    val c = readLine()!!.toDouble()
    val max = if (a > b) (if (a > c) a else c) else (if (b > c) b else c)
    println("Maior: $max")
}

fun algoritmo86() {
    print("Digite número: ")
    val num = readLine()!!.toDouble()
    if (num > 0.0) {
        println("POSITIVO")
    } else if (num < 0.0) {
        println("NEGATIVO")
    } else {
        println("NULO")
    }
}

fun algoritmo87() {
    print("Qual a capital do Brasil? ")
    val resp = readLine()!!
    if (resp.equals("Brasília", ignoreCase = true)) {
        println("PARABÉNS!")
    } else if (resp.equals("Brazília", ignoreCase = true)) {
        println("CERTO! Mas atenção para grafia: Brasília")
    } else {
        println("ERRADO! ESTUDE MAIS!")
    }
}

fun algoritmo88() {
    println("CALCULADORA\n+ para somar\n- para subtrair\n* para multiplicar\n/ para dividir")
    print("Digite opção: ")
    val resp = readLine()!!
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    when (resp) {
        "+" -> println("SOMA: ${a + b}")
        "-" -> println("SUBTRAÇÃO: ${a - b}")
        "*" -> println("MULTIPLICAÇÃO: ${a * b}")
        "/" -> println("DIVISÃO: ${a / b}")
        else -> println("OPÇÃO NÃO DISPONÍVEL!")
    }
}

fun algoritmo89() {
    println("1 - Mercúrio | 2 - Vênus | 3 - Marte | 4 - Júpiter | 5 - Saturno | 6 - Urano")
    print("Escolha o planeta: ")
    val op = readLine()!!.toInt()
    print("Entre com peso na Terra: ")
    val pterra = readLine()!!.toDouble()
    val pplaneta = when (op) {
        1 -> (pterra / 10.0) * 0.37
        2 -> (pterra / 10.0) * 0.88
        3 -> (pterra / 10.0) * 0.38
        4 -> (pterra / 10.0) * 2.64
        5 -> (pterra / 10.0) * 1.15
        6 -> (pterra / 10.0) * 1.17
        else -> null
    }
    if (pplaneta != null) println("Peso no planeta: $pplaneta") else println("Planeta inválido")
}

fun algoritmo90() {
    print("Digite número: ")
    val numero = readLine()!!.toDouble()
    if (numero > 20.0) println(numero)
}

fun algoritmo91() {
    print("Digite 1º número: ")
    val num1 = readLine()!!.toInt()
    print("Digite 2º número: ")
    val num2 = readLine()!!.toInt()
    val soma = num1 + num2
    if (soma > 10) println("Soma: $soma")
}

fun algoritmo92() {
    print("Digite 1º número: ")
    val num1 = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val num2 = readLine()!!.toDouble()
    val soma = num1 + num2
    if (soma > 20.0) println("Soma: ${soma + 8}") else println("Soma: ${soma - 5}")
}

fun algoritmo93() {
    print("Digite número: ")
    val numero = readLine()!!.toDouble()
    if (numero > 0.0) println("Raiz: ${sqrt(numero)}") else if (numero < 0.0) println("Quadrado: ${numero.pow(2)}")
}

fun algoritmo94() {
    print("Digite número: ")
    val numero = readLine()!!.toInt()
    if (numero % 3 == 0) println("Múltiplo de 3") else println("Não é múltiplo de 3")
}

fun algoritmo95() {
    print("Digite número: ")
    val numero = readLine()!!.toInt()
    if (numero % 5 == 0) println("É divisível por 5") else println("Não é divisível por 5")
}

fun algoritmo96() {
    print("Digite número: ")
    val numero = readLine()!!.toInt()
    if (numero % 3 == 0 && numero % 7 == 0) println("Divisível por 3 e por 7") else println("Não é divisível por 3 e por 7")
}

fun algoritmo97() {
    print("Digite número: ")
    val numero = readLine()!!.toInt()
    if (numero % 10 == 0) println("Múltiplo de 10")
    else if (numero % 2 == 0) println("Múltiplo de 2")
    else if (numero % 5 == 0) println("Múltiplo de 5")
    else println("Não é múltiplo de 2 nem de 5")
}

fun algoritmo98() {
    print("Digite o salário: ")
    val sb = readLine()!!.toDouble()
    print("Digite a prestação: ")
    val vp = readLine()!!.toDouble()
    if (vp <= 0.3 * sb) println("Empréstimo concedido") else println("Empréstimo negado")
}

fun algoritmo99() {
    print("Número de 3 algarismos: ")
    val num = readLine()!!.toInt()
    val c = num / 100
    if (c % 2 == 0) println("O algarismo das centenas é par: $c") else println("O algarismo das centenas é ímpar: $c")
}

fun algoritmo100() {
    print("Número de 4 algarismos: ")
    val num = readLine()!!.toInt()
    val c = num / 100
    if (c % 4 == 0) println("O número é múltiplo de 4: $c") else println("O número não é múltiplo de 4: $c")
}

fun algoritmo101() {
    print("Digite número: ")
    val num = readLine()!!.toDouble()
    if (num > 20.0 && num < 90.0) println("O número está na faixa de 20 a 90, exclusive")
    else println("O número está fora da faixa de 20 a 90")
}

fun algoritmo102() {
    print("Digite número: ")
    val numero = readLine()!!.toDouble()
    if (numero > 20.0) println("Maior que 20")
    else if (numero < 20.0) println("Menor que 20")
    else println("Igual a 20")
}

fun algoritmo103() {
    print("Entre com ano atual: ")
    val anoa = readLine()!!.toInt()
    print("Entre com ano de nascimento: ")
    val anon = readLine()!!.toInt()
    if (anon > anoa) println("Ano de Nascimento Inválido") else println("Idade: ${anoa - anon}")
}

fun algoritmo104() {
    print("Digite nome: ")
    val nome = readLine()!!
    print("Digite sexo (M/F): ")
    val sexo = readLine()!!
    print("Digite idade: ")
    val idade = readLine()!!.toInt()
    if (sexo.equals("F", ignoreCase = true) && idade < 25) println("$nome ACEITA") else println("$nome NÃO ACEITA")
}

fun algoritmo105() {
    print("Digite sigla do estado: ")
    val sigla = readLine()!!
    when (sigla.uppercase()) {
        "RJ" -> println("carioca")
        "SP" -> println("paulista")
        "MG" -> println("mineiro")
        else -> println("outros estados")
    }
}

fun algoritmo106() {
    print("Digite nome: ")
    val nome = readLine()!!
    if (nome.firstOrNull()?.equals('A', ignoreCase = true) == true) println(nome)
}

fun algoritmo107() {
    print("Digite nome: ")
    val nome = readLine()!!
    if (nome.startsWith("JOSÉ ", ignoreCase = true) || nome.equals("JOSÉ", ignoreCase = true)) println(nome)
}

fun algoritmo108() {
    print("Digite nome: ")
    val nome = readLine()!!
    if (nome.take(5).equals("JOSÉ ", ignoreCase = true) || nome.equals("JOSÉ", ignoreCase = true)) println(nome)
}

fun algoritmo109() {
    print("Digite 1º nome: ")
    val nome1 = readLine()!!
    print("Digite 2º nome: ")
    val nome2 = readLine()!!
    if (nome1.lowercase() < nome2.lowercase()) println("$nome1$nome2") else println("$nome2$nome1")
}

fun algoritmo110() {
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    if (a == b) println("Iguais") else println("Diferentes")
}

fun algoritmo111() {
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    println("Maior: ${if (a > b) a else b}")
}

fun algoritmo112() {
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    println("Menor: ${if (a < b) a else b}")
}

fun algoritmo113() {
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    if (a < b) println("$a$b") else println("$b$a")
}

fun algoritmo114() {
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    if (a > b) println("$a$b") else println("$b$a")
}

fun algoritmo115() {
    print("Digite valor de x: ")
    val x = readLine()!!.toDouble()
    print("Digite valor de y: ")
    val y = readLine()!!.toDouble()
    if (x > y) println("Raiz maior: ${sqrt(x)}\nQuadrado menor:${y.pow(2)}")
    else if (y > x) println("Raiz maior: ${sqrt(y)}\nQuadrado menor:${x.pow(2)}")
    else println("Números iguais")
}

fun algoritmo116() {
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    print("Digite 3º número: ")
    val c = readLine()!!.toDouble()
    val maior = maxOf(a, b, c)
    println("Maior: $maior")
}

fun algoritmo117() {
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    print("Digite 3º número: ")
    val c = readLine()!!.toDouble()
    val maior = maxOf(a, b, c)
    println("Maior: $maior")
}

fun algoritmo118() {
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    print("Digite 3º número: ")
    val c = readLine()!!.toDouble()
    val lista = listOf(a, b, c).sorted()
    println("Ordem Crescente: ${lista.joinToString(" ")}")
}

fun algoritmo119() {
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    print("Digite 3º número: ")
    val c = readLine()!!.toDouble()
    val lista = listOf(a, b, c).sortedDescending()
    println("Ordem Decrescente: ${lista.joinToString(" ")}")
}

fun algoritmo120() {
    print("Digite 1º número: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º número: ")
    val b = readLine()!!.toDouble()
    print("Digite 3º número: ")
    val c = readLine()!!.toDouble()
    val lista = listOf(a, b, c).sorted()
    println("Maior: ${lista[2]}\nIntermediário: ${lista[1]}\nMenor:${lista[0]}")
}

fun algoritmo121() {
    val nums = mutableListOf<Int>()
    for (i in 1..5) {
        print("Digite $iº número: ")
        nums.add(readLine()!!.toInt())
    }
    if (nums.toSet().size == 5) {
        println("Maior = ${nums.maxOrNull()}\nMenor =${nums.minOrNull()}")
    } else {
        println("Os valores devem ser diferentes")
    }
}

fun algoritmo122() {
    print("Digite 1º lado: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º lado: ")
    val b = readLine()!!.toDouble()
    print("Digite 3º lado: ")
    val c = readLine()!!.toDouble()
    if (a < b + c && b < a + c && c < a + b) {
        println("Podem ser lados de um triângulo")
    } else {
        println("Não podem ser lados de um triângulo")
    }
}

fun algoritmo123() {
    print("Digite 1º lado: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º lado: ")
    val b = readLine()!!.toDouble()
    print("Digite 3º lado: ")
    val c = readLine()!!.toDouble()
    if (a < b + c && b < a + c && c < a + b) {
        if (a == b && a == c) println("Triângulo equilátero")
        else if (a == b || a == c || b == c) println("Triângulo isósceles")
        else println("Triângulo escaleno")
    } else {
        println("As medidas não formam um triângulo")
    }
}

fun algoritmo124() {
    print("Digite 1º lado: ")
    val a = readLine()!!.toDouble()
    print("Digite 2º lado: ")
    val b = readLine()!!.toDouble()
    print("Digite 3º lado: ")
    val c = readLine()!!.toDouble()
    if (a < b + c && b < a + c && c < a + b) {
        val lados = listOf(a, b, c).map { it.pow(2) }.sorted()
        val hipotSq = lados[2]
        val catetosSq = lados[0] + lados[1]
        if (abs(hipotSq - catetosSq) < 0.0001) println("Triângulo Retângulo")
        else if (hipotSq > catetosSq) println("Triângulo Obtusângulo")
        else println("Triângulo Acutângulo")
    } else {
        println("As medidas não formam um triângulo")
    }
}

fun algoritmo125() {
    print("Digite sua idade: ")
    val idade = readLine()!!.toInt()
    if (idade >= 65) println("Maior de 65 anos")
    else if (idade >= 18) println("Maior de idade")
    else println("Menor de idade")
}

fun algoritmo126() {
    print("Digite valor de X: ")
    val x = readLine()!!.toDouble()
    when {
        x == 5.0 -> println("O número é 5")
        x == 200.0 -> println("O número é 200")
        x == 400.0 -> println("O número é 400")
        x in 500.0..1000.0 -> println("Intervalo 500-1000")
        else -> println("Fora do escopo")
    }
}

fun algoritmo127() {
    print("Digite nome: ")
    val nome = readLine()!!
    print("Digite 1ª nota: ")
    val nota1 = readLine()!!.toDouble()
    print("Digite 2ª nota: ")
    val nota2 = readLine()!!.toDouble()
    val media = (nota1 + nota2) / 2.0
    if (media >= 7.0) println("$nome, Média: $media - AP")
    else if (media < 3.0) println("$nome, Média: $media - RP")
    else println("$nome, Média: $media - PF")
}

fun algoritmo128() {
    print("Digite verbo: ")
    val verbo = readLine()!!
    if (verbo.endsWith("r", ignoreCase = true)) {
        val penultimo = verbo.dropLast(1).lastOrNull()?.lowercaseChar()
        when (penultimo) {
            'a' -> println("1ª conjugação")
            'e', 'o' -> println("2ª conjugação")
            'i' -> println("3ª conjugação")
            else -> println("Não existe verbo com terminação ur/outros")
        }
    } else {
        println("Não é um verbo no infinitivo")
    }
}

fun algoritmo129() {
    print("Digite salário: ")
    val salario = readLine()!!.toDouble()
    val desconto = when {
        salario <= 600.0 -> 0.0
        salario <= 1200.0 -> salario * 0.20
        salario <= 2000.0 -> salario * 0.25
        else -> salario * 0.30
    }
    println("Desconto INSS: $desconto")
}

fun algoritmo130() {
    print("Digite valor do produto: ")
    val valor = readLine()!!.toDouble()
    val vvenda = if (valor < 20.0) valor * 1.45 else valor * 1.30
    println("Valor de venda: $vvenda")
}