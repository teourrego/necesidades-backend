package com.example.necesidades_backend.servicios;


import com.example.necesidades_backend.modelos.TipoApoyo;
import com.example.necesidades_backend.modelos.dto.TipoApoyoDTO;
import com.example.necesidades_backend.repositorios.ITipoApoyoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TipoApoyoServicio {

    @Autowired
    private ITipoApoyoRepositorio repositorio;

    public TipoApoyo registrarTipoApoyo(TipoApoyoDTO dto) {
        TipoApoyo tipo = new TipoApoyo();
        tipo.setNombre(dto.getNombre());
        tipo.setDescripcion(dto.getDescripcion());
        return repositorio.save(tipo);
    }
}
