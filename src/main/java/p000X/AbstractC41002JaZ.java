package p000X;

import android.graphics.Paint;
import android.text.Layout;

/* renamed from: X.JaZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41002JaZ {
    public static final float A00(Paint paint, Layout layout, int i) {
        float fAbs;
        float width;
        float lineLeft = layout.getLineLeft(i);
        C37047Hhg c37047Hhg = AbstractC41547JjP.A01;
        if (!C18O.A1T(layout.getEllipsisCount(i)) || layout.getParagraphDirection(i) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float primaryHorizontal = (layout.getPrimaryHorizontal(layout.getLineStart(i) + layout.getEllipsisStart(i)) - lineLeft) + paint.measureText("\u2026");
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if (paragraphAlignment == null || JI9.A00[paragraphAlignment.ordinal()] != 1) {
            fAbs = Math.abs(lineLeft);
            width = layout.getWidth() - primaryHorizontal;
        } else {
            fAbs = Math.abs(lineLeft);
            width = AbstractC36436HSr.A00(layout.getWidth(), primaryHorizontal);
        }
        return fAbs + width;
    }

    public static final float A01(Paint paint, Layout layout, int i) {
        float width;
        float width2;
        C37047Hhg c37047Hhg = AbstractC41547JjP.A01;
        if (layout.getEllipsisCount(i) <= 0 || layout.getParagraphDirection(i) != -1 || layout.getWidth() >= layout.getLineRight(i)) {
            return 0.0f;
        }
        float lineRight = (layout.getLineRight(i) - layout.getPrimaryHorizontal(layout.getLineStart(i) + layout.getEllipsisStart(i))) + paint.measureText("\u2026");
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if (paragraphAlignment == null || JI9.A00[paragraphAlignment.ordinal()] != 1) {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = layout.getWidth() - lineRight;
        } else {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = AbstractC36436HSr.A00(layout.getWidth(), lineRight);
        }
        return width - width2;
    }
}
