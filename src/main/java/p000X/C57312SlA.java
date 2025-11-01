package p000X;

import java.util.Arrays;

/* renamed from: X.SlA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57312SlA {
    public boolean A00;
    public byte[] A01;
    public byte[] A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57312SlA) {
                C57312SlA c57312SlA = (C57312SlA) obj;
                if (this.A00 != c57312SlA.A00 || !C24750yX.areEqual(this.A01, c57312SlA.A01) || !C24750yX.areEqual(this.A02, c57312SlA.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = ((AbstractC56782gY.A02(this.A00) * 31) + AbstractC56225RyY.A0N(this.A01)) * 31;
        byte[] bArr = this.A02;
        return iA02 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BeginRegistrationKeys(valid=");
        sbA0k.append(this.A00);
        sbA0k.append(", opaqueL2=");
        AbstractC56225RyY.A1L(sbA0k, this.A01);
        sbA0k.append(", opaqueL2Sig=");
        return AbstractC22360AkL.A0t(Arrays.toString(this.A02), sbA0k);
    }
}
