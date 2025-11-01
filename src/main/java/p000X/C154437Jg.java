package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.7Jg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154437Jg extends C0JW implements InterfaceC118405he {
    public String A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public C154437Jg(String str, String str2, boolean z) {
        this.A02 = true;
        this.A03 = true;
        this.A01 = str;
        this.A04 = z;
        this.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C154437Jg) {
                C154437Jg c154437Jg = (C154437Jg) obj;
                if (this.A02 != c154437Jg.A02 || this.A03 != c154437Jg.A03 || !C24750yX.areEqual(this.A01, c154437Jg.A01) || this.A04 != c154437Jg.A04 || !C24750yX.areEqual(this.A00, c154437Jg.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC93734aB.A06(this.A02), this.A03) + C18P.A05(this.A01)) * 31, this.A04) + AbstractC93734aB.A04(this.A00);
    }

    public C154437Jg() {
        this.A02 = false;
        this.A03 = false;
        this.A01 = null;
        this.A04 = false;
        this.A00 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
