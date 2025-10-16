package org.example;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "biblioteca") // 9 usages
public class Biblioteca {

    private List<Livro> livros = new ArrayList<>(); // 2 usages

    @XmlElementWrapper(name = "livros") // 4 usages
    @XmlElement(name = "livro")
    public List<Livro> getLivros() {
        return livros;
    }

    public void setLivros(List<Livro> livros) { // no usages
        this.livros = livros;
    }
}