package p000X;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;

@Deprecated
/* renamed from: X.2aB */
/* loaded from: classes2.dex */
public final class C53612aB {
    public static final C53612aB A0C = new C53612aB(new C53622aC());
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final C51192Og A07;
    public final C51192Og A08;
    public final EnumC53632aD A09;
    public final Integer A0A;
    public final String A0B;

    public C53612aB(C53622aC c53622aC) {
        C51192Og c51192Og = c53622aC.A0B;
        C51192Og c51192Og2 = new C51192Og(c51192Og.size());
        c51192Og2.putAll(c51192Og);
        this.A08 = c51192Og2;
        this.A00 = c53622aC.A00;
        Integer num = c53622aC.A08;
        if (num == null) {
            Preconditions.checkNotNull(num);
            throw C0RU.createAndThrow();
        }
        this.A0A = num;
        this.A09 = c53622aC.A07;
        this.A03 = c53622aC.A03;
        this.A04 = c53622aC.A04;
        this.A01 = c53622aC.A01;
        this.A0B = c53622aC.A09;
        this.A06 = c53622aC.A06;
        this.A02 = c53622aC.A02;
        this.A05 = c53622aC.A05;
        C51192Og c51192Og3 = c53622aC.A0A;
        C51192Og c51192Og4 = new C51192Og(c51192Og3.size());
        c51192Og4.putAll(c51192Og3);
        this.A07 = c51192Og4;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C53612aB c53612aB = (C53612aB) obj;
                if (this.A00 != c53612aB.A00 || this.A09 != c53612aB.A09 || this.A0A != c53612aB.A0A || this.A01 != c53612aB.A01 || this.A06 != c53612aB.A06 || this.A02 != c53612aB.A02 || this.A05 != c53612aB.A05 || this.A03 != c53612aB.A03 || this.A04 != c53612aB.A04 || !Objects.equal(this.A0B, c53612aB.A0B) || !Objects.equal(this.A08, c53612aB.A08) || !Objects.equal(this.A07, c53612aB.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A07, AnonymousClass002.A03(this.A08, (((((((((((((((AnonymousClass002.A03(this.A09, (527 + this.A00) * 31) + AbstractC69063Ee.A00(this.A0A)) * 31) + this.A01) * 31) + this.A06) * 31) + this.A02) * 31) + this.A05) * 31) + this.A03) * 31) + this.A04) * 31) + C18P.A05(this.A0B)) * 31));
    }
}
