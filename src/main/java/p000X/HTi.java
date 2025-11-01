package p000X;

import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public abstract class HTi extends Drawable implements Drawable.Callback, InterfaceC44418KwM, InterfaceC162117iD {
    public InterfaceC44418KwM A00;
    public final Drawable[] A04;
    public final InterfaceC111635Lg[] A05;
    public final C111615Le A07 = new C111615Le();
    public final Rect A06 = AbstractC36435HSq.A0Y();
    public boolean A02 = false;
    public boolean A03 = false;
    public boolean A01 = false;

    public HTi(Drawable[] drawableArr) {
        int i = 0;
        this.A04 = drawableArr;
        while (true) {
            Drawable[] drawableArr2 = this.A04;
            int length = drawableArr2.length;
            if (i >= length) {
                this.A05 = new InterfaceC111635Lg[length];
                return;
            } else {
                AbstractC111625Lf.A01(this, drawableArr2[i], this);
                i++;
            }
        }
    }

    public Drawable A02(int i) {
        C0CO.A01(Boolean.valueOf(i >= 0));
        Drawable[] drawableArr = this.A04;
        C0CO.A01(Boolean.valueOf(i < drawableArr.length));
        return drawableArr[i];
    }

    public Drawable A03(Drawable drawable, int i) {
        C0CO.A01(Boolean.valueOf(i >= 0));
        Drawable[] drawableArr = this.A04;
        C0CO.A01(Boolean.valueOf(i < drawableArr.length));
        Drawable drawable2 = drawableArr[i];
        if (drawable != drawable2) {
            if (drawable != null && this.A01) {
                drawable.mutate();
            }
            AbstractC111625Lf.A01(null, drawableArr[i], null);
            AbstractC111625Lf.A01(null, drawable, null);
            C111615Le c111615Le = this.A07;
            if (drawable != null && c111615Le != null) {
                c111615Le.A01(drawable);
            }
            AbstractC111625Lf.A02(drawable, this);
            AbstractC111625Lf.A01(this, drawable, this);
            this.A03 = false;
            drawableArr[i] = drawable;
            invalidateSelf();
        }
        return drawable2;
    }

    @Override // p000X.InterfaceC44418KwM
    public void BBD(RectF rectF) {
        InterfaceC44418KwM interfaceC44418KwM = this.A00;
        if (interfaceC44418KwM != null) {
            interfaceC44418KwM.BBD(rectF);
        } else {
            AbstractC36436HSr.A15(rectF, this);
        }
    }

    @Override // p000X.InterfaceC44418KwM
    public void BKq(Matrix matrix) {
        InterfaceC44418KwM interfaceC44418KwM = this.A00;
        if (interfaceC44418KwM != null) {
            interfaceC44418KwM.BKq(matrix);
        } else {
            matrix.reset();
        }
    }

    @Override // p000X.InterfaceC162117iD
    public void D5k(InterfaceC44418KwM interfaceC44418KwM) {
        this.A00 = interfaceC44418KwM;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.A04;
            if (i >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicHeight());
            }
            i++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i = 0;
        int iMax = -1;
        while (true) {
            Drawable[] drawableArr = this.A04;
            if (i >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                iMax = Math.max(iMax, drawable.getIntrinsicWidth());
            }
            i++;
        }
        if (iMax > 0) {
            return iMax;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable[] drawableArr = this.A04;
        int length = drawableArr.length;
        if (length == 0) {
            return -2;
        }
        int iResolveOpacity = -1;
        for (int i = 1; i < length; i++) {
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                iResolveOpacity = Drawable.resolveOpacity(iResolveOpacity, drawable.getOpacity());
            }
        }
        return iResolveOpacity;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int i = 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        Rect rect2 = this.A06;
        while (true) {
            Drawable[] drawableArr = this.A04;
            if (i >= drawableArr.length) {
                return true;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.getPadding(rect2);
                rect.left = Math.max(rect.left, rect2.left);
                rect.top = Math.max(rect.top, rect2.top);
                rect.right = Math.max(rect.right, rect2.right);
                rect.bottom = Math.max(rect.bottom, rect2.bottom);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (!this.A03) {
            this.A02 = false;
            boolean z = false;
            int i = 0;
            while (true) {
                Drawable[] drawableArr = this.A04;
                boolean z2 = true;
                if (i >= drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i];
                if (drawable == null || !drawable.isStateful()) {
                    z2 = false;
                }
                z |= z2;
                this.A02 = z;
                i++;
            }
            this.A03 = true;
        }
        return this.A02;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.A04;
            if (i >= drawableArr.length) {
                this.A01 = true;
                return this;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.mutate();
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.A04;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        int i2 = 0;
        boolean z = false;
        while (true) {
            Drawable[] drawableArr = this.A04;
            if (i2 >= drawableArr.length) {
                return z;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null && drawable.setLevel(i)) {
                z = true;
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            Drawable[] drawableArr = this.A04;
            if (i >= drawableArr.length) {
                return z;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null && drawable.setState(iArr)) {
                z = true;
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A07.A00(colorFilter);
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.A04;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.A07.A01 = z ? 1 : 0;
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.A04;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setDither(z);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.A07.A02 = z ? 1 : 0;
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.A04;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setFilterBitmap(z);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f, float f2) {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.A04;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setHotspot(f, f2);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.A04;
            if (i >= drawableArr.length) {
                return visible;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setVisible(z, z2);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
