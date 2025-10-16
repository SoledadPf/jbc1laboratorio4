package edu.cibertec.jbc2laboratorio4.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.NotBlank;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@NoArgsConstructor //Agrega el constructor sin argumentos
@AllArgsConstructor//Agregar el constructor con todos los argumentos
@Data//Agrega los  Get y Set de los atributos
public class UsuarioEntity {
    private Integer idUsuario;
    @Size(min=3, max=30, message="El tamaño tiene que estar entre 3 y 30")
    private String user;
    @NotBlank(message = "El password no puede estar vacio")
    @NotNull(message = "El password no puede estar nulo")
    @Size(min=6, max=8, message="El tamaño tiene que estar entre 6 y 8")
    private String password;
    @NotBlank(message = "El nombre no puede estar vacio")
    @NotNull(message = "El nombre no puede estar nulo")
    @Size(min=15, max=30, message="El tamaño tiene que estar entre 15 y 30")
    private String nombreCompleto;
    @NotBlank(message = "El correo no puede estar vacio")
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",
            message = "El formato del correo electrónico no es válido")
    private String correo;
    private byte[] foto;
}