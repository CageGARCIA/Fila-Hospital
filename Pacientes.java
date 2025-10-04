import java.util.*;
import java.io.*;
public class Pacientes {
    public static void main(String[] args) {
        Queue<String> nn = new LinkedList<>();
        Queue<String> pp = new LinkedList<>();
        String nome;
        //vou armazenar o caminho do meu arquivo em uma variavel(caminho) depois, instanciar isso como um objeto da casse File, permitindo a manipulação do arquivo.
        try {
            String caminho = "ArquivoALer/pacientes.txt";
            File arquivo = new File(caminho);
            Scanner ler = new Scanner(arquivo);
            String linha;
            boolean ehPrioridade;
            //Para LER, enquanto o objeto ler reconhecer linhas em arquivo, ele armazena essas linhas em uma variavel.
            while(ler.hasNextLine()){
                //SE o segundo parametro for+ "sim" eh prioridade é true, se não, false
                    linha = ler.nextLine();
                    int posicao = linha.lastIndexOf(" "); //ele pega o index da ultima vez que tinha um espaço
                    nome = linha.substring(0, posicao); //nome vai ser todo conteudo da linha até o ulrimo espaço, representado pela variavel posição.
                    String prioridade = linha.substring(posicao); //usamos uma variavel prioridade que vai receber todo conteudo após o indice da posição.Como vai até o final, não precisa de mais parametros

                    ehPrioridade = prioridade.equals(" sim");
                    adicionarPaciente(nome,ehPrioridade,nn,pp);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
            for (int i=9;i>0;i--){
                System.out.println(BLUE+ chamarProximoPaciente(nn,pp));
            }
    }
     static void adicionarPaciente(String nome, boolean ehPrioridade, Queue<String> nn, Queue<String> pp){
        if (ehPrioridade){
            pp.offer(nome);
        }else{
            nn.offer(nome);
        }
    }
    static String chamarProximoPaciente(Queue<String> nn, Queue<String> pp) {
        //quando a lista prioritaria estiver vazia, chama o pessoal da normal. Cada vez que voce verifica quem vai ser chamado, essa pessoa sai da lista.
        String chamar = "";
        if (!pp.isEmpty()){
            chamar=pp.poll();
        }else if(!nn.isEmpty()){
            chamar=nn.poll();
        }else{
            System.out.println(ORANGE+"Ambas as filas vazias!");
        }
        return chamar;
    }
    public static final String BLUE = "\u001B[34m";
    public static final String ORANGE = "\u001B[93m";
}