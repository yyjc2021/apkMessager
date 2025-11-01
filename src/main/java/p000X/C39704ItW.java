package p000X;

import android.content.Context;
import android.text.TextPaint;

/* renamed from: X.ItW */
/* loaded from: classes8.dex */
public final class C39704ItW extends AbstractC37170Hjo {
    public int A00;
    public Context A01;
    public AnonymousClass473 A02;
    public C7MZ A03;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.linkColor = this.A00;
        textPaint.setUnderlineText(false);
    }
}
