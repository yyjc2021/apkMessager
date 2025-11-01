package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* loaded from: classes11.dex */
public final class S6S extends AbstractC57225SjC {
    public final TN6 A00;
    public final UBQ A01;

    public S6S(TN6 tn6) {
        C58657TaU c58657TaUA00 = null;
        this.A00 = tn6;
        long j = tn6.A06;
        if ((j >>> 32) != (j & KeyPairVersion.UINT32MAX) || j != tn6.A07 || j != tn6.A05 || j != tn6.A04) {
            c58657TaUA00 = C58657TaU.A00();
            c58657TaUA00.A7T(tn6);
        }
        this.A01 = c58657TaUA00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof S6S) && C24750yX.areEqual(this.A00, ((S6S) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
