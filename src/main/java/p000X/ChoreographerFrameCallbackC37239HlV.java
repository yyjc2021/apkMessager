package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.Choreographer;
import android.view.View;

/* renamed from: X.HlV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ChoreographerFrameCallbackC37239HlV extends View implements Choreographer.FrameCallback {
    public float A00;
    public boolean A01;
    public float A02;
    public Paint A03;
    public final RectF A04;
    public final /* synthetic */ C37326Hnd A05;

    /* JADX WARN: Illegal instructions before constructor call */
    public ChoreographerFrameCallbackC37239HlV(Context context, Paint paint, C37326Hnd c37326Hnd, float f) {
        boolean zA1Y = AbstractC22357AkI.A1Y(paint);
        this.A05 = c37326Hnd;
        super(context, null, zA1Y ? 1 : 0);
        this.A04 = AbstractC36435HSq.A0a();
        this.A03 = paint;
        this.A00 = f;
        this.A02 = f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        invalidate();
        Choreographer.getInstance().postFrameCallback(this);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1986377233);
        super.onDetachedFromWindow();
        if (this.A01) {
            Choreographer.getInstance().removeFrameCallback(this);
            this.A01 = false;
        }
        C0DX.A0C(-570602103, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        float f = this.A00;
        float f2 = this.A02;
        float fMax = Math.max(f, f2);
        float fA05 = AbstractC36435HSq.A05(this) / 2.0f;
        RectF rectF = this.A04;
        float f3 = fMax / 2.0f;
        rectF.set(0.0f, fA05 - f3, f2, fA05 + f3);
        float f4 = f2 / 2.0f;
        canvas.drawRoundRect(rectF, f4, f4, this.A03);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        if (isShown()) {
            if (this.A01) {
                return;
            }
            Choreographer.getInstance().postFrameCallback(this);
            this.A01 = true;
            return;
        }
        if (this.A01) {
            Choreographer.getInstance().removeFrameCallback(this);
            this.A01 = false;
        }
    }
}
