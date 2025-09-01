public class geradorDeFrases {
    public static void main(String[] args) {
       String[] lista1 =  {
        "Seu futuro",
        "A vida",
        "O amor",
        "A felicidade",
        "O sucesso",
        "A saúde",
        "A amizade",
        "A sabedoria",
        "A coragem",
        "A criatividade"
       };
       
         String[] lista2 = {
          "é como um livro",
          "é uma jornada",
          "é um mistério",
          "é uma aventura",
          "é um presente",
          "é uma oportunidade",
          "é uma bênção",
          "é um desafio",
          "é uma escolha",
          "é um sonho"
            };
         String[] lista3 = {
          "cheio de surpresas.",
          "repleto de possibilidades.",
          "cheio de lições.",
          "repleto de momentos inesquecíveis.",
          "cheio de altos e baixos.",
          "repleto de aprendizados.",
          "cheio de magia.",
          "repleto de conquistas.",
          "cheio de esperança.",
          "repleto de amor."
         };

         int oneLength = lista1.length;
         int twoLength = lista2.length;
         int threeLength = lista3.length;   

         java.util.Random randomGenerator = new java.util.Random();

         int rand1 = randomGenerator.nextInt(oneLength);
         int rand2 = randomGenerator.nextInt(twoLength);
         int rand3 = randomGenerator.nextInt(threeLength);  

         //Frase gerada

         String frase = lista1[rand1] + " " + lista2[rand2] + " " + lista3[rand3];
         
         System.out.println(frase);

       }
}
