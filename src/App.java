public class App {
    public static void main(String[] args) throws Exception {
        //Primeiro filme
        Filme filme1 = new Filme();
        filme1.setTitulo("Velozes e furiosos");
        filme1.setGenero("Ação");
        filme1.setDuracao( 146);
        filme1.setAnoLancamento( 2001);
        
        //Segundo filme
        Filme filme2 = new Filme();
        filme2.setTitulo("Os Carros");
        filme2.setGenero("Animação");
        filme2.setDuracao(156);
        filme2.setAnoLancamento(2006);

        //exibir infor
        filme1.exibirInformacoes();
        filme2.exibirInformacoes();

        //validação
        filme1.setAnoLancamento(1900);
        filme2.setAnoLancamento(1900);
    }
}
