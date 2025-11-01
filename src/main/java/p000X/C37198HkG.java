package p000X;

import android.text.TextPaint;
import android.text.style.URLSpan;

/* renamed from: X.HkG */
/* loaded from: classes8.dex */
public final class C37198HkG extends URLSpan {
    public final /* synthetic */ IRJ A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37198HkG(IRJ irj, String str) {
        super(str);
        this.A00 = irj;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        IRJ irj = this.A00;
        long j = IRJ.A0B;
        textPaint.setUnderlineText(irj.A07);
    }
}
