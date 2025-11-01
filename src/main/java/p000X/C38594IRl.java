package p000X;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.IRl */
/* loaded from: classes8.dex */
public final class C38594IRl extends C4DG {
    public final int A00;
    public final ColorFilter A01;
    public final Drawable A02;
    public final Drawable A03;
    public final ImageView.ScaleType A04;
    public final C53V A05;
    public final C4ZN A06;
    public final boolean A07;
    public final InterfaceC60151UAv A08;
    public final InterfaceC162197iL A09;
    public final C29X A0A;
    public final String A0B;
    public final boolean A0C;

    public C38594IRl(ColorFilter colorFilter, Drawable drawable, Drawable drawable2, ImageView.ScaleType scaleType, InterfaceC60151UAv interfaceC60151UAv, C53V c53v, InterfaceC162197iL interfaceC162197iL, C4ZN c4zn, C29X c29x, String str, int i, boolean z, boolean z2) {
        C18Q.A0W(interfaceC162197iL, str, scaleType);
        this.A09 = interfaceC162197iL;
        this.A0B = str;
        this.A04 = scaleType;
        this.A05 = c53v;
        this.A03 = drawable;
        this.A02 = drawable2;
        this.A08 = interfaceC60151UAv;
        this.A06 = c4zn;
        this.A00 = i;
        this.A0C = z;
        this.A01 = colorFilter;
        this.A0A = c29x;
        this.A07 = z2;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        ImageView.ScaleType scaleType = this.A04;
        Drawable drawable = this.A03;
        C40300J8v c40300J8v = null;
        if (drawable == null) {
            drawable = null;
        }
        C53V c53v = this.A05;
        Drawable drawable2 = this.A02;
        if (drawable2 != null) {
            c40300J8v = new C40300J8v();
            c40300J8v.A00 = drawable2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        Integer numValueOf = Integer.valueOf(this.A00);
        ColorFilter colorFilter = this.A01;
        boolean z = this.A0C;
        Object objA00 = C2J4.A00(c49352Fl, C43748KkW.A00(this, 25), Arrays.copyOf(new Object[]{scaleType, drawable, c53v, c40300J8v, numValueOf, colorFilter, Boolean.valueOf(z), Boolean.valueOf(this.A07)}, 8));
        long jA02 = c49352Fl.A02();
        InterfaceC162197iL interfaceC162197iL = this.A09;
        String str = this.A0B;
        InterfaceC60151UAv interfaceC60151UAv = this.A08;
        C24750yX.A0G(interfaceC162197iL, 1);
        C24750yX.A0G(str, 2);
        return new C2G1(this.A0A, new C2G2(new C72113Tb(), new C49402Fq(AbstractC22353AkE.A0o(KG7.A00, 10, true), new C43788KlA(1, objA00, str, interfaceC60151UAv, null, interfaceC162197iL, z), jA02)));
    }
}
