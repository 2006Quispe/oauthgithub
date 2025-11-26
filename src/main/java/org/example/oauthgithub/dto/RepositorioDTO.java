package org.example.oauthgithub.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RepositorioDTO {

    @JsonProperty("name")
    private String nombre;

    @JsonProperty("description")
    private String descripcion;

    @JsonProperty("html_url")
    private String url;

    @JsonProperty("language")
    private String lenguaje;

    @JsonProperty("stargazers_count")
    private Integer estrellas;

    public RepositorioDTO() {
    }

    public RepositorioDTO(String nombre, String descripcion, String url,
                          String lenguaje, Integer estrellas) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.url = url;
        this.lenguaje = lenguaje;
        this.estrellas = estrellas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getLenguaje() {
        return lenguaje;
    }

    public void setLenguaje(String lenguaje) {
        this.lenguaje = lenguaje;
    }

    public Integer getEstrellas() {
        return estrellas;
    }

    public void setEstrellas(Integer estrellas) {
        this.estrellas = estrellas;
    }
}