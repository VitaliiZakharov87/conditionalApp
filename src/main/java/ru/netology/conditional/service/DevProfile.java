package ru.netology.conditional.service;

public class DevProfile implements SystemProfile {
    public static final String MSG_DEV = "Current profile is dev";
    @Override
    public String getProfile() {
        return MSG_DEV;
    }
}