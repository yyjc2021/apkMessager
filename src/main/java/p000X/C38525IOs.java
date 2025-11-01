package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: X.IOs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38525IOs extends C1H4 {
    public final Drawable A00;
    public final ImageView.ScaleType A01;
    public final C29X A02;

    public C38525IOs(Drawable drawable, ImageView.ScaleType scaleType, C29X c29x) {
        C24750yX.A0G(drawable, 1);
        this.A00 = drawable;
        this.A01 = scaleType;
        this.A02 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        return new C25269BtP(AbstractC41132Jch.A00(c479229a, C43762Kkk.A01(this, 28), new Object[]{this.A00}), this.A01, this.A02);
    }
}
