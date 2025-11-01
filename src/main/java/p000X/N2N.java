package p000X;

import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class N2N {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public N2N(String str, String str2, String str3, String str4, String str5) {
        boolean z;
        C2N6.A07(str, "linkHash");
        this.A00 = str;
        this.A01 = str2;
        C2N6.A07(str3, "linkType");
        this.A02 = str3;
        this.A03 = str4;
        this.A04 = str5;
        if (!AbstractC29281Ij.A0A(str3)) {
            z = AbstractC29281Ij.A0A(this.A00) ? false : true;
        }
        Preconditions.checkArgument(z, "linkType and linkHash should not be null or empty");
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof N2N) {
                N2N n2n = (N2N) obj;
                if (!C24750yX.areEqual(this.A00, n2n.A00) || !C24750yX.areEqual(this.A01, n2n.A01) || !C24750yX.areEqual(this.A02, n2n.A02) || !C24750yX.areEqual(this.A03, n2n.A03) || !C24750yX.areEqual(this.A04, n2n.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A04, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, C2N6.A03(this.A00)))));
    }
}
