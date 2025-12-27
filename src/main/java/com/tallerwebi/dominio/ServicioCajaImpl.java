package com.tallerwebi.dominio;

import com.tallerwebi.presentacion.CajaDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServicioCajaImpl implements ServicioCaja{

    @Override
    public List<CajaDto> obtener() {
            return new ArrayList<CajaDto>();
    }
}
