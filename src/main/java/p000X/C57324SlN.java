package p000X;

import java.util.Arrays;

/* renamed from: X.SlN, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57324SlN {
    public boolean A00;
    public byte[] A01;
    public byte[] A02;
    public byte[] A03;
    public byte[] A04;
    public byte[] A05;
    public byte[] A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57324SlN) {
                C57324SlN c57324SlN = (C57324SlN) obj;
                if (this.A00 != c57324SlN.A00 || !C24750yX.areEqual(this.A03, c57324SlN.A03) || !C24750yX.areEqual(this.A04, c57324SlN.A04) || !C24750yX.areEqual(this.A05, c57324SlN.A05) || !C24750yX.areEqual(this.A06, c57324SlN.A06) || !C24750yX.areEqual(this.A01, c57324SlN.A01) || !C24750yX.areEqual(this.A02, c57324SlN.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = ((((((((((AbstractC56782gY.A02(this.A00) * 31) + AbstractC56225RyY.A0N(this.A03)) * 31) + AbstractC56225RyY.A0N(this.A04)) * 31) + AbstractC56225RyY.A0N(this.A05)) * 31) + AbstractC56225RyY.A0N(this.A06)) * 31) + AbstractC56225RyY.A0N(this.A01)) * 31;
        byte[] bArr = this.A02;
        return iA02 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InitRegistrationPublicKeys(valid=");
        sbA0k.append(this.A00);
        sbA0k.append(", islandRsaPub=");
        AbstractC56225RyY.A1L(sbA0k, this.A03);
        sbA0k.append(", islandRsaPubSignature=");
        AbstractC56225RyY.A1L(sbA0k, this.A04);
        sbA0k.append(", opaquePub=");
        AbstractC56225RyY.A1L(sbA0k, this.A05);
        sbA0k.append(", opaquePubSignature=");
        AbstractC56225RyY.A1L(sbA0k, this.A06);
        sbA0k.append(", islandEd25519Pub=");
        AbstractC56225RyY.A1L(sbA0k, this.A01);
        sbA0k.append(", islandEd25519PubSignature=");
        return AbstractC22360AkL.A0t(Arrays.toString(this.A02), sbA0k);
    }
}
