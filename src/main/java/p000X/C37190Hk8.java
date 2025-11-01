package p000X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.style.ReplacementSpan;
import android.view.View;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Hk8 */
/* loaded from: classes8.dex */
public class C37190Hk8 extends ReplacementSpan implements Drawable.Callback {
    public Resources A00;
    public Drawable.Callback A01;
    public View A02;
    public C7n7 A03;
    public C36587HZx A04;
    public Function0 A05;

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        AbstractC165617oR.A1U(canvas, 0, paint);
        this.A04.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        C24750yX.A0G(paint, 0);
        return this.A04.getSize(paint, charSequence, i, i2, fontMetricsInt);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        View view = this.A02;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        C24750yX.A0G(runnable, 1);
        View view = this.A02;
        if (view != null) {
            view.postDelayed(runnable, j - SystemClock.uptimeMillis());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        C24750yX.A0G(runnable, 1);
        View view = this.A02;
        if (view != null) {
            view.removeCallbacks(runnable);
        }
    }
}
