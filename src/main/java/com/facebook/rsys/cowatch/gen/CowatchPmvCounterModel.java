package com.facebook.rsys.cowatch.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;

/* loaded from: classes8.dex */
public class CowatchPmvCounterModel {
    public final int currentCount;
    public final String lastMediaId;
    public final String lastMediaSource;
    public final boolean needsUpdatePeer;

    public CowatchPmvCounterModel(String str, String str2, int i, boolean z) {
        AbstractC165627oS.A1S(Integer.valueOf(i), z);
        this.lastMediaId = str;
        this.lastMediaSource = str2;
        this.currentCount = i;
        this.needsUpdatePeer = z;
    }

    public static native CowatchPmvCounterModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchPmvCounterModel) {
                CowatchPmvCounterModel cowatchPmvCounterModel = (CowatchPmvCounterModel) obj;
                String str = this.lastMediaId;
                String str2 = cowatchPmvCounterModel.lastMediaId;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.lastMediaSource;
                    String str4 = cowatchPmvCounterModel.lastMediaSource;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    if (this.currentCount != cowatchPmvCounterModel.currentCount || this.needsUpdatePeer != cowatchPmvCounterModel.needsUpdatePeer) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((527 + C18P.A05(this.lastMediaId)) * 31) + AbstractC93734aB.A04(this.lastMediaSource)) * 31) + this.currentCount) * 31) + (this.needsUpdatePeer ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchPmvCounterModel{lastMediaId=");
        sbA0k.append(this.lastMediaId);
        sbA0k.append(",lastMediaSource=");
        sbA0k.append(this.lastMediaSource);
        sbA0k.append(",currentCount=");
        sbA0k.append(this.currentCount);
        sbA0k.append(",needsUpdatePeer=");
        return AbstractC165647oU.A0c(sbA0k, this.needsUpdatePeer);
    }
}
