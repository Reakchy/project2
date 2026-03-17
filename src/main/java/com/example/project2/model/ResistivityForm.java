package com.example.project2.model;

import java.util.HashMap;
import java.util.Map;

public class ResistivityForm {

    private static final Map<String, MetalData> METALS = new HashMap<>();

    static {
        METALS.put("copper", new MetalData("Медь", 0.0175, 0.0043));
        METALS.put("aluminum", new MetalData("Алюминий", 0.0280, 0.0040));
        METALS.put("iron", new MetalData("Железо", 0.1000, 0.0060));
        METALS.put("tungsten", new MetalData("Вольфрам", 0.0550, 0.0045));
        METALS.put("nichrome", new MetalData("Нихром", 1.1000, 0.0004));
        METALS.put("silver", new MetalData("Серебро", 0.0160, 0.0038));
    }

    private static class MetalData {
        String name;
        Double rho1;
        Double alpha;

        MetalData(String name, Double rho1, Double alpha) {
            this.name = name;
            this.rho1 = rho1;
            this.alpha = alpha;
        }
    }

    // Поля с значениями по умолчанию
    private String metal = "copper";
    private Double t1 = 20.0;
    private Double t2 = 100.0;
    private Double alpha = 0.0043;
    private Double rho1 = 0.0175;
    private Double length = 2.0;
    private Double diameterMm = 0.5;
    private Double r1;

    private Double rho2;
    private Double deltaRho;
    private Double percent;
    private Double dT;
    private Double k;
    private Double areaMm2;
    private Double r2;
    private String error;

    public ResistivityForm() {
        // Устанавливаем значения по умолчанию для меди
        MetalData defaultMetal = METALS.get("copper");
        if (defaultMetal != null) {
            this.rho1 = defaultMetal.rho1;
            this.alpha = defaultMetal.alpha;
        }
    }

    public static String[] getMetalCodes() {
        return METALS.keySet().toArray(new String[0]);
    }

    public static String getMetalName(String code) {
        MetalData data = METALS.get(code);
        return data != null ? data.name : code;
    }

    public void applyMetalData() {
        if (metal != null && !metal.isEmpty()) {
            MetalData data = METALS.get(metal);
            if (data != null) {
                this.rho1 = data.rho1;
                this.alpha = data.alpha;
            }
        }
    }

    public void calculate() {
        try {
            if (rho1 == null || alpha == null) {
                applyMetalData();
            }

            if (t1 == null || t2 == null || length == null || diameterMm == null || rho1 == null || alpha == null) {
                error = "Заполните все обязательные поля";
                return;
            }

            if (diameterMm <= 0) {
                error = "Диаметр должен быть больше 0";
                return;
            }

            if (length <= 0) {
                error = "Длина должна быть больше 0";
                return;
            }

            double radius = diameterMm / 2.0;
            areaMm2 = Math.PI * Math.pow(radius, 2);

            dT = t2 - t1;
            k = 1.0 + alpha * dT;
            rho2 = rho1 * k;
            deltaRho = rho2 - rho1;
            percent = (deltaRho / rho1) * 100.0;
            r1 = (rho1 * length) / areaMm2;
            r2 = (rho2 * length) / areaMm2;

            error = null;

        } catch (Exception e) {
            error = "Ошибка вычисления: " + e.getMessage();
        }
    }

    // Геттеры и сеттеры
    public String getMetal() { return metal; }
    public void setMetal(String metal) { this.metal = metal; }

    public Double getT1() { return t1; }
    public void setT1(Double t1) { this.t1 = t1; }

    public Double getT2() { return t2; }
    public void setT2(Double t2) { this.t2 = t2; }

    public Double getAlpha() { return alpha; }
    public void setAlpha(Double alpha) { this.alpha = alpha; }

    public Double getRho1() { return rho1; }
    public void setRho1(Double rho1) { this.rho1 = rho1; }

    public Double getLength() { return length; }
    public void setLength(Double length) { this.length = length; }

    public Double getDiameterMm() { return diameterMm; }
    public void setDiameterMm(Double diameterMm) { this.diameterMm = diameterMm; }

    public Double getR1() { return r1; }
    public void setR1(Double r1) { this.r1 = r1; }

    public Double getRho2() { return rho2; }
    public void setRho2(Double rho2) { this.rho2 = rho2; }

    public Double getDeltaRho() { return deltaRho; }
    public void setDeltaRho(Double deltaRho) { this.deltaRho = deltaRho; }

    public Double getPercent() { return percent; }
    public void setPercent(Double percent) { this.percent = percent; }

    public Double getDT() { return dT; }
    public void setDT(Double dT) { this.dT = dT; }

    public Double getK() { return k; }
    public void setK(Double k) { this.k = k; }

    public Double getAreaMm2() { return areaMm2; }
    public void setAreaMm2(Double areaMm2) { this.areaMm2 = areaMm2; }

    public Double getR2() { return r2; }
    public void setR2(Double r2) { this.r2 = r2; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
}