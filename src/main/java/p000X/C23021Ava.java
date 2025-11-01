package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.Ava, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23021Ava extends Drawable implements Drawable.Callback {
    public float A00;
    public Path A01;
    public Drawable A02;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        float fA01 = AbstractC22355AkG.A01(this);
        Path path = this.A01;
        path.reset();
        float[] fArr = new float[8];
        fArr[0] = 0.0f;
        AbstractC22360AkL.A1U(fArr, 0.0f);
        AbstractC165637oT.A1U(fArr, fA01);
        Rect bounds = getBounds();
        C24750yX.A0C(bounds);
        path.addRoundRect(new RectF(bounds), fArr, Path.Direction.CW);
        canvas.clipPath(path);
        float f = this.A00;
        canvas.scale(f, f, AbstractC22355AkG.A01(this) / 2.0f, getBounds().bottom);
        this.A02.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.A02.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        this.A02.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        C24750yX.A0G(runnable, 1);
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A02.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A02.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return this.A02.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        C24750yX.A0G(runnable, 1);
        unscheduleSelf(runnable);
    }
}
