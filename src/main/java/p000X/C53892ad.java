package p000X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

@Deprecated
/* renamed from: X.2ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53892ad extends Drawable implements Drawable.Callback {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public ColorFilter A06;
    public Drawable A07;
    public EnumC53632aD A08;
    public Integer A09;
    public final Paint A0A;

    public C53892ad(Resources resources) {
        Paint paint = new Paint();
        this.A0A = paint;
        this.A09 = C0RG.A01;
        this.A08 = EnumC53632aD.BOTTOM_RIGHT;
        this.A04 = 0;
        this.A05 = 0;
        this.A00 = 255;
        paint.setAntiAlias(true);
        paint.setColor(0);
        int iA03 = C0CS.A03(resources, 2.0f);
        this.A03 = iA03;
        this.A01 = iA03;
    }

    public static void A00(Drawable drawable, C53892ad c53892ad) {
        int iHeight;
        int i;
        if (drawable != null) {
            int iIntValue = c53892ad.A09.intValue();
            if (iIntValue == 0) {
                Rect bounds = c53892ad.getBounds();
                if (bounds.isEmpty()) {
                    return;
                }
                boolean zA01 = ((C53532a3) C272118f.A01(65555)).A01();
                float f = c53892ad.A02 * 2;
                int iWidth = (int) ((bounds.width() * 0.73f) - c53892ad.A02);
                int iHeight2 = (int) ((bounds.height() * 0.73f) - c53892ad.A02);
                int iWidth2 = (int) ((bounds.width() * 0.25f) + f);
                int iHeight3 = (int) ((bounds.height() * 0.25f) + f);
                int i2 = zA01 ? bounds.right - iWidth : bounds.left + iWidth;
                int i3 = bounds.top;
                int i4 = iHeight2 + i3;
                int i5 = iWidth2 + i2;
                if (c53892ad.A08 == EnumC53632aD.TOP_RIGHT) {
                    drawable.setBounds(i2, i3, i5, i3 + iHeight3);
                    return;
                } else {
                    drawable.setBounds(i2, i4, i5, iHeight3 + i4);
                    return;
                }
            }
            if (iIntValue == 1) {
                Rect bounds2 = c53892ad.getBounds();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                int i6 = bounds2.right;
                int i7 = i6 - intrinsicWidth;
                int i8 = bounds2.bottom;
                drawable.setBounds(i7, i8 - intrinsicHeight, i6, i8);
                return;
            }
            if (iIntValue == 2) {
                Rect bounds3 = c53892ad.getBounds();
                boolean zA012 = ((C53532a3) C272118f.A01(65555)).A01();
                int i9 = c53892ad.A05;
                int i10 = c53892ad.A02 * 2;
                int i11 = i9 + i10;
                int i12 = c53892ad.A04 + i10;
                int iWidth3 = (zA012 ? bounds3.left + ((int) (bounds3.width() * 0.1464f)) : bounds3.right - ((int) (bounds3.width() * 0.1464f))) + (i11 / 2);
                int i13 = iWidth3 - i11;
                if (c53892ad.A08 == EnumC53632aD.TOP_RIGHT) {
                    iHeight = (bounds3.top + ((int) (bounds3.height() * 0.1464f))) - (i12 / 2);
                    i = i12 + iHeight;
                } else {
                    int iHeight4 = (i12 / 2) + (bounds3.bottom - ((int) (bounds3.height() * 0.1464f)));
                    iHeight = iHeight4 - i12;
                    i = iHeight4;
                }
                drawable.setBounds(i13, iHeight, iWidth3, i);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.A07 != null) {
            Paint paint = this.A0A;
            if (Color.alpha(paint.getColor()) != 0) {
                Drawable drawable = this.A07;
                if (drawable instanceof C125105uf) {
                    if (drawable != null) {
                        int i = drawable.getBounds().left;
                        int i2 = this.A01;
                        RectF rectF = new RectF(i - i2, r6.top - i2, r6.right + i2, r6.bottom + i2);
                        float fHeight = rectF.height() / 2.0f;
                        canvas.drawRoundRect(rectF, fHeight, fHeight, paint);
                    }
                } else if (drawable != null) {
                    Rect bounds = drawable.getBounds();
                    canvas.drawCircle(bounds.centerX(), bounds.centerY(), (Math.max(bounds.width(), bounds.height()) / 2) + this.A01, paint);
                }
            }
            this.A07.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.A07;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (drawable == this.A07) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable == this.A07) {
            scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A00 = i;
        Drawable drawable = this.A07;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        A00(this.A07, this);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A06 = colorFilter;
        Drawable drawable = this.A07;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable == this.A07) {
            unscheduleSelf(runnable);
        }
    }
}
