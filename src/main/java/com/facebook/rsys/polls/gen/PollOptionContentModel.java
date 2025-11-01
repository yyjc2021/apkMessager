package com.facebook.rsys.polls.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.C187028r1;
import p000X.C18P;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class PollOptionContentModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(63);
    public static long sMcfTypeId;
    public final String text;

    public PollOptionContentModel(String str) {
        this.text = str;
    }

    public static native PollOptionContentModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PollOptionContentModel) {
                String str = this.text;
                String str2 = ((PollOptionContentModel) obj).text;
                if (str != null ? !str.equals(str2) : str2 != null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 527 + C18P.A05(this.text);
    }

    public String toString() {
        return AbstractC10760Rg.A0k("PollOptionContentModel{text=", this.text, "}");
    }
}
