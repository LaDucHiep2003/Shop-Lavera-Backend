package com.example.shop_LAVERA.Service;

import com.example.shop_LAVERA.Model.Request.AuthRequest;
import com.example.shop_LAVERA.Model.Request.IntrospectRequest;
import com.example.shop_LAVERA.Model.Response.AuthResponse;
import com.example.shop_LAVERA.Model.Response.IntrospectResponse;
import com.nimbusds.jose.JOSEException;

import java.text.ParseException;

public interface AuthService {
    AuthResponse login(AuthRequest authRequest);
    IntrospectResponse introspect(IntrospectRequest introspectRequest) throws JOSEException, ParseException;
}
