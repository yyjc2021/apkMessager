package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: X.IOn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38520IOn extends C1H4 {
    public final int A00;
    public final Drawable A01;
    public final EnumC190538yA A02;

    public C38520IOn(Drawable drawable, EnumC190538yA enumC190538yA, int i) {
        C24750yX.A0G(enumC190538yA, 3);
        this.A00 = i;
        this.A01 = drawable;
        this.A02 = enumC190538yA;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, HUP.A00(c479229a, this, 0), AnonymousClass001.A1Z(this.A00));
        Drawable drawable = (Drawable) C2J4.A00(c479229a, HUP.A00(c479229a, this, 1), AnonymousClass001.A1a(this.A01, this.A02.cornerRadiusDp));
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1), C0RG.A00, objA00, 2);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c479229a.A06, 0);
        c49312FhA0g.A2T(ImageView.ScaleType.FIT_XY);
        return AbstractC22354AkF.A0e(c29xA01, c49312FhA0g);
    }
}
