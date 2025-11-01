package com.facebook.rsys.transport.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AAP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C18P;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes4.dex */
public class UllcParams {
    public static InterfaceC881448s CONVERTER = new AAP(2);
    public static long sMcfTypeId;
    public final int audioTrackType;
    public final UllcEdgerayAddress edgerayAddress;
    public final String targetingTier;
    public final int videoTrackType;

    public UllcParams(String str, UllcEdgerayAddress ullcEdgerayAddress, int i, int i2) {
        C1RM.A00(Integer.valueOf(i));
        C1RM.A00(Integer.valueOf(i2));
        this.targetingTier = str;
        this.edgerayAddress = ullcEdgerayAddress;
        this.audioTrackType = i;
        this.videoTrackType = i2;
    }

    public static native UllcParams createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof UllcParams) {
                UllcParams ullcParams = (UllcParams) obj;
                String str = this.targetingTier;
                String str2 = ullcParams.targetingTier;
                if (str != null ? str.equals(str2) : str2 == null) {
                    UllcEdgerayAddress ullcEdgerayAddress = this.edgerayAddress;
                    UllcEdgerayAddress ullcEdgerayAddress2 = ullcParams.edgerayAddress;
                    if (ullcEdgerayAddress == null) {
                        if (ullcEdgerayAddress2 != null) {
                            return false;
                        }
                    } else if (ullcEdgerayAddress.equals(ullcEdgerayAddress2)) {
                    }
                    if (this.audioTrackType != ullcParams.audioTrackType || this.videoTrackType != ullcParams.videoTrackType) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((527 + C18P.A05(this.targetingTier)) * 31) + AbstractC93734aB.A02(this.edgerayAddress)) * 31) + this.audioTrackType) * 31) + this.videoTrackType;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UllcParams{targetingTier=");
        sbA0k.append(this.targetingTier);
        sbA0k.append(",edgerayAddress=");
        sbA0k.append(this.edgerayAddress);
        sbA0k.append(",audioTrackType=");
        sbA0k.append(this.audioTrackType);
        sbA0k.append(",videoTrackType=");
        sbA0k.append(this.videoTrackType);
        return C18O.A0n(sbA0k);
    }
}
