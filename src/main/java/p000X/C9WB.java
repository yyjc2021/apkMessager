package p000X;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;

/* renamed from: X.9WB */
/* loaded from: classes5.dex */
public final class C9WB extends AbstractC23022Avb {
    public float A00;
    public float A01;
    public ValueAnimator A02;
    public GradientDrawable A03;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        GradientDrawable gradientDrawable = this.A03;
        gradientDrawable.setBounds(getBounds().left, getBounds().bottom - 100, getBounds().right, getBounds().bottom);
        float fCenterX = getBounds().centerX();
        int iSave = canvas.save();
        canvas.rotate(this.A01, fCenterX + 0.0f, getBounds().bottom - (100.0f * 0.5f));
        try {
            float f = this.A00;
            iSave = canvas.save();
            canvas.translate(0.0f, f);
            try {
                gradientDrawable.draw(canvas);
                canvas.restoreToCount(iSave);
                invalidateSelf();
            } finally {
                canvas.restoreToCount(iSave);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        this.A02.cancel();
        this.A01 = 0.0f;
        this.A00 = 0.0f;
        ValueAnimator valueAnimator = this.A02;
        valueAnimator.setDuration(300L);
        valueAnimator.addUpdateListener(new C1921693w(this, 2));
        C0ID.A00(valueAnimator);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
