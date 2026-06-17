package ru.netology.graphics.image;

public class ConvertChar implements TextColorSchema{
    @Override
    public char convert(int color) {
        String alphabet = "#$@%*+- ";
        int numColor = color/32;
        return alphabet.charAt(numColor) ;
    }
}
