package br.com.pagaCerto.exception;

public class EntidadeNaoEncontradaException  extends Exception {
    public EntidadeNaoEncontradaException(){
    }

    public EntidadeNaoEncontradaException(String mensagem){
        super(mensagem);
    }
}
