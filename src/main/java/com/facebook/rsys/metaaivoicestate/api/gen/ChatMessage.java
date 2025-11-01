package com.facebook.rsys.metaaivoicestate.api.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC56225RyY;
import p000X.AbstractC93734aB;
import p000X.C18M;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class ChatMessage {
    public static InterfaceC881448s CONVERTER = S1J.A00(54);
    public static long sMcfTypeId;
    public final String content;
    public final int role;

    public ChatMessage(int i, String str) {
        AbstractC56225RyY.A15(i);
        C1RM.A00(str);
        this.role = i;
        this.content = str;
    }

    public static native ChatMessage createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ChatMessage) {
                ChatMessage chatMessage = (ChatMessage) obj;
                if (this.role != chatMessage.role || !this.content.equals(chatMessage.content)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.content, (527 + this.role) * 31);
    }

    public String toString() {
        return AbstractC10760Rg.A0I(this.role, "ChatMessage{role=", C18M.A00(263), this.content, "}");
    }
}
