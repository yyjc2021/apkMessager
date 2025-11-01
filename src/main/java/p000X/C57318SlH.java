package p000X;

import java.util.Arrays;

/* renamed from: X.SlH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57318SlH {
    public boolean A00;
    public byte[] A01;
    public byte[] A02;
    public byte[] A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57318SlH) {
                C57318SlH c57318SlH = (C57318SlH) obj;
                if (this.A00 != c57318SlH.A00 || !C24750yX.areEqual(this.A02, c57318SlH.A02) || !C24750yX.areEqual(this.A03, c57318SlH.A03) || !C24750yX.areEqual(this.A01, c57318SlH.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = ((((AbstractC56782gY.A02(this.A00) * 31) + AbstractC56225RyY.A0N(this.A02)) * 31) + AbstractC56225RyY.A0N(this.A03)) * 31;
        byte[] bArr = this.A01;
        return iA02 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BeginRegistrationKeys(valid=");
        sbA0k.append(this.A00);
        sbA0k.append(", opaqueR2=");
        AbstractC56225RyY.A1L(sbA0k, this.A02);
        sbA0k.append(", opaqueR2Sig=");
        AbstractC56225RyY.A1L(sbA0k, this.A03);
        sbA0k.append(", opaqueChallenge=");
        return AbstractC22360AkL.A0t(Arrays.toString(this.A01), sbA0k);
    }
}
