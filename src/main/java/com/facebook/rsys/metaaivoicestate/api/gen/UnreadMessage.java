package com.facebook.rsys.metaaivoicestate.api.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165617oR;
import p000X.AbstractC36434HSp;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class UnreadMessage {
    public static InterfaceC881448s CONVERTER = S1J.A00(58);
    public static long sMcfTypeId;
    public final String messageText;
    public final String senderName;
    public final String threadName;
    public final long timestampMs;

    public UnreadMessage(String str, String str2, String str3, long j) {
        AbstractC165617oR.A1Y(str, str2, str3);
        AbstractC56225RyY.A16(j);
        this.threadName = str;
        this.senderName = str2;
        this.messageText = str3;
        this.timestampMs = j;
    }

    public static native UnreadMessage createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UnreadMessage) {
                UnreadMessage unreadMessage = (UnreadMessage) obj;
                if (!this.threadName.equals(unreadMessage.threadName) || !this.senderName.equals(unreadMessage.senderName) || !this.messageText.equals(unreadMessage.messageText) || this.timestampMs != unreadMessage.timestampMs) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.messageText, AnonymousClass001.A04(this.senderName, AnonymousClass001.A04(this.threadName, 527))) + C18O.A00(this.timestampMs);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UnreadMessage{threadName=");
        sbA0k.append(this.threadName);
        sbA0k.append(AbstractC36434HSp.A00(171));
        sbA0k.append(this.senderName);
        sbA0k.append(",messageText=");
        sbA0k.append(this.messageText);
        sbA0k.append(",timestampMs=");
        sbA0k.append(this.timestampMs);
        return C18O.A0n(sbA0k);
    }
}
