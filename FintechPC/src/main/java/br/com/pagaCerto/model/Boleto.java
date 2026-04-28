package br.com.pagaCerto.model;
import java.util.Date;

public class Boleto {
    public int codigo;
    public Date dataPagamento;
    public String descrição;
    public String valorBoleto;
    public String tipoBoleto;


    public Boleto(int codigo,Date dataPagamento, String descricao, String valorBoleto, String tipoBoleto) {
        this.codigo = codigo;
        this.dataPagamento = dataPagamento;
        this.descrição =  descricao;
        this.valorBoleto = valorBoleto;
        this.tipoBoleto = tipoBoleto;
    }

    public int getCodigo() {return codigo;}
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Date getDataPagamento() {return dataPagamento;}
    public void setDataPagamento(Date dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public String getDescrição() {return descrição;}
    public void setDescrição(String descrição) {
        this.descrição = descrição;
    }
    public String getValorBoleto() {return valorBoleto;}
    public void setValorBoleto(String valorBoleto) {
        this.valorBoleto = valorBoleto;
    }

    public String getTipoBoleto() {return tipoBoleto;}
    public void setTipoBoleto(String tipoBoleto) {
        this.tipoBoleto = tipoBoleto;
    }


}
