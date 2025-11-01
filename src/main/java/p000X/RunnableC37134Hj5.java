package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.AnimationUtils;

/* renamed from: X.Hj5 */
/* loaded from: classes8.dex */
public final class RunnableC37134Hj5 extends Drawable implements Runnable, Animatable {
    public static final String __redex_internal_original_name = "TypingItemDotsDrawable";
    public Context A00;
    public Drawable A01;
    public HTL A02;
    public HTL A03;
    public J5K A04;
    public C40167J3g A05;
    public J2Q A06;
    public boolean A07;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Rect rectA0J = AbstractC36436HSr.A0J(this);
        int i = rectA0J.left;
        int i2 = 0;
        do {
            J5K j5k = this.A04;
            int i3 = j5k.A00;
            int iRound = (((rectA0J.bottom - rectA0J.top) + i3) / 2) + Math.round(AbstractC22361AkM.A00(this.A05.A01[i2]));
            Drawable drawable = this.A01;
            C24750yX.A0F(drawable);
            drawable.setBounds(i, iRound - i3, i3 + i, iRound);
            drawable.draw(canvas);
            i += i3 + j5k.A01;
            i2++;
        } while (i2 < 3);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A04.A02;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A04.A03;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.A04.A02;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.A04.A03;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.A07;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (isRunning()) {
            invalidateSelf();
            scheduleSelf(this, AnimationUtils.currentAnimationTimeMillis() + 16);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.A01;
        C24750yX.A0F(drawable);
        drawable.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (isRunning()) {
            return;
        }
        this.A07 = true;
        C0ID.A00(this.A05.A00);
        run();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (isRunning()) {
            this.A07 = false;
            this.A05.A00.end();
            unscheduleSelf(this);
        }
    }
}
