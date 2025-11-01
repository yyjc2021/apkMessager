package com.facebook.quicklog.healthcounters.data;

import p000X.AbstractC10760Rg;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class HealthCounterKey {
    public static final int Dropped = 3;
    public static final int End = 2;
    public static final HealthCounterKey INSTANCE = new HealthCounterKey();
    public static final int LogToFalco = 4;
    public static final int Sampled = 1;
    public static final int Start = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int fromName(String str) {
        C24750yX.A0G(str, 0);
        switch (str.hashCode()) {
            case -1206892098:
                if (str.equals("LogToFalco")) {
                    return 4;
                }
                break;
            case -765470758:
                if (str.equals("Sampled")) {
                    return 1;
                }
                break;
            case -704577632:
                if (str.equals("Dropped")) {
                    return 3;
                }
                break;
            case 69819:
                if (str.equals("End")) {
                    return 2;
                }
                break;
            case 80204866:
                if (str.equals("Start")) {
                    return 0;
                }
                break;
        }
        throw AbstractC10760Rg.A04("Invalid value: ", str);
    }

    public final String getName(int i) {
        if (i == 0) {
            return "Start";
        }
        if (i == 1) {
            return "Sampled";
        }
        if (i == 2) {
            return "End";
        }
        if (i == 3) {
            return "Dropped";
        }
        if (i == 4) {
            return "LogToFalco";
        }
        throw AbstractC10760Rg.A03("Invalid value: ", i);
    }
}
