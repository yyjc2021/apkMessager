package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.style.LineBackgroundSpan;
import java.util.List;

/* renamed from: X.Jyf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42160Jyf implements LineBackgroundSpan {
    public Paint A00;
    public List A01;

    @Override // android.text.style.LineBackgroundSpan
    public void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, int i8) {
        C24750yX.A0G(canvas, 0);
        List list = this.A01;
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            canvas.drawPath((Path) list.get(i9), this.A00);
        }
    }
}
