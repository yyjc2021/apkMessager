package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class MetaAiConnectState {
    public static InterfaceC881448s CONVERTER = S1J.A00(64);
    public static long sMcfTypeId;
    public final String modelTier;
    public final String selectedModel;

    public MetaAiConnectState(String str, String str2) {
        this.selectedModel = str;
        this.modelTier = str2;
    }

    public static native MetaAiConnectState createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiConnectState) {
                MetaAiConnectState metaAiConnectState = (MetaAiConnectState) obj;
                String str = this.selectedModel;
                String str2 = metaAiConnectState.selectedModel;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.modelTier;
                    String str4 = metaAiConnectState.modelTier;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + C18P.A05(this.selectedModel)) * 31) + AbstractC93734aB.A04(this.modelTier);
    }

    public String toString() {
        return AbstractC10760Rg.A12("MetaAiConnectState{selectedModel=", this.selectedModel, ",modelTier=", this.modelTier, "}");
    }
}
