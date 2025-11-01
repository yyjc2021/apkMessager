package com.facebook.rsys.codecavatarstatesync.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class ServerGeneratedVideoConfiguration {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(4);
    public static long sMcfTypeId;
    public final int codecAvatarModeState;
    public final int povModeState;

    public ServerGeneratedVideoConfiguration(int i, int i2) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        this.codecAvatarModeState = i;
        this.povModeState = i2;
    }

    public static native ServerGeneratedVideoConfiguration createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ServerGeneratedVideoConfiguration) {
                ServerGeneratedVideoConfiguration serverGeneratedVideoConfiguration = (ServerGeneratedVideoConfiguration) obj;
                if (this.codecAvatarModeState != serverGeneratedVideoConfiguration.codecAvatarModeState || this.povModeState != serverGeneratedVideoConfiguration.povModeState) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + this.codecAvatarModeState) * 31) + this.povModeState;
    }

    public String toString() {
        return AbstractC10760Rg.A0q("ServerGeneratedVideoConfiguration{codecAvatarModeState=", ",povModeState=", "}", this.codecAvatarModeState, this.povModeState);
    }
}
