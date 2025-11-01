package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.text.style.LineBackgroundSpan;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Jyi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42163Jyi implements LineBackgroundSpan {
    public Paint A00;
    public List A01;

    public static ArrayList A00(PointF[] pointFArr, float f, boolean z) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Collections.addAll(arrayListA0t, pointFArr);
        int i = 0;
        while (i < (arrayListA0t.size() / 2) - 1) {
            int i2 = i * 2;
            PointF pointF = (PointF) arrayListA0t.get(i2);
            PointF pointF2 = (PointF) arrayListA0t.get(i2 + 1);
            PointF pointF3 = (PointF) arrayListA0t.get(i2 + 2);
            PointF pointF4 = (PointF) arrayListA0t.get(i2 + 3);
            if (AbstractC165607oQ.A01(pointF2.x, pointF3.x) < f) {
                arrayListA0t.remove(pointF2);
                arrayListA0t.remove(pointF3);
                float f2 = pointF.x;
                float f3 = pointF4.x;
                float fMax = z ? Math.max(f2, f3) : Math.min(f2, f3);
                pointF4.x = fMax;
                pointF.x = fMax;
                i--;
            }
            i++;
        }
        return arrayListA0t;
    }

    @Override // android.text.style.LineBackgroundSpan
    public void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, int i8) {
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            canvas.drawPath((Path) it.next(), this.A00);
        }
    }
}
