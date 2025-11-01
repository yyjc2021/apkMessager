package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.common.callercontext.CallerContextable;

/* renamed from: X.Hir, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37120Hir extends Drawable implements Drawable.Callback, InterfaceC44452Kwu, CallerContextable {
    public static final String __redex_internal_original_name = "MessageReactionsAnimationFaceDrawable";
    public int A00;
    public int A01;
    public Context A02;
    public Paint A03;
    public Drawable A04;
    public InterfaceC76673fl A05;
    public C184108lM A06;
    public C53472Zx A07;

    @Override // p000X.InterfaceC44452Kwu
    public void Bpd() {
        this.A07.A04();
    }

    @Override // p000X.InterfaceC44452Kwu
    public void C0D() {
        this.A07.A05();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        Drawable drawable = (Drawable) this.A07.A0C;
        drawable.setBounds(bounds);
        canvas.save();
        float f = (bounds.right - bounds.left) / 2;
        float f2 = this.A00;
        canvas.translate(f2, f2);
        Paint paint = this.A03;
        AnonymousClass066.A00(paint);
        canvas.drawCircle(bounds.left + f, bounds.top + f, (this.A00 / 2) + f, paint);
        drawable.draw(canvas);
        canvas.restore();
        Drawable drawable2 = this.A04;
        if (drawable2 != null) {
            int i = bounds.right;
            int i2 = this.A01;
            int i3 = i - i2;
            int i4 = bounds.bottom;
            int i5 = i4 - i2;
            drawable2.setBounds(i3, i5, i, i4);
            canvas.save();
            float f3 = (i - i3) / 2;
            float f4 = this.A00;
            canvas.translate(f4, f4);
            Paint paint2 = this.A03;
            AnonymousClass066.A00(paint2);
            canvas.drawCircle(i3 + f3, i5 + f3, (this.A00 / 2) + f3, paint2);
            this.A04.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        float intrinsicHeight = ((Drawable) this.A07.A0C).getIntrinsicHeight();
        Paint paint = this.A03;
        AnonymousClass066.A00(paint);
        return (int) (intrinsicHeight + (paint.getStrokeWidth() * 2.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        float intrinsicWidth = ((Drawable) this.A07.A0C).getIntrinsicWidth();
        Paint paint = this.A03;
        AnonymousClass066.A00(paint);
        return (int) (intrinsicWidth + (paint.getStrokeWidth() * 2.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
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
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }
}
