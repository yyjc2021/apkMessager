package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BR9 extends C0JW {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;

    public static final BR9 A00(String str, String str2, String str3, int i, boolean z) {
        BR9 br9 = new BR9();
        br9.A04 = z;
        br9.A03 = str;
        br9.A02 = str2;
        br9.A00 = i;
        br9.A01 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return br9;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BR9) {
                BR9 br9 = (BR9) obj;
                if (this.A04 != br9.A04 || !C24750yX.areEqual(this.A03, br9.A03) || !C24750yX.areEqual(this.A02, br9.A02) || this.A00 != br9.A00 || !C24750yX.areEqual(this.A01, br9.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC93734aB.A06(this.A04) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A02)) * 31) + this.A00) * 31) + AbstractC93734aB.A04(this.A01);
    }
}
