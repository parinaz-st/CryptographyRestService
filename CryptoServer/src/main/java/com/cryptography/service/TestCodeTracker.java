package com.cryptography.service;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;

public class TestCodeTracker {
    private void testCommentedOutAndUncomentMultiStatement2() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Parinaz Sattarzadeh ");
            System.out.println("Hello World!");
            i++;
        }
    }
    private void testCommentedOutAndUncomentMultiStatementSimiliar() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Parinaz Sattarzadeh ");
//            System.out.println("Hello World!");
            i++;
        }
    }

    private void ifblockGetsUncommented(){
        if(true){
            for (int i = 0; i < 10; i++) {
                System.out.println("Parinaz Sattarzadeh Tehran");
                System.out.println("Behnam");
            }
        }
        System.out.println("something  outside of the block to check the nonMappedLeaves");
    }
    private void ifBracketLineChange(){
        if(true)
        {
            System.out.println("parinaz");
        }
    }

    private void doWhileChangeExpression() {
        int i = 0;
        do {
            System.out.println("Parinaz");
        } while (i++ < 11);
    }
    private void ifBlockWithItsStatementsGetsUncommented(){
        if(true){
            for (int i = 0; i < 10; i++) {
                System.out.println("Parinaz Sattarzadeh Tehran");
                System.out.println("Behnam");
            }
        }
        System.out.println("something  outside of the block to check the nonMappedLeaves");
    }
    private void ifBlockAndOneStatementGetsUncommented(){
        if(true){
            for (int i = 0; i < 10; i++) {
                System.out.println("Parinaz Sattarzadeh Tehran");
                System.out.println("Behnam");
            }
            System.out.println("statement outside of inner block");
        }
    }
    private void bracketBlockStatementGetsUncommented() {
        {
            System.out.println("Parinaz Sattarzadeh Tehran");
            System.out.println("Behnam");
        }
        System.out.println("statement outside of inner block");
    }
    private void bracketBlockGetsUncommented() {
        {
            System.out.println("Parinaz Sattarzadeh Tehran");
            System.out.println("Behnam");
        }
        System.out.println("statement outside of inner block");
    }
    private void innerBlockGetsChangedAndPartiallyUncomment() {
        if (true) {
            for (int i = 0; i < 10; i++) {
                System.out.println("Parinaz Sattarzadeh Tehran");
                System.out.println("something else");
            }
        }
    }
    private void innerBlockGetsUncomment() {
        if (true) {
            for (int i = 0; i < 10; i++) {
                System.out.println("Parinaz Sattarzadeh Tehran");
                System.out.println("something else");
            }
        }
    }
    private void ifBlockStatementsReorderedDuringUncomment() {
        if (true) {
            System.out.println("something else");
            System.out.println("Parinaz Sattarzadeh Tehran");
        }
    }
    private void ifBlockUncommentedWithOuterSameStatement() {
        System.out.println("Parinaz Sattarzadeh Tehran");
        if (true) {
            System.out.println("something else");
            System.out.println("Parinaz Sattarzadeh Tehran");
        }
    }
    private void ifBlockWithStar() {
        if (true) {
            System.out.println("something else");
            System.out.println("Parinaz Sattarzadeh Tehran");
        }
    }
    private void ifBlockCommentedWithStar() {
        if (true) {
            System.out.println("something else");
            System.out.println("Parinaz Sattarzadeh Tehran");
        }
    }

    private void elseBlockGetsUncommented(){
        if(true){
            System.out.println("something else");
        }
        else{
            System.out.println("Parinaz Sattarzadeh Tehran");
        }
    }
    private void wholeIfElseBlockGetsUncommented(){
        if(true){
            System.out.println("something else");
        }
        else{
            System.out.println("Parinaz Sattarzadeh Tehran");
        }
    }

    private void wholeWhileBlockUncommented() {
        int i = 10;
        while (i > 0) {
            System.out.println("parinaz");
            i--;
        }
    }
    public void tryCatchWholeBlockUncommented(){
        try {
            InputStream in = new FileInputStream("filepath");
        }catch (Exception ex){
            System.out.println("Something wicked this way comes");
        }
    }
    public void doWhileWholeBlockUncommented(){
        int i = 10;
        do{
            System.out.println("parinaz");
            i--;
        }while (i > 0);
    }
    public void wholeEnhancedForBlockUncommented(){
        List<String> lst = List.of("parinaz", "parisa", "behnam");
        for(String s : lst){
            System.out.println(s);
        }
    }
    private void wholeIfElseWithNonCodeComments(){
        if(true){
            System.out.println("something else");
        }
        else{
            System.out.println("Parinaz Sattarzadeh Tehran");
        }
    }
    private void simpleBlockBodyChange(){
        if(true){
            int i = 0;
        }
    }
    private void ifBlockRemainsCOmmentedThrough2commitsThenUncommented(){
//        if(true){
//            int i = 0;
//        }
    }
    private void alakiMethodAdded(){
        
    }
}
