package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: X.Avi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public class C23029Avi extends ClickableSpan {
    public final int A00;
    public final E8X A01;
    public final boolean A02;

    public C23029Avi(E8X e8x, int i, boolean z) {
        this.A00 = i;
        this.A02 = z;
        this.A01 = e8x;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        E8X e8x = this.A01;
        if (e8x != null) {
            e8x.Buc();
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setColor(this.A00);
        textPaint.setUnderlineText(false);
        textPaint.setFakeBoldText(this.A02);
    }
}
