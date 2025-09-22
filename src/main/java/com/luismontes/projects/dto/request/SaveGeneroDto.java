package com.luismontes.projects.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author lfmontesc
 */
public record SaveGeneroDto(
        
        @Size(min = 4, max = 255, message = "{generic.size}")
        @NotBlank(message = "{generic.notblank}")
        String nombre,
        MultipartFile imagen
        
        
        )implements Serializable {}
