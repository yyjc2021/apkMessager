package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hit, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37122Hit extends Drawable implements Drawable.Callback, InterfaceC44464Kx6 {
    public Drawable A00;
    public C37103Hia A01;

    @Override // p000X.InterfaceC44464Kx6
    public void C8L() {
        Object obj = this.A00;
        if (obj instanceof InterfaceC44464Kx6) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.smartcapture.ui.onboarding.OnboardingDrawable");
            ((InterfaceC44464Kx6) obj).C8L();
        }
        this.A01.stop();
    }

    @Override // p000X.InterfaceC44464Kx6
    public void CeO() {
        Object obj = this.A00;
        if (obj instanceof InterfaceC44464Kx6) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.smartcapture.ui.onboarding.OnboardingDrawable");
            ((InterfaceC44464Kx6) obj).CeO();
        }
        this.A01.start();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        this.A00.draw(canvas);
        this.A01.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.A00.getConstantState();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A00.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A00.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.A00.mutate();
        return this;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        AbstractC36440HSv.A0s(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        Drawable drawable = this.A00;
        drawable.setBounds(i, i2, i3, i4);
        float intrinsicHeight = drawable.getIntrinsicHeight();
        C37103Hia c37103Hia = this.A01;
        float f = (int) c37103Hia.A03;
        float f2 = intrinsicHeight / (6.0f * f);
        int i5 = (i3 + i) / 2;
        int i6 = (int) ((((int) c37103Hia.A04) * f2) / 2.0f);
        int i7 = (int) ((f2 * f) / 2.0f);
        c37103Hia.setBounds(i5 - i6, i4 - (i7 * 3), i5 + i6, i4 - i7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return this.A00.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        AbstractC36440HSv.A0r(this, runnable);
    }
}
