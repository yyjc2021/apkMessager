package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import android.text.style.LineBackgroundSpan;
import android.text.style.LineHeightSpan;

/* renamed from: X.Jyj */
/* loaded from: classes8.dex */
public final class C42164Jyj implements LineBackgroundSpan, LineHeightSpan {
    public int A00;
    public int A01;
    public Layout A02;
    public C40146J2k A03;

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
    }

    @Override // android.text.style.LineBackgroundSpan
    public void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, int i8) {
        float f;
        float f2;
        boolean zA0Q = C24750yX.A0Q(0, canvas, paint);
        int i9 = this.A01;
        if (i7 <= i9 || i6 >= this.A00) {
            return;
        }
        boolean zA1P = AnonymousClass001.A1P(i8, this.A02.getLineForOffset(i9));
        boolean z = i8 == this.A02.getLineForOffset(this.A00 - (zA0Q ? 1 : 0));
        Layout layout = this.A02;
        float primaryHorizontal = zA1P ? layout.getPrimaryHorizontal(this.A01) : layout.getLineLeft(i8);
        Layout layout2 = this.A02;
        RectF rectFA0b = AbstractC36435HSq.A0b(primaryHorizontal, i3, z ? layout2.getPrimaryHorizontal(this.A00) : layout2.getLineRight(i8), i5);
        float f3 = zA1P ? this.A03.A00.A02 : 0.0f;
        if (z) {
            C40205J4t c40205J4t = this.A03.A00;
            f = c40205J4t.A03;
            f2 = c40205J4t.A01;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        float f4 = zA1P ? this.A03.A00.A00 : 0.0f;
        float[] fArr = new float[8];
        fArr[0] = f3;
        fArr[zA0Q ? 1 : 0] = f3;
        fArr[2] = f;
        fArr[3] = f;
        AbstractC36439HSu.A1Y(fArr, f2, f4);
        Path pathA0W = AbstractC36435HSq.A0W();
        pathA0W.addRoundRect(rectFA0b, fArr, Path.Direction.CW);
        Integer num = this.A03.A01;
        if (num != null) {
            int iIntValue = num.intValue();
            Paint paint2 = new Paint(paint);
            AbstractC36437HSs.A18(iIntValue, paint2);
            paint2.setAntiAlias(zA0Q);
            canvas.drawPath(pathA0W, paint2);
        }
    }
}
