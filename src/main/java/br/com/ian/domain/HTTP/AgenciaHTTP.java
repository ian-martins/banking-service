package br.com.ian.domain.HTTP;

public class AgenciaHTTP {

    private String nome;
    private String cnpj;
    private String razaoSocial;
    private SituacaoCadastral situacaoCadastral;
    
    public AgenciaHTTP() {
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getCnpj() {
        return cnpj;
    }
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    public String getRazaoSocial() {
        return razaoSocial;
    }
    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }
    public SituacaoCadastral getSituacaoCadastral() {
        return situacaoCadastral;
    }
    public void setSituacaoCadastral(SituacaoCadastral situacaoCadastral) {
        this.situacaoCadastral = situacaoCadastral;
    }

}
