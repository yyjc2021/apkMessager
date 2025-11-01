package com.facebook.rsys.metaaivoicestate.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93734aB;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class PromptData {
    public static InterfaceC881448s CONVERTER = S1J.A00(68);
    public static long sMcfTypeId;
    public final String text;

    public PromptData(String str) {
        C1RM.A00(str);
        this.text = str;
    }

    public static native PromptData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PromptData) {
            return this.text.equals(((PromptData) obj).text);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.text, 527);
    }

    public String toString() {
        return AbstractC10760Rg.A0k("PromptData{text=", this.text, "}");
    }
}
