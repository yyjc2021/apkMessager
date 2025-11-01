package com.facebook.rsys.metaaivoicestate.api.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class ChatHistory {
    public static InterfaceC881448s CONVERTER = S1J.A00(53);
    public static long sMcfTypeId;
    public final ArrayList messages;

    public ChatHistory(ArrayList arrayList) {
        C1RM.A00(arrayList);
        this.messages = arrayList;
    }

    public static native ChatHistory createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChatHistory) {
            return this.messages.equals(((ChatHistory) obj).messages);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.messages, 527);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ChatHistory{messages=");
        return AbstractC165637oT.A0v(this.messages, sbA0k);
    }
}
