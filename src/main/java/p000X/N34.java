package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* loaded from: classes9.dex */
public final class N34 {
    public String A01 = XplatRemoteAsset.UNKNOWN;
    public boolean A02 = true;
    public String A00 = "";

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N34) {
                N34 n34 = (N34) obj;
                if (!C24750yX.areEqual(this.A01, n34.A01) || this.A02 != n34.A02 || !C24750yX.areEqual(this.A00, n34.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A00, AbstractC56782gY.A01(AbstractC93734aB.A03(this.A01), this.A02));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FxSurfaceToXpostEligibility(surface=");
        sbA0k.append(this.A01);
        sbA0k.append(", isEligible=");
        sbA0k.append(this.A02);
        sbA0k.append(", ineligibleReason=");
        return AbstractC22360AkL.A0t(this.A00, sbA0k);
    }
}
