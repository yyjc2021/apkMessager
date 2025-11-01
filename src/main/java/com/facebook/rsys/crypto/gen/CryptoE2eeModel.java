package com.facebook.rsys.crypto.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class CryptoE2eeModel {
    public static InterfaceC881448s CONVERTER = new C187028r1(34);
    public static long sMcfTypeId;
    public final int mode;
    public final ArrayList participantIdentities;

    public CryptoE2eeModel(int i, ArrayList arrayList) {
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null) {
            C1RM.A00(numValueOf);
        } else {
            if (arrayList != null) {
                this.mode = i;
                this.participantIdentities = arrayList;
                return;
            }
            C1RM.A00(arrayList);
        }
        throw C0RU.createAndThrow();
    }

    public static native CryptoE2eeModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CryptoE2eeModel) {
                CryptoE2eeModel cryptoE2eeModel = (CryptoE2eeModel) obj;
                if (this.mode != cryptoE2eeModel.mode || !this.participantIdentities.equals(cryptoE2eeModel.participantIdentities)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.participantIdentities, (527 + this.mode) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CryptoE2eeModel{mode=");
        sbA0k.append(this.mode);
        sbA0k.append(",participantIdentities=");
        return AbstractC165637oT.A0v(this.participantIdentities, sbA0k);
    }
}
