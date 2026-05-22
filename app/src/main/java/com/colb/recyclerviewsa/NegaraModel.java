package com.colb.recyclerviewsa;

public class NegaraModel {
    private String nama, deskripsi, url;

    public NegaraModel()
    {
    }

    public NegaraModel(String nama, String deskripsi, String url)
    {
        this.nama = nama;
        this.deskripsi = deskripsi;
        this.url = url;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama)
    {
        this.nama = nama;
    }

    public String getDeskripsi()
    {
        return deskripsi;
    }

    public void setDeskripsi (String deskripsi)
    {
        this.deskripsi = deskripsi;
    }

    public String getUrl()
    {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}