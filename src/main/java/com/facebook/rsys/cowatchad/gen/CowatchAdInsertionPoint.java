package com.facebook.rsys.cowatchad.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC36434HSp;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class CowatchAdInsertionPoint {
    public static InterfaceC881448s CONVERTER = S1J.A00(32);
    public static long sMcfTypeId;
    public final String mediaID;
    public final long minDurationMs;
    public final long startTimeMs;

    public CowatchAdInsertionPoint(String str, long j, long j2) {
        C1RM.A00(str);
        AbstractC165647oU.A0m(j, j2);
        this.mediaID = str;
        this.startTimeMs = j;
        this.minDurationMs = j2;
    }

    public static native CowatchAdInsertionPoint createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchAdInsertionPoint) {
                CowatchAdInsertionPoint cowatchAdInsertionPoint = (CowatchAdInsertionPoint) obj;
                if (!this.mediaID.equals(cowatchAdInsertionPoint.mediaID) || this.startTimeMs != cowatchAdInsertionPoint.startTimeMs || this.minDurationMs != cowatchAdInsertionPoint.minDurationMs) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.minDurationMs, AnonymousClass002.A01(this.startTimeMs, AnonymousClass001.A04(this.mediaID, 527)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchAdInsertionPoint{mediaID=");
        sbA0k.append(this.mediaID);
        sbA0k.append(AbstractC36434HSp.A00(172));
        sbA0k.append(this.startTimeMs);
        sbA0k.append(",minDurationMs=");
        sbA0k.append(this.minDurationMs);
        return C18O.A0n(sbA0k);
    }
}
