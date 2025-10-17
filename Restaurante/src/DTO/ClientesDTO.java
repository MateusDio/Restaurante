
package DTO;


public class ClientesDTO {
    String nome, email , telefone;
    int id_cliente;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

  

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    @Override
    public String toString() {
        return "ClientesDTO{" + "nome=" + nome + ", email=" + email + ", telefone=" + telefone + ", id_cliente=" + id_cliente + '}';
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}


