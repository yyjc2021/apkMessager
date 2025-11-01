package p000X;

import android.graphics.Rect;
import android.text.TextPaint;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class QNX {
    public Rect A00;
    public TextPaint A01;
    public HashMap A02;

    public static final float A00(QNX qnx, String str, float f) {
        TextPaint textPaint = qnx.A01;
        float textSize = textPaint.getTextSize();
        textPaint.setTextSize(f);
        if (str == null || str.length() == 0) {
            str = "A";
        }
        textPaint.getTextBounds(str, 0, str.length(), qnx.A00);
        textPaint.setTextSize(textSize);
        return r1.height() + Math.abs(textPaint.ascent()) + Math.abs(textPaint.descent());
    }

    public float A01(String str, float f) {
        C24750yX.A0G(str, 0);
        TextPaint textPaint = this.A01;
        float textSize = textPaint.getTextSize();
        textPaint.setTextSize(f);
        float fMeasureText = textPaint.measureText(str);
        textPaint.setTextSize(textSize);
        return fMeasureText;
    }
}
