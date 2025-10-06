/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package capaLogica;

/**
 *
 * @author Manu
 */
public class Inasistencia {
    private int id_docente;
    private int id_adscripto;
    private int diainicio;
    private int mesinicio;
    private int horainicio;
    private int minutoinicio;
    private int diafin;
    private int mesfin;
    private int horafin;
    private int minutofin;
    private int justificada;
    private String motivo;

    public Inasistencia(int docente, int creador, int dia_inicio, int mes_inicio, int hora_inicio, int minuto_inicio, int dia_fin, int mes_fin, int hora_fin, int minuto_fin, int justificada, String motivo) {
        this.id_adscripto=creador;
        this.id_docente=docente;
        this.diainicio = dia_inicio;
        this.mesinicio = mes_inicio;
        this.horainicio = hora_inicio;
        this.minutoinicio = minuto_inicio;
        this.diafin = dia_fin;
        this.mesfin = mes_fin;
        this.horafin = hora_fin;
        this.minutofin = minuto_fin;
        this.justificada = justificada;
        setMotivo(motivo);
    }

    public int getDocente() {
        return id_docente;
    }

    public void setDocente(int docente) {
        this.id_docente=docente;
    }

    public int getAdscripto() {
        return id_adscripto;
    }

    public void setAdscripto(int creador) {
        this.id_adscripto = creador;
    }

    public int getDiainicio() {
        return diainicio;
    }

    public void setDiainicio(int dia_inicio) {
        this.diainicio = dia_inicio;
    }

    public int getMesinicio() {
        return mesinicio;
    }

    public void setMesinicio(int mes_inicio) {
        this.mesinicio = mes_inicio;
    }

    public int getHorainicio() {
        return horainicio;
    }

    public void setHorainicio(int hora_inicio) {
        this.horainicio = hora_inicio;
    }

    public int getMinutoinicio() {
        return minutoinicio;
    }

    public void setMinutoinicio(int minuto_inicio) {
        this.minutoinicio = minuto_inicio;
    }

    public int getDiafin() {
        return diafin;
    }

    public void setDiafin(int dia_fin) {
        this.diafin = dia_fin;
    }

    public int getMesfin() {
        return mesfin;
    }

    public void setMesfin(int mes_fin) {
        this.mesfin = mes_fin;
    }

    public int getHorafin() {
        return horafin;
    }

    public void setHorafin(int hora_fin) {
        this.horafin = hora_fin;
    }

    public int getMinutofin() {
        return minutofin;
    }

    public void setMinutofin(int minuto_fin) {
        this.minutofin = minuto_fin;
    }

    public int getJustificada() {
        return justificada;
    }

    public void setJustificada(int justificada) {
        this.justificada = justificada;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo.toUpperCase();
    }
    
    
}
