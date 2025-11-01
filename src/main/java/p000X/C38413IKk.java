package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: X.IKk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38413IKk extends C1H4 {
    public C29X A00;
    public KKR A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        J9D j9d = (J9D) AbstractC41986JtH.A04(c479229a, this.A01);
        long jA05 = AbstractC22352AkD.A05(j9d.A00);
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, C43748KkW.A00(j9d, 1), new Object[]{j9d});
        C29X c29x = this.A00;
        C61682qx c61682qxA0s = AbstractC165607oQ.A0s(C0RG.A00, 0, jA05);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        return new C25269BtP(drawableA00, ImageView.ScaleType.CENTER_CROP, AbstractC36438HSt.A0i(AbstractC165607oQ.A0d(c29x, c61682qxA0s), 0, jA05));
    }
}
