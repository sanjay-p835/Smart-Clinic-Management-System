package com.smartclinic.dto;
public record ApiResponse(boolean success,String message,Object data) { public static ApiResponse ok(String m,Object d){return new ApiResponse(true,m,d);} public static ApiResponse error(String m){return new ApiResponse(false,m,null);} }
