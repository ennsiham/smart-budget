package com.project.smartbudget.dto;

public class CategoryResponseDto {

    private Long id_categ;
    private String nameCateg;
    private String categType;

    public Long getId_categ() {
        return id_categ;
    }

    public void setId_categ(Long id_categ) {
        this.id_categ = id_categ;
    }

    public String getNameCateg() {
        return nameCateg;
    }

    public void setNameCateg(String nameCateg) {
        this.nameCateg = nameCateg;
    }

    public String getCategType() {
        return categType;
    }

    public void setCategType(String categType) {
        this.categType = categType;
    }
}
