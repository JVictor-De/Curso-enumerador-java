package modelos;

public enum Cursos {
    Pessimo(0,2.9f),
    Ruim(3,4.9f),
    Regular(5,6.9f),
    Bom(7,8.9f),
    Excelente(9,10f);


    private float limiteInferior;
    private float limiteSuperior;



    Cursos(float limiteInferior, float limiteSuperior){
        this.limiteInferior = limiteInferior;
        this.limiteSuperior = limiteSuperior;

    }
    public static Cursos getConceito(float nota){
        if(nota<= Pessimo.limiteSuperior){
            return Pessimo;
        } else if (nota <= Ruim.limiteSuperior){
            return Ruim;
        } else if (nota <= Regular.limiteSuperior){
            return Regular;
        } else if (nota <= Bom.limiteSuperior) {
            return Bom;
        } else  {
            return Excelente;
        }
    }

//    public static Cursos getConceito(float nota){
//        if(float notaAP1 = 8.9f;
//        )
}
