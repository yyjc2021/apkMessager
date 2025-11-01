package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.7xy */
/* loaded from: classes5.dex */
public final class C170667xy extends C1H4 {
    public final int A00;
    public final int A01;
    public final Drawable A02;
    public final InterfaceC22059Aev A03;
    public final String A04;
    public final Drawable A05;
    public final C29X A06;
    public final String A07;

    public C170667xy(Drawable drawable, Drawable drawable2, C29X c29x, InterfaceC22059Aev interfaceC22059Aev, String str, String str2, int i, int i2) {
        C24750yX.A0G(str, 1);
        this.A04 = str;
        this.A05 = drawable;
        this.A07 = str2;
        this.A03 = interfaceC22059Aev;
        this.A02 = drawable2;
        this.A01 = i;
        this.A00 = i2;
        this.A06 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61692qy(C0RG.A1G, new C186678qR(4, c479229a, this), 2));
        Drawable drawable = this.A05;
        String str = this.A07;
        C29X c29x2 = this.A06;
        if (c29x2 != null) {
            c29x = c29x2.A00(c29x);
        }
        return new C170747y7(drawable, c29x, null, str, null, new C186698qT(14, c479229a, this), 0);
    }
}
