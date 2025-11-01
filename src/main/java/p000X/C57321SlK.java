package p000X;

import java.util.Arrays;

/* renamed from: X.SlK, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57321SlK {
    public int A00;
    public boolean A01;
    public byte[] A02;
    public byte[] A03;
    public byte[] A04;
    public byte[] A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57321SlK) {
                C57321SlK c57321SlK = (C57321SlK) obj;
                if (this.A01 != c57321SlK.A01 || !C24750yX.areEqual(this.A02, c57321SlK.A02) || !C24750yX.areEqual(this.A05, c57321SlK.A05) || !C24750yX.areEqual(this.A03, c57321SlK.A03) || !C24750yX.areEqual(this.A04, c57321SlK.A04) || this.A00 != c57321SlK.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA02 = ((((((AbstractC56782gY.A02(this.A01) * 31) + AbstractC56225RyY.A0N(this.A02)) * 31) + AbstractC56225RyY.A0N(this.A05)) * 31) + AbstractC56225RyY.A0N(this.A03)) * 31;
        byte[] bArr = this.A04;
        return ((iA02 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FleetKeyBundleFields(valid=");
        sbA0k.append(this.A01);
        sbA0k.append(", fleetKeyList=");
        AbstractC56225RyY.A1L(sbA0k, this.A02);
        sbA0k.append(", fleetKeyListSignatureMessage=");
        AbstractC56225RyY.A1L(sbA0k, this.A05);
        sbA0k.append(", fleetKeyListSignature1=");
        AbstractC56225RyY.A1L(sbA0k, this.A03);
        sbA0k.append(", fleetKeyListSignature2=");
        AbstractC56225RyY.A1L(sbA0k, this.A04);
        sbA0k.append(", bundleVersion=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
