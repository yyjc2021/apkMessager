package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* renamed from: X.KHk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42692KHk implements InterfaceC44540KyM {
    public int A00;
    public int A01;
    public Drawable A02;

    @Override // p000X.InterfaceC44540KyM
    public void APW(Canvas canvas, Paint paint, Rect rect, int i) {
        C24750yX.A0G(paint, 3);
        Drawable drawable = this.A02;
        drawable.setColorFilter(paint.getColorFilter());
        drawable.setAlpha(paint.getAlpha());
        float fA03 = AbstractC36435HSq.A03(rect) / AuM();
        float fHeight = rect.height() / AuL();
        int i2 = i % this.A00;
        float fAuM = rect.left + ((-i2) * AuM());
        float fAuL = rect.top + ((-(i / r0)) * AuL());
        int iSave = canvas.save();
        try {
            canvas.clipRect(rect);
            canvas.scale(fA03, fHeight, rect.left, rect.top);
            canvas.translate(fAuM, fAuL);
            drawable.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // p000X.InterfaceC44540KyM
    public float AuL() {
        return this.A02.getIntrinsicHeight() / this.A01;
    }

    @Override // p000X.InterfaceC44540KyM
    public float AuM() {
        return this.A02.getIntrinsicWidth() / this.A00;
    }
}
