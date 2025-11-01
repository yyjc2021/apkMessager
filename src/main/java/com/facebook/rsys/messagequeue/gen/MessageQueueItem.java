package com.facebook.rsys.messagequeue.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C187028r1;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class MessageQueueItem {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(58);
    public static long sMcfTypeId;
    public final int expiryTimeMsec;

    /* renamed from: id */
    public final int f3816id;
    public final McfReference message;

    public MessageQueueItem(int i, int i2, McfReference mcfReference) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        C1RM.A00(mcfReference);
        this.f3816id = i;
        this.expiryTimeMsec = i2;
        this.message = mcfReference;
    }

    public static native MessageQueueItem createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessageQueueItem) {
                MessageQueueItem messageQueueItem = (MessageQueueItem) obj;
                if (this.f3816id != messageQueueItem.f3816id || this.expiryTimeMsec != messageQueueItem.expiryTimeMsec || !this.message.equals(messageQueueItem.message)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.message, (((527 + this.f3816id) * 31) + this.expiryTimeMsec) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MessageQueueItem{id=");
        sbA0k.append(this.f3816id);
        sbA0k.append(",expiryTimeMsec=");
        sbA0k.append(this.expiryTimeMsec);
        sbA0k.append(",message=");
        return AbstractC165637oT.A0v(this.message, sbA0k);
    }
}
