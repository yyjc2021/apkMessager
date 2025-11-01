package com.facebook.rsys.cowatchad.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18P;
import p000X.C1RM;
import p000X.C36502HVw;
import p000X.InterfaceC881448s;

/* loaded from: classes8.dex */
public class CowatchAdModel {
    public static InterfaceC881448s CONVERTER = new C36502HVw(15);
    public static long sMcfTypeId;
    public final CowatchAdBreak adBreak;
    public final boolean canPlayAds;
    public final CowatchAd currentAd;
    public final ArrayList insertionPoints;
    public final String mediaID;

    public CowatchAdModel(boolean z, String str, ArrayList arrayList, CowatchAdBreak cowatchAdBreak, CowatchAd cowatchAd) {
        AbstractC165607oQ.A1W(z);
        C1RM.A00(arrayList);
        this.canPlayAds = z;
        this.mediaID = str;
        this.insertionPoints = arrayList;
        this.adBreak = cowatchAdBreak;
        this.currentAd = cowatchAd;
    }

    public static native CowatchAdModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CowatchAdModel) {
                CowatchAdModel cowatchAdModel = (CowatchAdModel) obj;
                if (this.canPlayAds == cowatchAdModel.canPlayAds) {
                    String str = this.mediaID;
                    String str2 = cowatchAdModel.mediaID;
                    if (str != null ? str.equals(str2) : str2 == null) {
                        if (this.insertionPoints.equals(cowatchAdModel.insertionPoints)) {
                            CowatchAdBreak cowatchAdBreak = this.adBreak;
                            CowatchAdBreak cowatchAdBreak2 = cowatchAdModel.adBreak;
                            if (cowatchAdBreak == null) {
                                if (cowatchAdBreak2 != null) {
                                    return false;
                                }
                            } else if (cowatchAdBreak.equals(cowatchAdBreak2)) {
                            }
                            CowatchAd cowatchAd = this.currentAd;
                            CowatchAd cowatchAd2 = cowatchAdModel.currentAd;
                            if (cowatchAd == null) {
                                if (cowatchAd2 != null) {
                                    return false;
                                }
                            } else if (cowatchAd.equals(cowatchAd2)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.insertionPoints, (((527 + (this.canPlayAds ? 1 : 0)) * 31) + C18P.A05(this.mediaID)) * 31) + AnonymousClass001.A00(this.adBreak)) * 31) + AbstractC93734aB.A02(this.currentAd);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CowatchAdModel{canPlayAds=");
        sbA0k.append(this.canPlayAds);
        sbA0k.append(",mediaID=");
        sbA0k.append(this.mediaID);
        sbA0k.append(",insertionPoints=");
        sbA0k.append(this.insertionPoints);
        sbA0k.append(",adBreak=");
        sbA0k.append(this.adBreak);
        sbA0k.append(",currentAd=");
        return AbstractC165637oT.A0v(this.currentAd, sbA0k);
    }
}
