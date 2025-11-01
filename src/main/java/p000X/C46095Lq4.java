package p000X;

import java.util.Arrays;

/* renamed from: X.Lq4 */
/* loaded from: classes9.dex */
public final class C46095Lq4 extends C0JW {

    /* renamed from: $t */
    public final int f2757$t = 1;
    public final long A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public C46095Lq4(String str, long j, String str2, byte[] bArr) {
        AbstractC165637oT.A11(1, str, str2, bArr);
        this.A02 = str;
        this.A03 = str2;
        this.A00 = j;
        this.A01 = bArr;
    }

    public boolean equals(Object obj) {
        C46095Lq4 c46095Lq4;
        if (this.f2757$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C46095Lq4)) {
                return false;
            }
            c46095Lq4 = (C46095Lq4) obj;
            if (c46095Lq4.f2757$t != 1 || !C24750yX.areEqual(this.A02, c46095Lq4.A02) || !C24750yX.areEqual(this.A03, c46095Lq4.A03) || this.A00 != c46095Lq4.A00) {
                return false;
            }
        } else {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C46095Lq4)) {
                return false;
            }
            c46095Lq4 = (C46095Lq4) obj;
            if (c46095Lq4.f2757$t != 0 || !C24750yX.areEqual(this.A02, c46095Lq4.A02) || this.A00 != c46095Lq4.A00 || !C24750yX.areEqual(this.A03, c46095Lq4.A03)) {
                return false;
            }
        }
        return C24750yX.areEqual(this.A01, c46095Lq4.A01);
    }

    public int hashCode() {
        int iA00;
        int iHashCode;
        int i = this.f2757$t;
        int iHashCode2 = this.A02.hashCode();
        if (i != 0) {
            iA00 = AbstractC22364AkP.A00(this.A00, AnonymousClass001.A04(this.A03, iHashCode2 * 31));
            iHashCode = Arrays.hashCode((byte[]) this.A01);
        } else {
            iA00 = (AbstractC22364AkP.A00(this.A00, iHashCode2 * 31) + C18P.A05(this.A03)) * 31;
            iHashCode = this.A01.hashCode();
        }
        return iA00 + iHashCode;
    }
}
