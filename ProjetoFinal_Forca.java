
package projetofinal_forca;
import java.util.Scanner;

public class ProjetoFinal_Forca {

    public static void dicas ( int fase){ //fuunção que mostra a dica de acordo com a fase do jogo
        switch (fase) {
            case 0:
                System.out.println(" ");
                System.out.println("Cala a boca! CINERÁRIA!");
                break;
            case 1:
                System.out.println(" ");
                System.out.println("Eu vou voltar. Vocês não vão parar a Calamidade.");
                break;
            case 2:
                System.out.println(" ");
                System.out.println("Eu sou um Gaudério e a gente morre por quem a gente ama.");
                break;
            case 3:
                System.out.println(" ");
                System.out.println("É ironia do destino... É realmente uma Divina Comédia.");
                break;
            case 4:
                System.out.println(" ");
                System.out.println("Aviso: os dois últimos desafios são um pouco diferentes dos anteriores. Os nomes apresentados são de ships da comunidade.");
                System.out.println(" ");
                System.out.println("Se o Labirinto os separasse, ela iria até o fim para encontrá-lo.");
                break;
            case 5:
                System.out.println(" ");
                System.out.println("Depois de tudo que perderam, ainda restavam dois da Força D.");
                break;
        }
    }


    public static void desenhoForca (int erros, String palavraAtual, boolean[] letraCerta){ //função do desenho da forca e da palavra
        System.out.println("  _______");
        System.out.println("  |     |");
        System.out.println("  |     " + erros);
        System.out.println("  |");
        System.out.println("  |");
        System.out.print("__|__. ");
        for (int i = 0; i < palavraAtual.length(); i++){
                        if (letraCerta [i] == true){
                            System.out.print(palavraAtual.charAt(i)); //imprime a letra no lugar que ela foi salva
                            
                        }
                        else{
                            
                            System.out.print("_"); //onde a letra ainda não foi descoberta imprime uma underline
                        } 
                    }
        System.out.println(" ");


    }
    
    public static void finalizacao (int pontos){ //função da frase final
        if (pontos <= 1){
            System.out.println("");
            System.out.println("A membrana foi rompida. Não houve sobreviventes.");
            System.out.println("Nível de sucesso da operação: " + pontos);
        }
        else if (pontos <= 3){
            System.out.println("");
            System.out.println("Nem todos conseguem voltar inteiros do Outro Lado.");
            System.out.println("Nível de sucesso da operação: " + pontos);
        }
        else {
            System.out.println("");
            System.out.println("Você resistiu ao Outro Lado! A investigação foi concluída com sucesso.");
            System.out.println("Nível de sucesso da operação: " + pontos);
        }

    }



    public static void instrucoes (Scanner ler){ //função das instruções iniciais
        System.out.println(" ");
        System.out.println("O Segredo da Forca");
        System.out.println("");
        System.out.println("Digite uma letra por vez para descobrir o personagem.");
        System.out.println("Atenção: apenas nomes de personagens de Ordem Paranormal são aceitos...");
        
        System.out.println("Para iniciar, pressione o enter.");
        String inicio;
        inicio = ler.nextLine();
        System.out.println("Sua sanidade está em jogo, então lembre-se: você tem 6 tentativas para descobrir o personagem.");

    }

    /*public static void zeraVetor (boolean [] letraCerta){
        
        for (int i = 0; i < letraCerta.length; i++){
                letraCerta[i] = false;
        }
    }*/
    
    public static int trocaFase (int fase){ //função de troca de fase
        fase++;

        return fase;
    }

    public static String palavraFase (int fase, String [] palavras){ //função da palavra 
        String palavraFaseAtual = palavras [fase];

        return palavraFaseAtual;
    }

    


    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        String [] palavras = {"kaiser", "kian", "arthur", "dante", "lizago", "danthur"}; //vetor que guarda as palavras
        int fase = 0; 
        String palavraAtual = palavras [fase]; //varíavel que guarda qual a palavra atual de acordo com a fase
        boolean[] letraCerta = new boolean [palavraAtual.length()]; //vetor que guarda a letra certa
        char letra = ' ';
        int erros = 6; 
        int letraAcertada = 0;
        int pontos = 0; 
        int faseContador = 0;
        
        
        instrucoes(ler);
      
        
        for (int i = 0; fase < palavras.length; i++){
            faseContador++;
            System.out.println("");
            System.out.println("Fase " +faseContador +":");
            dicas(fase);
           
            
                while(erros > 0 && letraAcertada < palavraAtual.length()){
                    desenhoForca(erros, palavraAtual, letraCerta);
                    boolean acertou = false;
                    letra = ler.next().charAt(0);
                    for (int j = 0; j < palavraAtual.length(); j++){ //percorre o todas as letras da palavra atual
                        if (letra == palavraAtual.charAt(j)){ //se existe a letra na palavra, salva no lugar que ela está
                            acertou = true;//Verifica se a letra digitada existe naquela posição
                            if (letraCerta[j] == false){ //Verifica se aquela posição ainda não foi descoberta e se não foi, marca como true e soma um ponto em letraAcertada
                                letraCerta [j] = true; 
                                letraAcertada++; 
                            } 
                            
                        }
                       
                        
                    }
                    
                    
                    if (acertou == false){
                        erros--; //se a letra estiver errada, diminui uma chance
                    }
                    System.out.println("");
                    
                
                

                }
            if (letraAcertada == palavraAtual.length()){
                pontos++;
                desenhoForca(erros, palavraAtual, letraCerta);
                System.out.println("Missões concluídas: " + pontos);
                
            }
            else{
                desenhoForca(erros, palavraAtual, letraCerta);
                System.out.println(palavraAtual);
                System.out.println("Missões concluídas: " + pontos);
                
            }

            fase = trocaFase (fase);
            if (fase < palavras.length){
                palavraAtual = palavraFase (fase, palavras);
                letraCerta = new boolean [palavraAtual.length()];
                erros = 6; 
                letraAcertada = 0; 
    
            }
   
            
            
        }

        finalizacao(pontos);

    }
    
}
