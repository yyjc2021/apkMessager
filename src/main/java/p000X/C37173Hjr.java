package p000X;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: X.Hjr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37173Hjr extends ClickableSpan {
    public Typeface A00;
    public C41601rw A01;
    public C89744Gn A02;
    public Integer A03;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C89744Gn c89744Gn = this.A02;
        if (c89744Gn != null) {
            c89744Gn.A00(new C4b5());
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setUnderlineText(false);
        textPaint.setColor(this.A01.A00(this.A03.intValue() != 0 ? EnumC41571rt.A04 : EnumC41571rt.A0B));
        textPaint.setTypeface(this.A00);
    }
}
