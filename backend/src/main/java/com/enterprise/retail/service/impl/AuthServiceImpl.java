package com.enterprise.retail.service.impl;
import com.enterprise.retail.dto.request.LoginRequest;
import com.enterprise.retail.dto.response.AuthResponse;
import com.enterprise.retail.security.JwtService;
import com.enterprise.retail.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
@Service @RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
  private final JwtService jwtService;
  @Override public AuthResponse login(LoginRequest r){return new AuthResponse(jwtService.generate(r.username(),r.tenant()),r.tenant(),"TENANT_ADMIN");}
  @Override public AuthResponse register(LoginRequest r){return login(r);}
}
