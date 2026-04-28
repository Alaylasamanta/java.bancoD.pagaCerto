package br.com.pagaCerto.model;


public class ContaPC extends Usuario{
    public int codigo;
    public String numeroConta;
    public String numeroAgencia;
    public String tipoConta;
    public String saldoConta;


    public ContaPC(int codigo,String cpf, String nome, String numeroConta, String numeroAgencia, String tipoConta, String saldoConta) {
       this.codigo = codigo;
        this.numeroConta = numeroConta;
        this.numeroAgencia = numeroAgencia;
        this.tipoConta = tipoConta;
        this.saldoConta = saldoConta;
    }

    public ContaPC() {

    }



    public int getCodigo() {return codigo;}
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNumeroConta() {return numeroConta;}
    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }
    public String getNumeroAgencia() {return numeroAgencia;}
    public void setNumeroAgencia(String numeroAgencia) {
        this.numeroAgencia = numeroAgencia;
    }
    public String getTipoConta() {return tipoConta;}
    public void setTipoConta(String tipoConta) {
        this.tipoConta = tipoConta;
    }
    public String getSaldoConta() {return saldoConta;}
    public void setSaldoConta(String saldoConta) {
        this.saldoConta = saldoConta;
    }


}
