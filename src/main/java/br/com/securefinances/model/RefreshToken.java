package br.com.securefinances.model;


import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "refresh_tokens")
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String tokenHash;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(nullable = false)
    private Instant dataExpiracao;

    @Column(nullable = false)
    private boolean revogadoToken;

    public RefreshToken(String tokenHash, Usuario usuario, Instant dataExpiracao) {
        this.tokenHash = tokenHash;
        this.usuario = usuario;
        this.dataExpiracao = dataExpiracao;
        this.revogadoToken = false;
    }

    protected RefreshToken() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTokenHash() {
        return tokenHash;
    }

    public void setTokenHash(String tokenHash) {
        this.tokenHash = tokenHash;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Instant getDataExpiracao() {
        return dataExpiracao;
    }

    public void setDataExpiracao(Instant dataExpiracao) {
        this.dataExpiracao = dataExpiracao;
    }

    public boolean isRevogadoToken() {
        return revogadoToken;
    }

    public void setRevogadoToken(boolean revogadoToken) {
        this.revogadoToken = revogadoToken;
    }
}
