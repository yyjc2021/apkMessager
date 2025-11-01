package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.7ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168127ti implements InterfaceC22278Aiy {
    public final Integer A00;
    public final C144736pJ A01;

    public C168127ti(C144736pJ c144736pJ, Integer num) {
        C24750yX.A0G(num, 2);
        this.A01 = c144736pJ;
        this.A00 = num;
    }

    @Override // p000X.InterfaceC22278Aiy
    public Drawable Aas(String str, List list, int i) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(list, 2);
        C170637xv c170637xv = null;
        if (!list.isEmpty() && list.size() >= 2) {
            if (this.A00 == C0RG.A01) {
                Drawable drawable = new Drawable() { // from class: X.99R
                    public static final PorterDuffXfermode A03 = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
                    public static final PorterDuffXfermode A04 = new PorterDuffXfermode(PorterDuff.Mode.OVERLAY);
                    public int A00;
                    public final Paint A01;
                    public final Paint A02;

                    {
                        Paint paint = new Paint();
                        paint.setXfermode(A03);
                        this.A02 = paint;
                        Paint paint2 = new Paint();
                        paint2.setXfermode(A04);
                        paint2.setColor(-1);
                        paint2.setAlpha(0);
                        this.A01 = paint2;
                        this.A00 = 255;
                    }

                    @Override // android.graphics.drawable.Drawable
                    public void draw(Canvas canvas) {
                        C24750yX.A0G(canvas, 0);
                        canvas.drawRect(getBounds(), this.A02);
                        if (this.A00 != 255) {
                            canvas.drawRect(getBounds(), this.A01);
                        }
                    }

                    @Override // android.graphics.drawable.Drawable
                    public int getOpacity() {
                        return -1;
                    }

                    @Override // android.graphics.drawable.Drawable
                    @NeverInline
                    public void setAlpha(int i2) {
                        this.A00 = i2;
                        this.A01.setAlpha(255 - i2);
                        this.A02.setAlpha(i2);
                        invalidateSelf();
                    }

                    @Override // android.graphics.drawable.Drawable
                    public void setColorFilter(ColorFilter colorFilter) {
                    }
                };
                drawable.setAlpha(i);
                return drawable;
            }
            C144736pJ c144736pJ = this.A01;
            if (c144736pJ == null) {
                C18960nH.A0F("GradientDrawableFactory", "No offsetTracker for V1 factory");
                return null;
            }
            c170637xv = new C170637xv(c144736pJ, str);
            c170637xv.A02 = AbstractC12100Xa.A18(list);
            C170637xv.A00(c170637xv);
            C144736pJ c144736pJ2 = c170637xv.A06;
            String str2 = c170637xv.A07;
            C24750yX.A0G(str2, 0);
            Number number = (Number) c144736pJ2.A00.get(str2);
            if (number != null) {
                C9HO c9hoA00 = C144736pJ.A00(c144736pJ2.A04.A02(), c144736pJ2, number.intValue());
                if (c9hoA00 != null) {
                    C170637xv.A01(c170637xv, c9hoA00);
                }
            }
            c170637xv.setAlpha(i);
        }
        return c170637xv;
    }
}
