package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.Shape;
import android.util.AttributeSet;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;

@Deprecated
/* renamed from: X.HVk */
/* loaded from: classes8.dex */
public final class C36491HVk extends Drawable implements Drawable.Callback {
    public Paint A03;
    public Paint A04;
    public boolean A05;
    public boolean A06;
    public float A07;
    public ColorFilter A09;
    public final Paint A0A;
    public final ShapeDrawable[] A0B;
    public final C37850Hyp[] A0C;
    public final C2D2[] A0D;
    public static final EnumC41571rt A0F = EnumC41571rt.A29;
    public static final int A0E = Color.rgb(238, 238, 238);
    public int A00 = 1;
    public int A08 = 255;
    public int A02 = -1;
    public int A01 = 0;

    public C36491HVk(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A2U, i, 0);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        float f = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        this.A06 = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        this.A07 = f <= 0.0f ? 0.6666667f : f;
        if (z) {
            A03();
        }
        Paint paintA0V = AbstractC36435HSq.A0V(1);
        this.A0A = paintA0V;
        paintA0V.setColor(-1);
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A03 = paintA0U;
        paintA0U.setStrokeWidth(AbstractC36435HSq.A02(context, 1.0f));
        Paint paint = this.A03;
        EnumC41571rt enumC41571rt = A0F;
        C41611rx c41611rx = C41601rw.A02;
        paint.setColor(c41611rx.A03(context, enumC41571rt));
        Paint paintA0U2 = AbstractC36435HSq.A0U();
        this.A04 = paintA0U2;
        paintA0U2.setStrokeWidth(AbstractC36435HSq.A02(context, 1.0f));
        AbstractC36435HSq.A1Q(this.A04);
        this.A04.setColor(c41611rx.A03(context, EnumC41571rt.A0u));
        this.A0D = new C2D2[3];
        this.A0C = new C37850Hyp[3];
        this.A0B = new ShapeDrawable[3];
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ShapeDrawable A00() {
        Shape rectShape;
        if (this.A00 != 2) {
            rectShape = new RectShape();
        } else {
            HW3 hw3 = new HW3();
            hw3.A02 = AbstractC36435HSq.A0W();
            hw3.A03 = AbstractC36435HSq.A0a();
            if (hw3.A00 == 90.0f) {
                float f = hw3.A01;
                rectShape = hw3;
                if (f != 360.0f) {
                    hw3.A00 = 90.0f;
                    hw3.A01 = 360.0f;
                    hw3.A04 = true;
                    rectShape = hw3;
                }
            }
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(rectShape);
        shapeDrawable.setCallback(this);
        shapeDrawable.setAlpha(this.A08);
        shapeDrawable.setColorFilter(this.A09);
        shapeDrawable.setBounds(getBounds());
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(A0E);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        return shapeDrawable;
    }

    private void A01() {
        ShapeDrawable shapeDrawable;
        int iCenterY;
        Preconditions.checkState(this.A00 == 1);
        ShapeDrawable[] shapeDrawableArr = this.A0B;
        if (shapeDrawableArr[0] == null) {
            shapeDrawableArr[0] = A00();
        }
        Rect bounds = getBounds();
        int iA03 = (int) (bounds.left + (AbstractC36435HSq.A03(bounds) * this.A07));
        int i = this.A01;
        if (i == 0 || i == 1) {
            shapeDrawableArr[0].setBounds(bounds);
            return;
        }
        if (i != 2) {
            shapeDrawableArr[0].setBounds(bounds.left, bounds.top, iA03, bounds.bottom);
            shapeDrawableArr[1].setBounds(iA03, bounds.top, bounds.right, bounds.centerY());
            shapeDrawable = shapeDrawableArr[2];
            iCenterY = bounds.centerY();
        } else {
            shapeDrawableArr[0].setBounds(bounds.left, bounds.top, iA03, bounds.bottom);
            shapeDrawable = shapeDrawableArr[1];
            iCenterY = bounds.top;
        }
        shapeDrawable.setBounds(iA03, iCenterY, bounds.right, bounds.bottom);
    }

    private void A02(int i, float f, float f2) {
        if (i != 0 && i >= this.A01) {
            Preconditions.checkArgument(false);
        } else {
            if (this.A00 == 2) {
                ShapeDrawable shapeDrawable = this.A0B[i];
                HW3 hw3 = (HW3) shapeDrawable.getShape();
                if (hw3.A00 == f && hw3.A01 == f2) {
                    return;
                }
                hw3.A00 = f;
                hw3.A01 = f2;
                hw3.A04 = true;
                shapeDrawable.setShape(hw3);
                return;
            }
            Preconditions.checkState(false);
        }
        throw C0RU.createAndThrow();
    }

    public void A03() {
        if (this.A01 != 0) {
            Preconditions.checkState(false);
            throw C0RU.createAndThrow();
        }
        this.A00 = 2;
        this.A07 = 0.5f;
    }

    public void A04(int i) {
        if (i >= 0) {
            ShapeDrawable[] shapeDrawableArr = this.A0B;
            if (i < shapeDrawableArr.length) {
                C2D2.A04(this.A0D[i]);
                if (this.A0C[i] != null) {
                    A07(null, i);
                }
                ShapeDrawable shapeDrawable = shapeDrawableArr[i];
                if (shapeDrawable == null || shapeDrawable.getShaderFactory() == null) {
                    return;
                }
                Shape shape = shapeDrawable.getShape();
                shapeDrawable.setShaderFactory(null);
                shapeDrawable.getPaint().setShader(null);
                shapeDrawable.setShape(shape);
                return;
            }
        }
        Preconditions.checkArgument(false);
        throw C0RU.createAndThrow();
    }

    public void A05(int i) {
        ShapeDrawable[] shapeDrawableArr;
        int length;
        if (i < 0 || i > (length = (shapeDrawableArr = this.A0B).length)) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        if (i != this.A01) {
            if (shapeDrawableArr[0] == null) {
                shapeDrawableArr[0] = A00();
            }
            for (int i2 = 1; i2 < length; i2++) {
                if (i2 >= i) {
                    shapeDrawableArr[i2] = null;
                    C2D2[] c2d2Arr = this.A0D;
                    C2D2.A04(c2d2Arr[i2]);
                    c2d2Arr[i2] = null;
                    if (this.A0C[i2] != null) {
                        A07(null, i2);
                    }
                } else if (shapeDrawableArr[i2] == null) {
                    shapeDrawableArr[i2] = A00();
                }
            }
            this.A01 = i;
            if (this.A00 != 2) {
                A01();
                return;
            }
            if (i == 0 || i == 1) {
                A02(0, 90.0f, 360.0f);
                return;
            }
            if (i == 2) {
                A02(0, 90.0f, 180.0f);
                A02(1, 270.0f, 180.0f);
            } else {
                A02(0, 90.0f, 180.0f);
                A02(1, 270.0f, 90.0f);
                A02(2, 0.0f, 90.0f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A06(C2D2 c2d2, int i) {
        Bitmap bitmapA0D;
        if (i < 0 || i >= this.A01) {
            C18960nH.A0P("ThreadTileDrawable", "tileIndex was %d, expected value in [0, %d)", AnonymousClass001.A1a(Integer.valueOf(i), this.A01));
            return;
        }
        C2D2[] c2d2Arr = this.A0D;
        C2D2.A04(c2d2Arr[i]);
        c2d2Arr[i] = c2d2;
        C4LQ c4lq = (C4LQ) c2d2.A09();
        if (c4lq instanceof C2D5) {
            bitmapA0D = ((C2D5) c4lq).A04;
        } else {
            if (!(c4lq instanceof C5H0)) {
                return;
            }
            C110695Gz c110695GzA00 = ((C5H0) c4lq).A00();
            Preconditions.checkNotNull(c110695GzA00);
            C2D2 c2d2A00 = c110695GzA00.A00();
            if (c2d2A00 == null) {
                return;
            } else {
                bitmapA0D = AbstractC22353AkE.A0D(c2d2A00);
            }
        }
        if (bitmapA0D != null) {
            ShapeDrawable shapeDrawable = this.A0B[i];
            Shape shape = shapeDrawable.getShape();
            shapeDrawable.setShaderFactory(new C5EO(bitmapA0D, shape instanceof InterfaceC162917jb ? (InterfaceC162917jb) shape : null));
            shapeDrawable.setShape(shape);
        }
    }

    public void A07(C37850Hyp c37850Hyp, int i) {
        C37850Hyp[] c37850HypArr = this.A0C;
        C37850Hyp c37850Hyp2 = c37850HypArr[i];
        if (c37850Hyp2 != c37850Hyp) {
            if (c37850Hyp2 != null) {
                c37850Hyp2.A04.AGF();
                c37850Hyp2.A04 = null;
                c37850Hyp2.A05 = null;
                C37850Hyp.A09.Cmm(c37850Hyp2);
            }
            c37850HypArr[i] = c37850Hyp;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        ShapeDrawable[] shapeDrawableArr = this.A0B;
        if (shapeDrawableArr[0] == null) {
            shapeDrawableArr[0] = A00();
        }
        if (this.A05) {
            canvas.drawCircle(bounds.exactCenterX(), bounds.exactCenterY(), (AbstractC36435HSq.A03(bounds) / 2.0f) - 0.5f, this.A0A);
        }
        for (ShapeDrawable shapeDrawable : shapeDrawableArr) {
            if (shapeDrawable != null) {
                shapeDrawable.draw(canvas);
            }
        }
        if (!this.A06 || this.A01 <= 1) {
            return;
        }
        int i = bounds.left;
        int i2 = bounds.top;
        int i3 = bounds.right;
        int i4 = bounds.bottom;
        int i5 = i + ((int) ((i3 - i) * this.A07));
        int i6 = ((i4 - i2) / 2) + i2;
        float f = i5;
        Paint paint = this.A03;
        canvas.drawLine(f, i2, f, i4, paint);
        if (this.A01 > 2) {
            float f2 = i6;
            canvas.drawLine(i5, f2, i3, f2, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A02;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A02;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        int iResolveOpacity = 0;
        for (ShapeDrawable shapeDrawable : this.A0B) {
            if (shapeDrawable != null) {
                iResolveOpacity = Drawable.resolveOpacity(iResolveOpacity, shapeDrawable.getOpacity());
            }
        }
        return iResolveOpacity;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    @NeverInline
    public void setAlpha(int i) {
        this.A08 = i;
        for (ShapeDrawable shapeDrawable : this.A0B) {
            if (shapeDrawable != null) {
                shapeDrawable.setAlpha(i);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        if (this.A00 != 2) {
            A01();
            return;
        }
        for (ShapeDrawable shapeDrawable : this.A0B) {
            if (shapeDrawable != null) {
                shapeDrawable.setBounds(i, i2, i3, i4);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    @NeverInline
    public void setColorFilter(ColorFilter colorFilter) {
        this.A09 = colorFilter;
        for (ShapeDrawable shapeDrawable : this.A0B) {
            if (shapeDrawable != null) {
                shapeDrawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
