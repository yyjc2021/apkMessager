package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.Hix, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37126Hix extends Drawable implements InterfaceC44083Kqo {
    public int A02;
    public int A03;
    public int A04;
    public long A07;
    public InterfaceC84623wX A08;
    public HashMap A0A;
    public int A0B;
    public int A0C;
    public int A05 = 80;
    public final Paint A0E = AbstractC36437HSs.A0T();
    public final Matrix A0D = AbstractC36435HSq.A0T();
    public final Rect A0F = AbstractC36435HSq.A0Y();
    public final RectF A0G = AbstractC36435HSq.A0a();
    public int A06 = -1;
    public int A00 = -1;
    public int A01 = -1;
    public String A09 = "none";

    public C37126Hix() {
        this.A0A = AnonymousClass001.A0w();
        this.A0A = AnonymousClass001.A0w();
        invalidateSelf();
        this.A07 = -1L;
        invalidateSelf();
    }

    private void A00(Canvas canvas, String str, String str2, int i) {
        String strA0Z = AbstractC10760Rg.A0Z(str, ": ");
        Paint paint = this.A0E;
        float fMeasureText = paint.measureText(strA0Z);
        float fMeasureText2 = paint.measureText(str2);
        paint.setColor(1711276032);
        int i2 = this.A0B;
        int i3 = this.A0C;
        canvas.drawRect(i2 - 4, i3 + 8, i2 + fMeasureText + fMeasureText2 + 4.0f, i3 + this.A02 + 8, paint);
        paint.setColor(-1);
        canvas.drawText(strA0Z, this.A0B, this.A0C, paint);
        paint.setColor(i);
        canvas.drawText(str2, this.A0B + fMeasureText, this.A0C, paint);
        this.A0C += this.A02;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        Paint paint = this.A0E;
        AbstractC36435HSq.A1Q(paint);
        paint.setStrokeWidth(2.0f);
        AbstractC36439HSu.A13(canvas, paint, bounds, -26624);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        AbstractC36439HSu.A13(canvas, paint, bounds, 0);
        paint.setStyle(style);
        paint.setStrokeWidth(0.0f);
        paint.setColor(-1);
        this.A0B = this.A03;
        this.A0C = this.A04;
        A00(canvas, "ID", this.A09, -1);
        Object[] objArrA1a = AnonymousClass001.A1a(Integer.valueOf(bounds.width()), bounds.height());
        Locale locale = Locale.US;
        A00(canvas, "D", String.format(locale, "%dx%d", objArrA1a), -1);
        if (bounds.height() > 0) {
            A00(canvas, "DAR", String.valueOf(Float.valueOf(AbstractC36435HSq.A03(bounds) / bounds.height())), -1);
        }
        int i = this.A06;
        int i2 = this.A00;
        InterfaceC84623wX interfaceC84623wX = this.A08;
        int iA01 = AbstractC22355AkG.A01(this);
        int iA0C = AbstractC36437HSs.A0C(this);
        int i3 = -65536;
        if (iA01 > 0 && iA0C > 0 && i > 0 && i2 > 0) {
            if (interfaceC84623wX != null) {
                Rect rect = this.A0F;
                rect.top = 0;
                rect.left = 0;
                rect.right = iA01;
                rect.bottom = iA0C;
                Matrix matrix = this.A0D;
                matrix.reset();
                interfaceC84623wX.BKr(matrix, rect, 0.0f, 0.0f, i, i2);
                RectF rectF = this.A0G;
                rectF.top = 0.0f;
                rectF.left = 0.0f;
                rectF.right = i;
                rectF.bottom = i2;
                matrix.mapRect(rectF);
                int iWidth = (int) rectF.width();
                int iHeight = (int) rectF.height();
                iA01 = Math.min(iA01, iWidth);
                iA0C = Math.min(iA0C, iHeight);
            }
            float f = iA01;
            float f2 = f * 0.1f;
            float f3 = f * 0.5f;
            float f4 = iA0C;
            float f5 = 0.1f * f4;
            float f6 = f4 * 0.5f;
            int iA0D = AbstractC36435HSq.A0D(i, iA01);
            int iA0D2 = AbstractC36435HSq.A0D(i2, iA0C);
            float f7 = iA0D;
            if (f7 < f2 && iA0D2 < f5) {
                i3 = -16711936;
            } else if (f7 < f3 && iA0D2 < f6) {
                i3 = -256;
            }
        }
        A00(canvas, "I", String.format(locale, "%dx%d", AnonymousClass001.A1a(Integer.valueOf(this.A06), this.A00)), i3);
        int i4 = this.A00;
        if (i4 > 0) {
            A00(canvas, "IAR", String.valueOf(Float.valueOf(this.A06 / i4)), -1);
        }
        A00(canvas, "I", String.format(locale, "%d KiB", AnonymousClass001.A1Z(this.A01 / 1024)), -1);
        InterfaceC84623wX interfaceC84623wX2 = this.A08;
        if (interfaceC84623wX2 != null) {
            A00(canvas, "scale", String.valueOf(interfaceC84623wX2), -1);
        }
        long j = this.A07;
        if (j >= 0) {
            A00(canvas, "t", String.format(locale, "%d ms", Long.valueOf(j)), -1);
        }
        Iterator itA10 = AnonymousClass001.A10(this.A0A);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            A00(canvas, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13), -1);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int iMin = Math.min(40, Math.max(10, Math.min(rect.width() / 8, rect.height() / 9)));
        this.A0E.setTextSize(iMin);
        int i = iMin + 8;
        this.A02 = i;
        int i2 = this.A05;
        if (i2 == 80) {
            this.A02 = -i;
        }
        this.A03 = rect.left + 10;
        this.A04 = i2 == 80 ? rect.bottom - 10 : rect.top + 10 + 10;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
