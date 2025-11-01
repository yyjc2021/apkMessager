package com.facebook.rsys.transport.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C1RM;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class UllcEdgerayAddress {
    public static InterfaceC881448s CONVERTER = S1J.A00(101);
    public static long sMcfTypeId;

    /* renamed from: ip */
    public final String f3820ip;
    public final long port;

    public UllcEdgerayAddress(String str, long j) {
        C1RM.A00(str);
        AbstractC56225RyY.A16(j);
        this.f3820ip = str;
        this.port = j;
    }

    public static native UllcEdgerayAddress createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UllcEdgerayAddress) {
                UllcEdgerayAddress ullcEdgerayAddress = (UllcEdgerayAddress) obj;
                if (!this.f3820ip.equals(ullcEdgerayAddress.f3820ip) || this.port != ullcEdgerayAddress.port) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.f3820ip, 527) + C18O.A00(this.port);
    }

    public String toString() {
        return AbstractC10760Rg.A11("UllcEdgerayAddress{ip=", this.f3820ip, ",port=", "}", this.port);
    }
}
