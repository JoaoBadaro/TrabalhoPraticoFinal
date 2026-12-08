public class Aluno {
    String nome;
    int idade;
    float peso;
    float altura;
    String objetivo;

    public Aluno(String nome, int idade, float peso, float altura, String objetivo) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
        this.objetivo = objetivo;
    }

    // Converte o aluno para JSON (sem bibliotecas externas)
    public String toJson() {
        return "{\n"
             + "  \"nome\": \"" + escapar(nome) + "\",\n"
             + "  \"idade\": " + idade + ",\n"
             + "  \"peso\": " + peso + ",\n"
             + "  \"altura\": " + altura + ",\n"
             + "  \"objetivo\": \"" + escapar(objetivo) + "\"\n"
             + "}";
    }

    // Evita que aspas, barras e tabulações quebrem o JSON
    private String escapar(String texto) {
        return texto.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\t", "\\t");
    }
}
