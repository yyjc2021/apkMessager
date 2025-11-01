package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: X.Hkv */
/* loaded from: classes8.dex */
public final class C37231Hkv extends View {
    public C40192J4g A00;
    public C41617JkX A01;

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        this.A00.A01.draw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C40192J4g c40192J4g = this.A00;
        C37106Hid c37106Hid = c40192J4g.A01;
        View view = c40192J4g.A00;
        c37106Hid.setBounds(view.getPaddingLeft(), view.getPaddingTop(), AbstractC36438HSt.A0G(view), AbstractC36438HSt.A0F(view));
        c37106Hid.A02(AbstractC165627oS.A1W(AbstractC36437HSs.A0C(c37106Hid), C0CS.A00(AbstractC93734aB.A0B(view), 50.0f)));
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        C41617JkX.A00(this.A01);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        int iA06 = C0DX.A06(839257477);
        super.onWindowVisibilityChanged(i);
        C41617JkX c41617JkX = this.A01;
        c41617JkX.A00 = i;
        C41617JkX.A00(c41617JkX);
        C0DX.A0C(-208924251, iA06);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        return drawable == this.A00.A01 || super.verifyDrawable(drawable);
    }
}
