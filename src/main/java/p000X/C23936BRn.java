package p000X;

import java.util.List;

/* renamed from: X.BRn */
/* loaded from: classes6.dex */
public final class C23936BRn extends C0JW {
    public final BSQ A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final List A06;
    public final boolean A07;

    public C23936BRn(BSQ bsq, String str, String str2, String str3, String str4, String str5, List list, boolean z) {
        this.A01 = str;
        this.A05 = str2;
        this.A04 = str3;
        this.A03 = str4;
        this.A07 = z;
        this.A02 = str5;
        this.A00 = bsq;
        this.A06 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23936BRn) {
                C23936BRn c23936BRn = (C23936BRn) obj;
                if (!C24750yX.areEqual(this.A01, c23936BRn.A01) || !C24750yX.areEqual(this.A05, c23936BRn.A05) || !C24750yX.areEqual(this.A04, c23936BRn.A04) || !C24750yX.areEqual(this.A03, c23936BRn.A03) || this.A07 != c23936BRn.A07 || !C24750yX.areEqual(this.A02, c23936BRn.A02) || !C24750yX.areEqual(this.A00, c23936BRn.A00) || !C24750yX.areEqual(this.A06, c23936BRn.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A06, (((AbstractC56782gY.A01(((((((C18P.A05(this.A01) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A03)) * 31 * 31, this.A07) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A02(this.A00)) * 31);
    }

    public C23936BRn() {
        this(null, null, null, null, null, null, C17700kr.A00, false);
    }
}
