const readline = require('readline');

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

function calcular(num1, num2, operador) {
    switch (operador) {
        case '+': return num1 + num2;
        case '-': return num1 - num2;
        case '*': return num1 * num2;
        case '/':
            if (num2 !== 0) return num1 / num2;
            throw new Error("Erro: divisão por zero!");
        default:
            throw new Error("Operador inválido!");
    }
}

function perguntar() {
    rl.question("Digite o primeiro número: ", (n1) => {
        rl.question("Digite o operador (+, -, *, /): ", (op) => {
            rl.question("Digite o segundo número: ", (n2) => {
                let num1 = parseFloat(n1);
                let num2 = parseFloat(n2);

                try {
                    let resultado = calcular(num1, num2, op);
                    console.log("Resultado:", resultado);
                } catch (e) {
                    console.log(e.message);
                }

                rl.question("Deseja continuar? (s/n): ", (resp) => {
                    if (resp.toLowerCase() === 's') {
                        perguntar(); // repete
                    } else {
                        console.log("Encerrando calculadora...");
                        rl.close();
                    }
                });
            });
        });
    });
}

perguntar();