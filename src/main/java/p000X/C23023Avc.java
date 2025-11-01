package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.Avc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23023Avc extends Drawable implements InterfaceC164477mF {
    public static final C865641e A03 = C865641e.A02(10.0d, 5.0d);
    public double A00;
    public final C113475Ty A01;
    public final Drawable A02;

    public C23023Avc(Drawable drawable) {
        this.A02 = drawable;
        C113475Ty c113475Ty = new C113475Ty((C113465Tw) C271918d.A00(49282).get());
        c113475Ty.A05 = true;
        c113475Ty.A09(A03);
        c113475Ty.A0A(this);
        this.A01 = c113475Ty;
    }

    @Override // p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
    }

    @Override // p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
    }

    @Override // p000X.InterfaceC164477mF
    public void CVX(C113475Ty c113475Ty) {
    }

    @Override // p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        this.A00 = c113475Ty.A09.A00;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        canvas.save();
        Rect bounds = getBounds();
        C24750yX.A0C(bounds);
        canvas.translate(bounds.left, bounds.top);
        int iHeight = (int) ((bounds.height() * (1.0d - this.A00)) / 2.0d);
        float f = iHeight;
        canvas.translate(f, f);
        Drawable drawable = this.A02;
        int i = iHeight * 2;
        drawable.setBounds(0, 0, bounds.width() - i, bounds.height() - i);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
