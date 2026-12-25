package ru.logos_it.OilSeller.service.Impl;

import ru.logos_it.OilSeller.service.AuthService;
import ru.logos_it.OilSeller.web.dto.auth.JwtRequest;
import ru.logos_it.OilSeller.web.dto.auth.JwtResponse;

public class AuthServiceImpl implements AuthService {

    @Override
    public JwtResponse login(JwtRequest loginRequest) {
        return null;
    }

    @Override
    public JwtResponse refresh(String refreshToken) {
        return null;
    }
}
