package p000X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HiX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37100HiX extends Drawable {
    public int A00;
    public Function1 A01;
    public boolean A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public final String A08;
    public final LinkedHashMap A09;
    public final int A0A;
    public final Paint A0B;

    public C37100HiX(String str) {
        this.A08 = str;
        this.A0A = -16711936;
        this.A02 = true;
        this.A09 = C18N.A10();
        this.A0B = AbstractC36435HSq.A0V(1);
        this.A00 = 4;
        this.A09.clear();
        this.A00 = 4;
        this.A01 = null;
        invalidateSelf();
    }

    public static void A00(Canvas canvas, Paint paint, Drawable drawable, int i) {
        paint.setColor(i);
        canvas.drawRect(drawable.getBounds().left, drawable.getBounds().top, drawable.getBounds().right, drawable.getBounds().bottom, paint);
    }

    private final void A01(Canvas canvas, String str, String str2, int i) {
        C18P.A1I(str, str2);
        String strA0Z = AbstractC10760Rg.A0Z(str, ": ");
        Paint paint = this.A0B;
        float fMeasureText = paint.measureText(strA0Z);
        float fMeasureText2 = paint.measureText(str2);
        paint.setColor(1711276032);
        int i2 = this.A03;
        int i3 = this.A04;
        canvas.drawRect(i2 - 4, i3 + 8, i2 + fMeasureText + fMeasureText2 + 4.0f, (i3 - this.A05) + 8, paint);
        paint.setColor(-1);
        canvas.drawText(strA0Z, this.A03, this.A04, paint);
        paint.setColor(i);
        canvas.drawText(str2, this.A03 + fMeasureText, this.A04, paint);
        this.A04 += this.A05;
    }

    private final void A02(Rect rect) {
        LinkedHashMap linkedHashMap = this.A09;
        if (linkedHashMap.isEmpty() || this.A00 <= 0) {
            return;
        }
        int iMin = Math.min(72, Math.max(16, Math.min(rect.width() / this.A00, rect.height() / linkedHashMap.size())));
        this.A0B.setTextSize(iMin);
        this.A05 = iMin + 8;
        this.A06 = rect.left + 10;
        this.A07 = rect.top + 10 + iMin;
    }

    public final void A03(String str, String str2, int i) {
        C24750yX.A0I(str, str2);
        this.A09.put(str, C18O.A09(str2, i));
        this.A00 = Math.max(str2.length(), this.A00);
        A02(AbstractC36436HSr.A0J(this));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        Paint paint = this.A0B;
        AbstractC36435HSq.A1Q(paint);
        paint.setStrokeWidth(2.0f);
        A00(canvas, paint, this, -26624);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        A00(canvas, paint, this, 0);
        paint.setStyle(style);
        paint.setStrokeWidth(0.0f);
        paint.setColor(-1);
        this.A03 = this.A06;
        this.A04 = this.A07;
        if (this.A02) {
            A01(canvas, "Vito", this.A08, this.A0A);
        }
        Iterator itA10 = AnonymousClass001.A10(this.A09);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            Pair pair = (Pair) entryA13.getValue();
            Object obj = pair.first;
            C24750yX.A0B(obj);
            Object obj2 = pair.second;
            C24750yX.A0B(obj2);
            A01(canvas, strA0j, (String) obj, AnonymousClass001.A01(obj2));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        A02(rect);
        Function1 function1 = this.A01;
        if (function1 != null) {
            function1.invoke(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public C37100HiX() {
        this("");
    }
}
