package org.example;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlRootElement(name = "livro") // 4 usages
@XmlType(propOrder = {"titulo", "autor", "ano"})
public class BibliotecaManager {

    private String titulo; // 4 usages
    private String autor; // 4 usages
    private int ano; // 4 usages


    @XmlElement // no usages
    public String getTitulo() { return titulo; }

    @XmlElement // no usages
    public String getAutor() { return autor; }

    @XmlElement // no usages
    public int getAno() { return ano; }


    public void setTitulo(String titulo) { this.titulo = titulo; } // no usages
    public void setAutor(String autor) { this.autor = autor; } // no usages
    public void setAno(int ano) { this.ano = ano; } // no usages


    public BibliotecaManager() {} // no usages

    public BibliotecaManager(String titulo, String autor, int ano) { // 1 usage
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
    }

    @Override
    public String toString() {
        return String.format("Título: %s, Autor: %s, Ano: %d", titulo, autor, ano);
    }


}