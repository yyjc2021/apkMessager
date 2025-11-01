package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.Choreographer;
import java.util.List;

/* renamed from: X.Hiv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ChoreographerFrameCallbackC37124Hiv extends Drawable implements Choreographer.FrameCallback {
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public Rect A06;
    public TextPaint A07;
    public C40223J5m A08;
    public String A09;
    public List A0A;
    public List A0B;
    public boolean A0C;
    public long A0D;

    private final void A00(Canvas canvas, C40223J5m c40223J5m) {
        TextPaint textPaint = this.A07;
        textPaint.setTextSize(c40223J5m.A01);
        String str = c40223J5m.A05;
        int length = str.length();
        Rect rect = this.A06;
        textPaint.getTextBounds(str, 0, length, rect);
        canvas.drawText(str, c40223J5m.A03 - (AbstractC36435HSq.A03(rect) / 2.0f), (c40223J5m.A04 + c40223J5m.A00) - (rect.height() / 2.0f), textPaint);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        C40223J5m c40223J5m = this.A08;
        if (c40223J5m != null) {
            c40223J5m.A00 = (float) ((Math.sin(Math.toRadians(System.currentTimeMillis() / 8)) * 16.0d) - this.A03);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.A0D != 0) {
            float f = (jCurrentTimeMillis - r6) / 1000.0f;
            List list = this.A0B;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C40223J5m c40223J5m2 = (C40223J5m) list.get(i);
                C24750yX.A0F(c40223J5m2);
                float f2 = c40223J5m2.A02 + ((-1000.0f) * f);
                c40223J5m2.A02 = f2;
                float f3 = c40223J5m2.A04 + (f2 * f);
                c40223J5m2.A04 = f3;
                if (f3 < getBounds().top - (2.0f * c40223J5m2.A01)) {
                    this.A0A.add(c40223J5m2);
                }
            }
            List list2 = this.A0A;
            if (!list2.isEmpty()) {
                list.removeAll(list2);
                list2.clear();
            }
        }
        this.A0D = jCurrentTimeMillis;
        if (this.A08 == null && this.A0B.isEmpty()) {
            this.A0C = false;
        } else {
            Choreographer.getInstance().postFrameCallback(this);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        C40223J5m c40223J5m = this.A08;
        if (c40223J5m != null) {
            A00(canvas, c40223J5m);
        }
        List list = this.A0B;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            C24750yX.A0F(obj);
            A00(canvas, (C40223J5m) obj);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.A07.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.A07.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
