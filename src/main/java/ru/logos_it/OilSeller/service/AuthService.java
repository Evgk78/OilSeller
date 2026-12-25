package ru.logos_it.OilSeller.service;

import ru.logos_it.OilSeller.web.dto.auth.JwtRequest;
import ru.logos_it.OilSeller.web.dto.auth.JwtResponse;

public interface AuthService {

    JwtResponse login(JwtRequest loginRequest);

    JwtResponse refresh(String refreshToken);
}
