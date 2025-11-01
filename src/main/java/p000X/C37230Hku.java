package p000X;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: X.Hku */
/* loaded from: classes8.dex */
public final class C37230Hku extends View {
    public C37106Hid A00;
    public C41617JkX A01;

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        this.A00.draw(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C37106Hid c37106Hid = this.A00;
        c37106Hid.setBounds(getPaddingLeft(), getPaddingTop(), AbstractC36438HSt.A0G(this), AbstractC36438HSt.A0F(this));
        c37106Hid.A02(AbstractC36437HSs.A1Z(AbstractC36437HSs.A0C(c37106Hid), C0CS.A00(AbstractC93734aB.A0B(this), 50.0f)));
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        C41617JkX.A00(this.A01);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        int iA06 = C0DX.A06(1408776365);
        super.onWindowVisibilityChanged(i);
        C41617JkX c41617JkX = this.A01;
        c41617JkX.A00 = i;
        C41617JkX.A00(c41617JkX);
        C0DX.A0C(-1712521601, iA06);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        return drawable.equals(this.A00) || super.verifyDrawable(drawable);
    }
}
