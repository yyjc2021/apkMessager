package p000X;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes11.dex */
public final class S3F extends MetricAffectingSpan {
    public float A00;

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.baselineShift += AbstractC56225RyY.A04(textPaint.ascent() * this.A00);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        textPaint.baselineShift += AbstractC56225RyY.A04(textPaint.ascent() * this.A00);
    }
}
