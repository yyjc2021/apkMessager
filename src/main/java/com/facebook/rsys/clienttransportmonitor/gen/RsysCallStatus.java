package com.facebook.rsys.clienttransportmonitor.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class RsysCallStatus {
    public static InterfaceC881448s CONVERTER = new C187028r1(32);
    public static long sMcfTypeId;
    public final boolean inPip;
    public final int state;

    public RsysCallStatus(int i, boolean z) {
        Object objValueOf = Integer.valueOf(i);
        if (objValueOf == null || (objValueOf = Boolean.valueOf(z)) == null) {
            C1RM.A00(objValueOf);
            throw C0RU.createAndThrow();
        }
        this.state = i;
        this.inPip = z;
    }

    public static native RsysCallStatus createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof RsysCallStatus) {
                RsysCallStatus rsysCallStatus = (RsysCallStatus) obj;
                if (this.state != rsysCallStatus.state || this.inPip != rsysCallStatus.inPip) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + this.state) * 31) + (this.inPip ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RsysCallStatus{state=");
        sbA0k.append(this.state);
        sbA0k.append(",inPip=");
        return AbstractC165647oU.A0c(sbA0k, this.inPip);
    }
}
