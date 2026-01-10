package com.quiz.models;

public class Question {
    private String intitule;
    private String[] options;
    private int indexBonneReponse;

    public Question(String intitule, String o1, String o2, String o3, String o4, int indexBonneReponse) {
        this.intitule = intitule;
        this.options = new String[]{o1, o2, o3, o4};
        this.indexBonneReponse = indexBonneReponse;
    }

    // Getters indispensables pour l'affichage dans les JSP
    public String getIntitule() { return intitule; }
    public String[] getOptions() { return options; }
    public int getIndexBonneReponse() { return indexBonneReponse; }
}