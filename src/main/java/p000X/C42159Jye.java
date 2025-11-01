package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;

/* renamed from: X.Jye, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42159Jye implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i6)) != layout.getLineCount() - 1) {
            return;
        }
        C37047Hhg c37047Hhg = AbstractC41547JjP.A01;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float fA00 = AbstractC41002JaZ.A00(paint, layout, lineForOffset) + AbstractC41002JaZ.A01(paint, layout, lineForOffset);
            if (fA00 != 0.0f) {
                C24750yX.A0F(canvas);
                canvas.translate(fA00, 0.0f);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return 0;
    }
}
