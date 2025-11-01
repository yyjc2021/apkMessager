package p000X;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: X.99m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1931999m extends MetricAffectingSpan {
    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setTypeface(Typeface.DEFAULT);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setTypeface(Typeface.DEFAULT);
    }
}
