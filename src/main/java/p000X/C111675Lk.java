package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.5Lk */
/* loaded from: classes4.dex */
public final class C111675Lk extends C111655Li {
    public int A00;
    public int A01;
    public Matrix A02;
    public PointF A03;
    public InterfaceC84623wX A04;
    public Object A05;
    public final Matrix A06;

    public C111675Lk(Drawable drawable, InterfaceC84623wX interfaceC84623wX) {
        super(drawable);
        this.A06 = new Matrix();
        this.A04 = interfaceC84623wX;
    }

    public static final void A00(C111675Lk c111675Lk) {
        float f;
        float f2;
        Drawable drawable = ((C111655Li) c111675Lk).A00;
        Matrix matrix = null;
        if (drawable == null) {
            c111675Lk.A00 = 0;
            c111675Lk.A01 = 0;
        } else {
            Rect bounds = c111675Lk.getBounds();
            C24750yX.A0C(bounds);
            int iWidth = bounds.width();
            int iHeight = bounds.height();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            c111675Lk.A01 = intrinsicWidth;
            int intrinsicHeight = drawable.getIntrinsicHeight();
            c111675Lk.A00 = intrinsicHeight;
            if (intrinsicWidth <= 0 || intrinsicHeight <= 0 || ((intrinsicWidth == iWidth && intrinsicHeight == iHeight) || c111675Lk.A04 == InterfaceC84623wX.A09)) {
                drawable.setBounds(bounds);
            } else {
                drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                matrix = c111675Lk.A06;
                matrix.reset();
                InterfaceC84623wX interfaceC84623wX = c111675Lk.A04;
                PointF pointF = c111675Lk.A03;
                if (pointF != null) {
                    f = pointF.x;
                    f2 = pointF.y;
                } else {
                    f = 0.5f;
                    f2 = 0.5f;
                }
                interfaceC84623wX.BKr(matrix, bounds, f, f2, intrinsicWidth, intrinsicHeight);
            }
        }
        c111675Lk.A02 = matrix;
    }

    public static final void A01(C111675Lk c111675Lk) {
        boolean z;
        InterfaceC84623wX interfaceC84623wX = c111675Lk.A04;
        if (interfaceC84623wX instanceof C111895Mg) {
            C24750yX.A0K(interfaceC84623wX, "null cannot be cast to non-null type com.facebook.drawee.drawable.ScalingUtils.StatefulScaleType");
            Integer numValueOf = Integer.valueOf(((C111895Mg) interfaceC84623wX).A01);
            z = !C24750yX.areEqual(numValueOf, c111675Lk.A05);
            c111675Lk.A05 = numValueOf;
        } else {
            z = false;
        }
        Drawable drawable = ((C111655Li) c111675Lk).A00;
        if (drawable != null) {
            if (c111675Lk.A01 == drawable.getIntrinsicWidth() && c111675Lk.A00 == drawable.getIntrinsicHeight() && !z) {
                return;
            }
            A00(c111675Lk);
        }
    }

    @Override // p000X.C111655Li
    public Drawable A03(Drawable drawable) {
        Drawable drawableA03 = super.A03(drawable);
        A00(this);
        return drawableA03;
    }

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        A01(this);
        if (this.A02 == null) {
            super.draw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipRect(getBounds());
        canvas.concat(this.A02);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        A00(this);
    }

    public C111675Lk(PointF pointF, Drawable drawable, InterfaceC84623wX interfaceC84623wX) {
        super(drawable);
        this.A06 = new Matrix();
        this.A04 = interfaceC84623wX;
        this.A03 = pointF;
    }
}
