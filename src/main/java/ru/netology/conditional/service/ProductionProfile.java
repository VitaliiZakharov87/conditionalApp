package ru.netology.conditional.service;

public class ProductionProfile implements SystemProfile {
    public static final String MSG_PROD = "Current profile is production";
    @Override
    public String getProfile() {
        return MSG_PROD;
    }
}