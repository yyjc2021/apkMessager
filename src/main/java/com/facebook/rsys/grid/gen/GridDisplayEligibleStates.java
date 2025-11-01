package com.facebook.rsys.grid.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class GridDisplayEligibleStates {
    public static InterfaceC881448s CONVERTER = new C187028r1(48);
    public static long sMcfTypeId;
    public final boolean isConnectedEligible;
    public final boolean isConnectingEligible;

    public GridDisplayEligibleStates(boolean z, boolean z2) {
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf == null || (boolValueOf = Boolean.valueOf(z2)) == null) {
            C1RM.A00(boolValueOf);
            throw C0RU.createAndThrow();
        }
        this.isConnectingEligible = z;
        this.isConnectedEligible = z2;
    }

    public static native GridDisplayEligibleStates createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GridDisplayEligibleStates) {
                GridDisplayEligibleStates gridDisplayEligibleStates = (GridDisplayEligibleStates) obj;
                if (this.isConnectingEligible != gridDisplayEligibleStates.isConnectingEligible || this.isConnectedEligible != gridDisplayEligibleStates.isConnectedEligible) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + (this.isConnectingEligible ? 1 : 0)) * 31) + (this.isConnectedEligible ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GridDisplayEligibleStates{isConnectingEligible=");
        sbA0k.append(this.isConnectingEligible);
        sbA0k.append(",isConnectedEligible=");
        return AbstractC165647oU.A0c(sbA0k, this.isConnectedEligible);
    }
}
