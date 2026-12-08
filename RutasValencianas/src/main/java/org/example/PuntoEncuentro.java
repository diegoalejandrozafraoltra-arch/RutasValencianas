package org.example;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;


//Clase embebible hacia excursión (o hacia cualquier otra) el punto de encuentro no tiene sentido que exista en caso de no haber una excursión
//pero en excursión SÍ hace falta un punto de encuentro

@Getter
@Setter
@AllArgsConstructor
@ToString
@Embeddable
public class PuntoEncuentro {

    //Direccion del punto de encuentro
    private String direccion;

    //Municipio donde se encuentra
    private String localidad;

    //Código postal
    private String codigoPostal;

    //Este no lo pongo con lombok ya que como debe de ser protected, no sé si lombok protected también o solamente public
    protected PuntoEncuentro() {}




}
