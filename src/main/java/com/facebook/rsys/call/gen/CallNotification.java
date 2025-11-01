package com.facebook.rsys.call.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.C187028r1;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CallNotification {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(15);
    public static long sMcfTypeId;
    public final int notificationType;
    public final String userId;

    public CallNotification(String str, int i) {
        AbstractC165627oS.A1Q(str, i);
        this.userId = str;
        this.notificationType = i;
    }

    public static native CallNotification createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CallNotification) {
                CallNotification callNotification = (CallNotification) obj;
                if (!this.userId.equals(callNotification.userId) || this.notificationType != callNotification.notificationType) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.userId, 527) + this.notificationType;
    }

    public String toString() {
        return AbstractC10760Rg.A0J(this.notificationType, "CallNotification{userId=", this.userId, ",notificationType=", "}");
    }
}
