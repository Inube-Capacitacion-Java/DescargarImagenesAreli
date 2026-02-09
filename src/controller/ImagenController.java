package controller;

import model.Imagen;
import service.ImagenService;

import java.util.ArrayList;
import java.util.List;

public class ImagenController {
    //Servicio que contiene la lógica de negocio para descargar imagenes
    private final ImagenService service;

    public ImagenController() {
        //Se crea una instancia del servicio.
        //El controlador NO hace la lógica, solo la delega.
        this.service = new ImagenService();
    }

    /**
     * Método del controlador encargado de controlar la descarga
     * de varias imagenes. Recibe los parámetros desde donde sea que se invoque (una UI, un endpoint, etc.)
     * @param apiUrL URL del API que devuelve una imagen por llamada
     * @param carpetaDestino Carpeta local donde se guardaran los archivos
     * @param cantidad Número de imágenes a descargar
     * */
    public void descargarVariasImagenes(String apiUrL, String carpetaDestino, int cantidad){
        // Se delega la lógica de descarga al servicio
        List<Imagen> imagenes = service.descargarVarias(apiUrL, carpetaDestino, cantidad);

        //Se muestra el total de imagenes descargadas
        System.out.println("Total de imágenes descargadas: " + imagenes.size());

        //Se imprimen los datos de cada imagen descargada
        //usando una referencia a método (::)
        imagenes.forEach(System.out::println);
    }
}
