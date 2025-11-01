package com.facebook.realtime.config;

import p000X.InterfaceC93444Ze;

/* loaded from: classes3.dex */
public class RealtimeConfigSourceProxy {
    public final InterfaceC93444Ze mConfigSource;

    public RealtimeConfigSourceProxy(InterfaceC93444Ze interfaceC93444Ze) {
        this.mConfigSource = interfaceC93444Ze;
    }

    public boolean getGlobalBool(String str, boolean z) {
        return this.mConfigSource.AqI(str, z);
    }

    public double getGlobalDouble(String str, double d) {
        return d;
    }

    public int getGlobalInt(String str, int i) {
        return this.mConfigSource.AqJ(str, i);
    }

    public String getGlobalString(String str, String str2) {
        return this.mConfigSource.AqK(str, str2);
    }

    public boolean getLiveConfigBool(String str, String str2, boolean z) {
        return this.mConfigSource.Ac3(str, str2, z);
    }

    public double getLiveConfigDouble(String str, String str2, double d) {
        return this.mConfigSource.AkP(str, str2, d);
    }

    public int getLiveConfigInt(String str, String str2, int i) {
        return this.mConfigSource.Att(str, str2, i);
    }

    public String getLiveConfigString(String str, String str2, String str3) {
        return this.mConfigSource.BGN(str, str2, str3);
    }
}
