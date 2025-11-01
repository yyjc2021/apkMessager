package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import redex.C$StoreFenceHelper;

/* renamed from: X.BtP */
/* loaded from: classes6.dex */
public final class C25269BtP extends C4DG {
    public final Drawable A00;
    public final ImageView.ScaleType A01;
    public final C29X A02;

    public C25269BtP(Drawable drawable, ImageView.ScaleType scaleType, C29X c29x) {
        C18P.A1I(drawable, scaleType);
        this.A00 = drawable;
        this.A01 = scaleType;
        this.A02 = c29x;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        Drawable drawable = this.A00;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        DVU dvu = new DVU();
        dvu.A00 = intrinsicWidth / intrinsicHeight;
        dvu.A02 = intrinsicWidth | 9221401712017801216L;
        dvu.A01 = intrinsicHeight | 9221401712017801216L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C2G1(this.A02, dvu, AbstractC22358AkJ.A0o(c49352Fl, AbstractC22353AkE.A0o(DVI.A00, 15, true), new C36872Heh(this, 49)));
    }
}
