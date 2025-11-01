package com.facebook.rsys.voiceads.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class VoiceAdsModel {
    public static InterfaceC881448s CONVERTER = S1J.A00(121);
    public static long sMcfTypeId;
    public final String adId;

    public VoiceAdsModel(String str) {
        C1RM.A00(str);
        this.adId = str;
    }

    public static native VoiceAdsModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VoiceAdsModel) {
            return this.adId.equals(((VoiceAdsModel) obj).adId);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.adId, 527);
    }

    public String toString() {
        return AbstractC10760Rg.A0k("VoiceAdsModel{adId=", this.adId, "}");
    }
}
