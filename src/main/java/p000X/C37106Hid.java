package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$drawable.C01892;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hid, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37106Hid extends Drawable implements Animatable, Drawable.Callback {
    public int A00;
    public boolean A01 = true;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final AnimationDrawable A05;
    public final AnimationDrawable A06;

    public C37106Hid(Context context) {
        Drawable drawable = context.getDrawable(C01892.ig_msgr_power_ups_fire);
        C24750yX.A0F(drawable);
        InterfaceC44540KyM interfaceC44540KyMA00 = AbstractC40475JFu.A00(C18N.A0F(context), drawable, 18);
        int iA05 = AbstractC08010Dg.A01.A05(18);
        int[] iArr = new int[18];
        int i = 0;
        do {
            iArr[i] = (iA05 + i) % 18;
            i++;
        } while (i < 18);
        AnimationDrawable animationDrawableA00 = A00(interfaceC44540KyMA00, iArr);
        animationDrawableA00.setBounds(0, 0, animationDrawableA00.getIntrinsicWidth(), animationDrawableA00.getIntrinsicHeight());
        animationDrawableA00.setCallback(this);
        this.A05 = animationDrawableA00;
        int[] iArr2 = new int[18];
        int i2 = 0;
        do {
            iArr2[i2] = ((iA05 + 9) + i2) % 18;
            i2++;
        } while (i2 < 18);
        AnimationDrawable animationDrawableA002 = A00(interfaceC44540KyMA00, iArr2);
        animationDrawableA002.setBounds(0, 0, animationDrawableA002.getIntrinsicWidth(), animationDrawableA002.getIntrinsicHeight());
        animationDrawableA002.setCallback(this);
        this.A06 = animationDrawableA002;
    }

    public static final AnimationDrawable A00(InterfaceC44540KyM interfaceC44540KyM, int[] iArr) {
        AnimationDrawable animationDrawable = new AnimationDrawable();
        int i = 0;
        do {
            int i2 = iArr[i];
            C37070Hi3 c37070Hi3 = new C37070Hi3();
            c37070Hi3.A02 = interfaceC44540KyM;
            c37070Hi3.A01 = AbstractC36435HSq.A0V(7);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (c37070Hi3.A00 != i2) {
                c37070Hi3.A00 = i2;
                c37070Hi3.invalidateSelf();
            }
            animationDrawable.addFrame(c37070Hi3, 42);
            i++;
        } while (i < 18);
        return animationDrawable;
    }

    private final boolean A01(Drawable drawable) {
        if (this.A02 || !drawable.equals(this.A05)) {
            return !this.A04 && drawable.equals(this.A06);
        }
        return true;
    }

    public final void A02(boolean z) {
        if (this.A04 != z) {
            this.A04 = z;
            if (!z && this.A03) {
                this.A06.start();
            } else {
                this.A06.stop();
                invalidateSelf();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave;
        C24750yX.A0G(canvas, 0);
        if (this.A01) {
            this.A01 = false;
            int i = (this.A00 * 9) / 10;
            AnimationDrawable animationDrawable = this.A05;
            int iA01 = (getBounds().left + i) - AbstractC22355AkG.A01(animationDrawable);
            int i2 = getBounds().bottom;
            animationDrawable.setBounds(iA01, i2 - AbstractC36437HSs.A0C(animationDrawable), AbstractC22355AkG.A01(animationDrawable) + iA01, i2);
            AnimationDrawable animationDrawable2 = this.A06;
            int i3 = getBounds().right - i;
            int i4 = getBounds().bottom;
            animationDrawable2.setBounds(i3, i4 - AbstractC36437HSs.A0C(animationDrawable2), AbstractC22355AkG.A01(animationDrawable2) + i3, i4);
        }
        if (!this.A02) {
            iSave = canvas.save();
            try {
                AnimationDrawable animationDrawable3 = this.A05;
                Rect rectA0J = AbstractC36436HSr.A0J(animationDrawable3);
                canvas.scale(0.95f, 0.95f, rectA0J.right, rectA0J.bottom);
                animationDrawable3.draw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
        if (this.A04) {
            return;
        }
        iSave = canvas.save();
        AnimationDrawable animationDrawable4 = this.A06;
        Rect rectA0J2 = AbstractC36436HSr.A0J(animationDrawable4);
        canvas.scale(0.85f, 0.85f, rectA0J2.left, rectA0J2.bottom);
        canvas.scale(-1.0f, 1.0f, rectA0J2.centerX(), rectA0J2.bottom);
        animationDrawable4.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        if (A01(drawable)) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.A03;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        this.A01 = true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        C24750yX.A0I(drawable, runnable);
        if (A01(drawable)) {
            scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A05.setAlpha(i);
        this.A06.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A05.setColorFilter(colorFilter);
        this.A06.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.A03 = true;
        if (!this.A02) {
            this.A05.start();
        }
        if (this.A04) {
            return;
        }
        this.A06.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.A03 = false;
        this.A05.stop();
        this.A06.stop();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        C24750yX.A0I(drawable, runnable);
        if (A01(drawable)) {
            unscheduleSelf(runnable);
        }
    }
}
