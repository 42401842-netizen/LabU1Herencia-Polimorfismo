/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labu1herenciapolimorfismo;

/**
 *
 * @author xavis
 */
public class AudioLibro extends Media{
    //Campo privado sobre la duración en minutos
    private int duracion;
    //Constructor con 3 parámetros
    public AudioLibro(String titulo, String autor, int duracion) {
        super(titulo, autor);
        setDuracion(duracion);
    }
    
    //Getter y setter del campo específico
    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    //Se sobre escribe el método play
    @Override
    public void play(){
        System.out.println("Listening " + getTitulo() + " directed by " + getAutor() + ", Duration: " + duracion + " minutes");
    }
    
}
