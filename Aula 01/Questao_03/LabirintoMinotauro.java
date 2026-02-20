public class LabirintoMinotauro {
    
    // Função principal que resolve o labirinto
    public static boolean resolverLabirinto(char[][] labirinto) {
        int linhaEntrada = -1, colunaEntrada = -1;
        
        // Encontrar a posição de entrada 'E'
        for (int i = 0; i < labirinto.length; i++) {
            for (int j = 0; j < labirinto[i].length; j++) {
                if (labirinto[i][j] == 'E') {
                    linhaEntrada = i;
                    colunaEntrada = j;
                    break;
                }
            }
            if (linhaEntrada != -1) break;
        }
        
        // Chamar a função recursiva
        return encontrarCaminho(labirinto, linhaEntrada, colunaEntrada);
    }
    
    // Função recursiva para encontrar o caminho
    private static boolean encontrarCaminho(char[][] labirinto, int linha, int coluna) {
        // Verificar se está fora dos limites
        if (linha < 0 || linha >= labirinto.length || coluna < 0 || coluna >= labirinto[0].length) {
            return false;
        }
        
        // Verificar se é parede ou já foi visitado
        if (labirinto[linha][coluna] == '#' || labirinto[linha][coluna] == '*') {
            return false;
        }
        
        // Verificar se encontrou a saída
        if (labirinto[linha][coluna] == 'S') {
            return true;
        }
        
        // Marcar o caminho (exceto a entrada)
        if (labirinto[linha][coluna] != 'E') {
            labirinto[linha][coluna] = '*';
        }
        
        // Explorar as 4 direções: baixo, direita, cima, esquerda
        if (encontrarCaminho(labirinto, linha + 1, coluna)) return true; // Baixo
        if (encontrarCaminho(labirinto, linha, coluna + 1)) return true; // Direita
        if (encontrarCaminho(labirinto, linha - 1, coluna)) return true; // Cima
        if (encontrarCaminho(labirinto, linha, coluna - 1)) return true; // Esquerda
        
        // Desmarcar o caminho se não levar à saída (backtracking)
        if (labirinto[linha][coluna] != 'E') {
            labirinto[linha][coluna] = '.';
        }
        
        return false;
    }
    
    // Função para imprimir o labirinto
    public static void imprimirLabirinto(char[][] labirinto) {
        for (int i = 0; i < labirinto.length; i++) {
            for (int j = 0; j < labirinto[i].length; j++) {
                System.out.print(labirinto[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        // Exemplo do labirinto
        char[][] labirinto = {
            {'#', '#', '#', '#', '#'},
            {'#', 'E', '.', '.', '#'},
            {'#', '#', '#', '.', '#'},
            {'#', '.', '.', 'S', '#'},
            {'#', '#', '#', '#', '#'}
        };
        
        System.out.println("Labirinto inicial:");
        imprimirLabirinto(labirinto);
        System.out.println();
        
        if (resolverLabirinto(labirinto)) {
            System.out.println("Caminho encontrado:");
            imprimirLabirinto(labirinto);
        } else {
            System.out.println("Labirinto sem saída.");
        }
    }
}
