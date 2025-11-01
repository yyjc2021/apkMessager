package p000X;

import android.graphics.drawable.GradientDrawable;

/* renamed from: X.BoG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24963BoG extends C1H4 {
    public final GradientDrawable.Orientation A00;
    public final C2H6 A01;
    public final C2H6 A02;
    public final int[] A03;

    public C24963BoG(GradientDrawable.Orientation orientation, C2H6 c2h6, C2H6 c2h62, int[] iArr) {
        this.A02 = c2h6;
        this.A01 = c2h62;
        this.A00 = orientation;
        this.A03 = iArr;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0V = AbstractC165637oT.A0V(C0RG.A0Y, C2GD.ABSOLUTE, 1);
        C2H6 c2h6 = this.A02;
        C2H6 c2h62 = this.A01;
        if (c2h6 != null) {
            c29xA0V = C61682qx.A00(c29xA0V, C0RG.A0N, 1, c2h6.A00);
        }
        if (c2h62 != null) {
            c29xA0V = C61682qx.A00(c29xA0V, C0RG.A0j, 1, c2h62.A00);
        }
        Integer num = C0RG.A00;
        return C2H5.A0q(c479229a.A06, AbstractC165637oT.A0T(AbstractC165637oT.A0J(AbstractC165637oT.A0P(c29xA0V, num, zA1b ? 1 : 0), 120.0d, zA1b ? 1 : 0), num, new GradientDrawable(this.A00, this.A03)));
    }
}
