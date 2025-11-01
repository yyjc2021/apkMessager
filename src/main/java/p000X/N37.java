package p000X;

import kotlinx.serialization.Serializable;
import libraries.zero.capi.DetectedCarrierCacheEntry$Companion;
import libraries.zero.time.MillisecsSinceBoot;

@Serializable
/* loaded from: classes9.dex */
public final class N37 {
    public static final DetectedCarrierCacheEntry$Companion Companion = new DetectedCarrierCacheEntry$Companion();
    public int A00;
    public String A01;
    public MillisecsSinceBoot A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N37) {
                N37 n37 = (N37) obj;
                if (!C24750yX.areEqual(this.A01, n37.A01) || this.A00 != n37.A00 || !C24750yX.areEqual(this.A02, n37.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, (AbstractC93734aB.A03(this.A01) + this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DetectedCarrierCacheEntry(networkKey=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC36434HSp.A00(145));
        sbA0k.append(this.A00);
        sbA0k.append(", lastVerifiedTime=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
