package p000X;

import com.google.common.base.Objects;

/* renamed from: X.2aC */
/* loaded from: classes2.dex */
public final class C53622aC {
    public int A02;
    public int A06;
    public String A09;
    public final C51192Og A0B = new C51192Og(4);
    public int A00 = 0;
    public Integer A08 = C0RG.A00;
    public EnumC53632aD A07 = EnumC53632aD.BOTTOM_RIGHT;
    public int A03 = 0;
    public int A04 = 0;
    public int A01 = -1;
    public int A05 = 0;
    public final C51192Og A0A = new C51192Og(4);

    public void A00(EnumC51172Oe enumC51172Oe, int i) {
        this.A0B.put(enumC51172Oe, new C79803nG(i, 0, this.A01));
    }

    public void A01(C53612aB c53612aB) {
        C51192Og c51192Og = this.A0B;
        C53612aB c53612aB2 = C53612aB.A0C;
        c51192Og.putAll(c53612aB.A08);
        this.A00 = c53612aB.A00;
        this.A08 = c53612aB.A0A;
        this.A03 = c53612aB.A03;
        this.A04 = c53612aB.A04;
        this.A01 = c53612aB.A01;
        this.A09 = c53612aB.A0B;
        this.A06 = c53612aB.A06;
        this.A02 = c53612aB.A02;
        this.A05 = c53612aB.A05;
        this.A0A.putAll(c53612aB.A07);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C53622aC c53622aC = (C53622aC) obj;
                if (this.A00 != c53622aC.A00 || this.A07 != c53622aC.A07 || this.A08 != c53622aC.A08 || this.A01 != c53622aC.A01 || this.A06 != c53622aC.A06 || this.A02 != c53622aC.A02 || this.A05 != c53622aC.A05 || this.A03 != c53622aC.A03 || this.A04 != c53622aC.A04 || !Objects.equal(this.A09, c53622aC.A09) || !Objects.equal(this.A0B, c53622aC.A0B) || !Objects.equal(this.A0A, c53622aC.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A0A, AnonymousClass002.A03(this.A0B, (((((((((((((((AnonymousClass002.A03(this.A07, (527 + this.A00) * 31) + AbstractC69063Ee.A00(this.A08)) * 31) + this.A01) * 31) + this.A06) * 31) + this.A02) * 31) + this.A05) * 31) + this.A03) * 31) + this.A04) * 31) + C18P.A05(this.A09)) * 31));
    }
}
