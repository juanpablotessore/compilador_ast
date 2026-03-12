
import ast.Impresion;
import java_cup.runtime.ComplexSymbolFactory;
import java_cup.runtime.SymbolFactory;
import lexer.Lexer;
import parser.Parser;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Main {

    public static void main(String[] args) throws Exception {
        final FileReader entrada = new FileReader("./src/input_1.txt");
        final Lexer lexico = new Lexer(entrada);
        SymbolFactory sf = new ComplexSymbolFactory();
        final Parser parser= new Parser(lexico, sf);
        final Impresion impresion = (Impresion) parser.parse().value;
     
        try {
            PrintWriter grafico = new PrintWriter(new FileWriter("arbol.dot"));
            grafico.println(impresion.graficar());
            grafico.close();
            Process process = Runtime.getRuntime().exec(new String[]{"dot", "-Tpng", "arbol.dot", "-o", "arbol.png"});
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("AST generado exitosamente.");


        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
