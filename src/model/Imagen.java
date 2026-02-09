//Paquete al que pertenece esta clase
package model;

//Importamos la clase UUID para generar identificadores únicos
import java.util.UUID;

//Definición de la clase Imagen
public class Imagen {

    //Atributos privados (encapsulados) de la clase
    private String id; // Identificador único de la imagen
    private String url; // URL donde se encuentra almacenada la imagen
    private String nombreArchivo; // Nombre del archivo de la imagen

    /**
    *Constructor de la clase Imagen.
    *Este metodo se ejecuta al crear un nuevo objeto Imagen
    *
    * @param url direccion donde está almacenada la imagen
    * @param nombreArchivo nombre del archivo de la imagen
    * */

    public Imagen(String url, String nombreArchivo)
        //Genera un identficador unico UUID de manera automatica
    {
        this.id = UUID.randomUUID().toString();
        this.url = url;
        this.nombreArchivo = nombreArchivo;
    }

    //Metodos "getter" para acceder a los atributos privados
    //Devuelve el identificador unico de la imagen
    public String getId() {return id;}

    //Devuelve el URL de la imagen
    public String getUrl() {return url;}

    //Devuelve el nombre del archivo de la imagen
    public String getNombreArchivo() {return nombreArchivo;}

    /**
     * Sobreescribe el metodo toString de la clase Object.
     * Permite mostrar la información completa del objeto Imagen en formato*/

    @Override
    public String toString() {
        return "Imagen{" + "id='" + id +'\''+ ", url=' " +url + '\'' +
                ", nombreArchivo ='"+nombreArchivo+'\''+
                '}';
    }



}
