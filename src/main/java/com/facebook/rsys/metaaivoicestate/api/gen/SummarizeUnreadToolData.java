package com.facebook.rsys.metaaivoicestate.api.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class SummarizeUnreadToolData {
    public static InterfaceC881448s CONVERTER = S1J.A00(57);
    public static long sMcfTypeId;
    public final ArrayList messages;
    public final String requestId;
    public final String turnId;

    public SummarizeUnreadToolData(String str, String str2, ArrayList arrayList) {
        C1RM.A00(arrayList);
        this.turnId = str;
        this.requestId = str2;
        this.messages = arrayList;
    }

    public static native SummarizeUnreadToolData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SummarizeUnreadToolData) {
                SummarizeUnreadToolData summarizeUnreadToolData = (SummarizeUnreadToolData) obj;
                String str = this.turnId;
                String str2 = summarizeUnreadToolData.turnId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.requestId;
                    String str4 = summarizeUnreadToolData.requestId;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    if (this.messages.equals(summarizeUnreadToolData.messages)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.messages, (((527 + C18P.A05(this.turnId)) * 31) + AbstractC93734aB.A04(this.requestId)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SummarizeUnreadToolData{turnId=");
        sbA0k.append(this.turnId);
        sbA0k.append(",requestId=");
        sbA0k.append(this.requestId);
        sbA0k.append(",messages=");
        return AbstractC165637oT.A0v(this.messages, sbA0k);
    }
}
