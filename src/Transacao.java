import java.text.SimpleDateFormat;
import java.util.Date;
import java.lang.String;

public class Transacao {
    private String descricao;
    private double valor;
    private String tipo;
    private final Date data;

    public Transacao(String descricao, double valor, String tipo) {
        this.descricao = descricao;
        this.valor = valor;
        this.tipo = tipo;
        this.data = new Date();
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }
    public Date getData(){
        return data;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Tipo: " + tipo + ", Descrição: " + descricao + ", Valor: R$" + String.format("%.2f", valor) + " Data: " + getDataFormatada();
    }
    public String getDataFormatada(){
        SimpleDateFormat formatador = new SimpleDateFormat("dd/MM/yyyy 'às' HH:mm:ss");
        return formatador.format(this.data);
    }
}