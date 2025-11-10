public class Filme {
    private String titulo;
    private String genero;
    private int duracao;
     private int anoLancamento;

     // Get e set de titulo
     public String getTitulo(){
        return titulo;
     }
     public void setTitulo(String titulo) {
        this.titulo = titulo;
     }
     //get e set de genero
     public String getGenero(){
        return genero;
     }
     public void setGenero(String genero){
        this.genero = genero;
     }
     //get e set de duração
     public int getDuracao(){
        return duracao;
     }
     public void setDuracao(int duracao){
        this.duracao = duracao;
     }
     //get e set de anoLancamento
     public int getAnolancamento(){
        return anoLancamento;
     }
     public void setAnoLancamento(int anoLancamento){
        if (anoLancamento >= 1900) {
            this.anoLancamento = anoLancamento;
        }else {
            System.out.println("Ano de Lançamento inválido");
        }
        
     }

     public void exibirInformacoes() {
        System.out.println("Título :" + titulo);
        System.out.println("Gênero :" + genero);
        System.out.println("Duração :" + duracao + " minutos");
        System.out.println("Ano lançamento :" +  anoLancamento);
        System.out.println("------------------------------");
     }
}
   

