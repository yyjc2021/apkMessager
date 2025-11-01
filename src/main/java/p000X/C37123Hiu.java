package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Hiu */
/* loaded from: classes8.dex */
public final class C37123Hiu extends Drawable implements Drawable.Callback, InterfaceC164477mF {
    public float A00;
    public C1Ae A01;
    public C273418w A02;
    public C37097HiU A03;
    public C37084HiH A04;
    public C37116Hin A05;
    public C113475Ty A06;
    public Integer A07;
    public Integer A08;

    private final void A00(Canvas canvas, Integer num, float f) {
        Drawable drawable;
        String str;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            drawable = this.A03;
        } else if (iIntValue == 1) {
            drawable = this.A04;
        } else {
            if (iIntValue != 2) {
                Integer num2 = this.A07;
                if (num2 != null) {
                    switch (num2.intValue()) {
                        case 1:
                            str = "RING";
                            break;
                        case 2:
                            str = "USER";
                            break;
                        default:
                            str = "EMOJI";
                            break;
                    }
                } else {
                    str = StrictModeDI.empty;
                }
                throw C18O.A0W("Unsupported handle type: ", str);
            }
            drawable = this.A05;
        }
        float intrinsicWidth = (this.A00 - r4.getIntrinsicWidth()) / 2.0f;
        float intrinsicHeight = (this.A00 - r4.getIntrinsicHeight()) / 2.0f;
        canvas.save();
        canvas.translate(intrinsicWidth, intrinsicHeight);
        canvas.scale(f, f, getBounds().exactCenterX(), getBounds().exactCenterY());
        drawable.draw(canvas);
        canvas.restore();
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
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        float f = (float) this.A06.A09.A00;
        Integer num = this.A08;
        if (num != null && f < 1.0f) {
            A00(canvas, num, 1.0f - f);
        }
        Integer num2 = this.A07;
        if (num2 == null || f <= 0.0f) {
            return;
        }
        A00(canvas, num2, f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.A00;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A03.setAlpha(i);
        this.A04.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        this.A03.setBounds(i, i2, i3, i4);
        this.A04.setBounds(i, i2, i3, i4);
        this.A05.setBounds(i, i2, i3, i4);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A03.setColorFilter(colorFilter);
        this.A04.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }
}
