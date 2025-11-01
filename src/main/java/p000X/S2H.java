package p000X;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* loaded from: classes11.dex */
public final class S2H extends MetricAffectingSpan {
    public final String A00;
    public final Typeface A01;

    public S2H(Typeface typeface, String str) {
        this.A01 = typeface;
        this.A00 = str;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setTypeface(this.A01);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setTypeface(this.A01);
    }
}
