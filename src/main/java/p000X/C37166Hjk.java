package p000X;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* renamed from: X.Hjk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37166Hjk extends CharacterStyle {
    public int A00;

    public C37166Hjk(int i) {
        int iMax = Math.max(i, 0);
        this.A00 = iMax;
        this.A00 = Math.min(iMax, 255);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setAlpha(this.A00);
    }
}
