package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: X.OwN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51617OwN extends AbstractC53782Qb4 implements InterfaceC55785RpZ {
    public float A00;
    public float A01;
    public Paint A02;
    public Rect A03;
    public RectF A04;
    public RectF A05;
    public Drawable A06;
    public C41761Jn6 A07;
    public Integer A08;

    @Override // p000X.AbstractC53782Qb4
    public void A08(Canvas canvas) {
        Drawable drawable = this.A06;
        drawable.setBounds(this.A03);
        canvas.drawCircle(r1.centerX(), r1.centerY(), r1.width() >> 1, this.A02);
        drawable.setAlpha(76);
        drawable.draw(canvas);
    }

    @Override // p000X.InterfaceC55785RpZ
    public Rect AgF() {
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        this.A05.roundOut(rectA0Y);
        return rectA0Y;
    }

    @Override // p000X.InterfaceC55785RpZ
    public String AgH() {
        return this.A07.A00.getResources().getString(2132025134);
    }
}
