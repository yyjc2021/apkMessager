package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.math.BigInteger;

/* renamed from: X.8Ib */
/* loaded from: classes5.dex */
public final class C175728Ib implements Comparable {
    public static final C175728Ib A06;
    public static final C175728Ib A08;
    public final int A00;
    public final int A01;
    public final int A02;
    public final C0K4 A03 = AnonymousClass016.A01(new C186568qF(this, 2));
    public final String A04;
    public static final C175728Ib A07 = new C175728Ib(0, 0, 0, "");
    public static final C175728Ib A05 = new C175728Ib(0, 1, 0, "");

    static {
        C175728Ib c175728Ib = new C175728Ib(1, 0, 0, "");
        A08 = c175728Ib;
        A06 = c175728Ib;
    }

    @NeverInline
    public C175728Ib(int i, int i2, int i3, String str) {
        this.A00 = i;
        this.A01 = i2;
        this.A02 = i3;
        this.A04 = str;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C175728Ib c175728Ib = (C175728Ib) obj;
        C24750yX.A0G(c175728Ib, 0);
        return ((BigInteger) C18N.A0q(this.A03)).compareTo((BigInteger) C18N.A0q(c175728Ib.A03));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C175728Ib)) {
            return false;
        }
        C175728Ib c175728Ib = (C175728Ib) obj;
        return this.A00 == c175728Ib.A00 && this.A01 == c175728Ib.A01 && this.A02 == c175728Ib.A02;
    }

    public int hashCode() {
        return ((((527 + this.A00) * 31) + this.A01) * 31) + this.A02;
    }

    public String toString() {
        String str = this.A04;
        String strA0N = !AbstractC18130li.A0Q(str) ? AbstractC10760Rg.A0N(str, '-') : "";
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A00);
        sbA0k.append('.');
        sbA0k.append(this.A01);
        sbA0k.append('.');
        sbA0k.append(this.A02);
        return AnonymousClass001.A0e(strA0N, sbA0k);
    }
}
