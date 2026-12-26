package com.enterprise.retail.service;
import com.enterprise.retail.dto.request.LoginRequest;
import com.enterprise.retail.dto.response.AuthResponse;
public interface AuthService {AuthResponse login(LoginRequest request);AuthResponse register(LoginRequest request);}
