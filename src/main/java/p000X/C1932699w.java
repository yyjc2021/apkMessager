package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: X.99w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1932699w extends View {
    public C56352S2h A00;
    public C41617JkX A01;
    public Runnable A02;
    public boolean A03;

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        C41617JkX.A00(this.A01);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        int iA06 = C0DX.A06(-873177677);
        super.onWindowVisibilityChanged(i);
        C41617JkX c41617JkX = this.A01;
        c41617JkX.A00 = i;
        C41617JkX.A00(c41617JkX);
        C0DX.A0C(368310845, iA06);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        return drawable.equals(this.A00) || super.verifyDrawable(drawable);
    }
}
