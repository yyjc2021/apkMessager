package com.facebook.rsys.clienttransportmonitor.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class SocketStateStats {
    public static InterfaceC881448s CONVERTER = S1J.A00(7);
    public static long sMcfTypeId;
    public final long downlinkThrottlingEnabled;
    public final long open;
    public final long uplinkThrottlingEnabled;

    public SocketStateStats(long j, long j2, long j3) {
        Long lValueOf = Long.valueOf(j);
        if (lValueOf == null || (lValueOf = Long.valueOf(j2)) == null || (lValueOf = Long.valueOf(j3)) == null) {
            C1RM.A00(lValueOf);
            throw C0RU.createAndThrow();
        }
        this.open = j;
        this.downlinkThrottlingEnabled = j2;
        this.uplinkThrottlingEnabled = j3;
    }

    public static native SocketStateStats createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SocketStateStats) {
                SocketStateStats socketStateStats = (SocketStateStats) obj;
                if (this.open != socketStateStats.open || this.downlinkThrottlingEnabled != socketStateStats.downlinkThrottlingEnabled || this.uplinkThrottlingEnabled != socketStateStats.uplinkThrottlingEnabled) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.uplinkThrottlingEnabled, AnonymousClass002.A01(this.downlinkThrottlingEnabled, AnonymousClass002.A01(this.open, 527)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SocketStateStats{open=");
        sbA0k.append(this.open);
        sbA0k.append(",downlinkThrottlingEnabled=");
        sbA0k.append(this.downlinkThrottlingEnabled);
        sbA0k.append(",uplinkThrottlingEnabled=");
        sbA0k.append(this.uplinkThrottlingEnabled);
        return C18O.A0n(sbA0k);
    }
}
