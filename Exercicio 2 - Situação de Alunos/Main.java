public class Main {
    public static void main(String[] args) {
        
        ClassificadorAluno classificador = new ClassificadorAluno();

        System.out.println("==== TESTES DE CLASSIFICAÇÃO ====\n");

        
        System.out.println("Exemplo 1 (Nota: 8.0, Freq: 90%):");
        System.out.println("Saida gerada: " + classificador.classificar(8.0, 90.0));
        System.out.println("Saída esperada = Aprovado\n");

       
        System.out.println("Exemplo 2 (Nota: 6.0, Freq: 80%):");
        System.out.println("Saida gerada: " + classificador.classificar(6.0, 80.0));
        System.out.println("Saída esperada: Recuperação\n");

        
        System.out.println("Exemplo 3 (Nota: 4.0, Freq: 90%):");
        System.out.println("Saida gerada: " + classificador.classificar(4.0, 90.0));
        System.out.println("Saída esperada: Reprovado por nota\n");

        
        System.out.println("Exemplo 4 (Nota: 9.0, Freq: 60%):");
        System.out.println("Saida gerada: " + classificador.classificar(9.0, 60.0));
        System.out.println("Saída esperada: Reprovado por frequência\n");

        System.out.println("==== TESTES DE VALIDAÇÃO ====\n");

        
        System.out.println("Teste Nota Inválida (-1, 90%):");
        try {
            classificador.classificar(-1.0, 90.0);
            System.out.println("falha na validação.");
        } catch (IllegalArgumentException e) {
            System.out.println("Sucesso! O sistema barrou. Mensagem de erro:");
            System.out.println("-> " + e.getMessage() + "\n");
        }

        
        System.out.println("Teste Frequência Inválida (8.0, 150%):");
        try {
            classificador.classificar(8.0, 150.0);
            System.out.println("falha na validação.");
        } catch (IllegalArgumentException e) {
            System.out.println("Sucesso! O sistema barrou. Mensagem de erro:");
            System.out.println("-> " + e.getMessage() + "\n");
        }
    }
}