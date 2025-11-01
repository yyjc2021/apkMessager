package p000X;

import android.text.TextPaint;
import android.text.style.URLSpan;

/* renamed from: X.LIs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44997LIs extends URLSpan {
    public final /* synthetic */ NwE A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44997LIs(NwE nwE) {
        super("https://m.facebook.com/payments_terms");
        this.A00 = nwE;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(AbstractC22353AkE.A03(AbstractC44810L6p.A05(this.A00.A00), EnumC41571rt.A0B));
        textPaint.setUnderlineText(false);
    }
}
