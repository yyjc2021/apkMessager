package com.facebook.rsys.view.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class MessengerCallingModel {
    public static InterfaceC881448s CONVERTER = new C187028r1(91);
    public static long sMcfTypeId;
    public final boolean isInVideoCall;
    public final boolean isLinkBasedCall;

    public MessengerCallingModel(boolean z, boolean z2) {
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf == null || (boolValueOf = Boolean.valueOf(z2)) == null) {
            C1RM.A00(boolValueOf);
            throw C0RU.createAndThrow();
        }
        this.isInVideoCall = z;
        this.isLinkBasedCall = z2;
    }

    public static native MessengerCallingModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MessengerCallingModel) {
                MessengerCallingModel messengerCallingModel = (MessengerCallingModel) obj;
                if (this.isInVideoCall != messengerCallingModel.isInVideoCall || this.isLinkBasedCall != messengerCallingModel.isLinkBasedCall) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + (this.isInVideoCall ? 1 : 0)) * 31) + (this.isLinkBasedCall ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MessengerCallingModel{isInVideoCall=");
        sbA0k.append(this.isInVideoCall);
        sbA0k.append(",isLinkBasedCall=");
        return AbstractC165647oU.A0c(sbA0k, this.isLinkBasedCall);
    }
}
