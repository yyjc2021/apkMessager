package com.facebook.rsys.grid.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class GridGroupOptions {
    public static InterfaceC881448s CONVERTER = S1J.A00(40);
    public static long sMcfTypeId;
    public final String representativeParticipantId;

    public GridGroupOptions(String str) {
        this.representativeParticipantId = str;
    }

    public static native GridGroupOptions createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GridGroupOptions) {
                String str = this.representativeParticipantId;
                String str2 = ((GridGroupOptions) obj).representativeParticipantId;
                if (str != null ? !str.equals(str2) : str2 != null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 527 + C18P.A05(this.representativeParticipantId);
    }

    public String toString() {
        return AbstractC10760Rg.A0k("GridGroupOptions{representativeParticipantId=", this.representativeParticipantId, "}");
    }
}
