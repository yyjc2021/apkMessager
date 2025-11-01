package p000X;

import android.text.TextPaint;
import android.text.style.StyleSpan;

/* renamed from: X.HkD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37195HkD extends StyleSpan {
    public final /* synthetic */ C479229a A00;
    public final /* synthetic */ IRQ A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37195HkD(C479229a c479229a, IRQ irq) {
        super(1);
        this.A01 = irq;
        this.A00 = c479229a;
    }

    @Override // android.text.style.StyleSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setColor(AbstractC42038JuL.A03(this.A00, EnumC40033Iyx.A1l, null));
        textPaint.setUnderlineText(false);
    }
}
