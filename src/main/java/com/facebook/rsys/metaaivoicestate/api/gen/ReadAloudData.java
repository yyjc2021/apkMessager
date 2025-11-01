package com.facebook.rsys.metaaivoicestate.api.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165597oP;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class ReadAloudData {
    public static InterfaceC881448s CONVERTER = S1J.A00(56);
    public static long sMcfTypeId;
    public final String conversationId;
    public final String messageId;
    public final Boolean pause;

    public ReadAloudData(String str, String str2, Boolean bool) {
        this.conversationId = str;
        this.messageId = str2;
        this.pause = bool;
    }

    public static native ReadAloudData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReadAloudData) {
                ReadAloudData readAloudData = (ReadAloudData) obj;
                String str = this.conversationId;
                String str2 = readAloudData.conversationId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.messageId;
                    String str4 = readAloudData.messageId;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    Boolean bool = this.pause;
                    Boolean bool2 = readAloudData.pause;
                    if (bool == null) {
                        if (bool2 != null) {
                            return false;
                        }
                    } else if (bool.equals(bool2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + C18P.A05(this.conversationId)) * 31) + C18P.A05(this.messageId)) * 31) + AbstractC93734aB.A02(this.pause);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ReadAloudData{conversationId=");
        sbA0k.append(this.conversationId);
        sbA0k.append(AbstractC165597oP.A00(124));
        sbA0k.append(this.messageId);
        sbA0k.append(",pause=");
        return AbstractC165637oT.A0v(this.pause, sbA0k);
    }
}
