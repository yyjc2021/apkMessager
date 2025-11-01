package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.95U, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C95U extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final Drawable A03;
    public final InterfaceC22059Aev A04;
    public final String A05;
    public final String A06;
    public final Drawable A07;
    public final C29X A08;
    public final String A09;

    public C95U(Drawable drawable, Drawable drawable2, C29X c29x, InterfaceC22059Aev interfaceC22059Aev, String str, String str2, String str3, int i) {
        C18P.A1I(str, drawable);
        this.A05 = str;
        this.A07 = drawable;
        this.A09 = str2;
        this.A04 = interfaceC22059Aev;
        this.A06 = str3;
        this.A00 = i;
        this.A03 = drawable2;
        this.A02 = C01882._name_removed__res_0x7f190040;
        this.A01 = C01882._name_removed__res_0x7f190040;
        this.A08 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165617oR.A0S(C0RG.A1G, C187128rE.A00(this, c479229a, 11)));
        C188018sx c188018sx = new C188018sx(8, c479229a, this);
        Drawable drawable = this.A07;
        String str = this.A09;
        C29X c29x = this.A08;
        if (c29x != null) {
            c29xA0d = c29x.A00(c29xA0d);
        }
        return new C170747y7(drawable, c29xA0d, null, str, null, c188018sx, zA1b ? 1 : 0);
    }
}
