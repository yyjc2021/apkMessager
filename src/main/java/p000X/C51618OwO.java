package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* renamed from: X.OwO */
/* loaded from: classes10.dex */
public final class C51618OwO extends AbstractC53782Qb4 implements InterfaceC55785RpZ {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public Paint A0A;
    public RectF A0B;
    public boolean A0C;

    @Override // p000X.AbstractC53782Qb4
    public void A08(Canvas canvas) {
        float width = super.A08.A0E.getWidth();
        float f = this.A06;
        float f2 = (width - f) - r1.A07;
        this.A02 = f2;
        float f3 = f + r1.A08;
        this.A04 = f3;
        RectF rectF = this.A0B;
        float f4 = this.A03;
        rectF.set(f2 - f4, f3, f2, f4 + f3);
        float f5 = f4 / 2.0f;
        float f6 = this.A02 - f5;
        float f7 = f5 + this.A04;
        float f8 = this.A07;
        float f9 = f8 + this.A08;
        Paint paint = this.A0A;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.A0C ? -2236963 : -1);
        paint.setAlpha(230);
        canvas.drawRect(rectF, paint);
        paint.setColor(-7829368);
        canvas.drawCircle(f6, f7, this.A05, paint);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.A09);
        canvas.drawCircle(f6, f7, f8, paint);
        canvas.drawLine(f6, f7 - f8, f6, f7 - f9, paint);
        canvas.drawLine(f6, f7 + f8, f6, f7 + f9, paint);
        canvas.drawLine(f6 - f8, f7, f6 - f9, f7, paint);
        canvas.drawLine(f6 + f8, f7, f6 + f9, f7, paint);
        paint.setStrokeWidth(this.A00);
        paint.setColor(-3355444);
        canvas.drawRect(rectF, paint);
    }

    @Override // p000X.InterfaceC55785RpZ
    public Rect AgF() {
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        this.A0B.roundOut(rectA0Y);
        return rectA0Y;
    }

    @Override // p000X.InterfaceC55785RpZ
    public String AgH() {
        return super.A07.getResources().getString(2132028986);
    }
}
