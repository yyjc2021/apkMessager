package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: X.Hjp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37171Hjp extends ClickableSpan {
    public int A00;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.A00);
        textPaint.setFakeBoldText(false);
    }
}
