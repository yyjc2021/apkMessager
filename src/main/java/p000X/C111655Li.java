package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.5Li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C111655Li extends Drawable implements InterfaceC111635Lg, Drawable.Callback, InterfaceC44418KwM, InterfaceC162117iD {
    public static final Matrix A03 = new Matrix();
    public Drawable A00;
    public InterfaceC44418KwM A01;
    public final C111615Le A02 = new C111615Le();

    public C111655Li(Drawable drawable) {
        this.A00 = drawable;
        AbstractC111625Lf.A01(this, drawable, this);
    }

    public void A02(Matrix matrix) {
        InterfaceC44418KwM interfaceC44418KwM = this.A01;
        if (interfaceC44418KwM != null) {
            interfaceC44418KwM.BKq(matrix);
        } else {
            matrix.reset();
        }
    }

    public Drawable A03(Drawable drawable) {
        Drawable drawable2 = this.A00;
        AbstractC111625Lf.A01(null, drawable2, null);
        AbstractC111625Lf.A01(null, drawable, null);
        C111615Le c111615Le = this.A02;
        if (drawable != null && c111615Le != null) {
            c111615Le.A01(drawable);
        }
        AbstractC111625Lf.A02(drawable, this);
        AbstractC111625Lf.A01(this, drawable, this);
        this.A00 = drawable;
        invalidateSelf();
        return drawable2;
    }

    @Override // p000X.InterfaceC111635Lg
    public Drawable AkZ() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44418KwM
    public void BBD(RectF rectF) {
        InterfaceC44418KwM interfaceC44418KwM = this.A01;
        if (interfaceC44418KwM != null) {
            interfaceC44418KwM.BBD(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // p000X.InterfaceC44418KwM
    public void BKq(Matrix matrix) {
        if (!(this instanceof C111675Lk)) {
            A02(matrix);
            return;
        }
        C111675Lk c111675Lk = (C111675Lk) this;
        C24750yX.A0G(matrix, 0);
        c111675Lk.A02(matrix);
        C111675Lk.A01(c111675Lk);
        Matrix matrix2 = c111675Lk.A02;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
    }

    @Override // p000X.InterfaceC111635Lg
    public Drawable CyY(Drawable drawable) {
        return A03(drawable);
    }

    @Override // p000X.InterfaceC162117iD
    public void D5k(InterfaceC44418KwM interfaceC44418KwM) {
        this.A01 = interfaceC44418KwM;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        Drawable drawable = this.A00;
        return drawable == null ? super.getConstantState() : drawable.getConstantState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.A00;
        return drawable == null ? super.getIntrinsicHeight() : drawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.A00;
        return drawable == null ? super.getIntrinsicWidth() : drawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.A00;
        if (drawable == null) {
            return 0;
        }
        return drawable.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Drawable drawable = this.A00;
        return drawable == null ? super.getPadding(rect) : drawable.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.A00;
        if (drawable == null) {
            return false;
        }
        return drawable.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.A00;
        return drawable == null ? super.onLevelChange(i) : drawable.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.A00;
        return drawable == null ? super.onStateChange(iArr) : drawable.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A02.A00 = i;
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A02.A00(colorFilter);
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.A02.A01 = z ? 1 : 0;
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.setDither(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.A02.A02 = z ? 1 : 0;
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.setFilterBitmap(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.A00;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.A00;
        return drawable != null ? drawable.setVisible(z, z2) : visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
