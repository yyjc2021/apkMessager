package p000X;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;

/* renamed from: X.LIu */
/* loaded from: classes9.dex */
public final class C44999LIu extends URLSpan {
    public final /* synthetic */ MT8 A00;
    public final /* synthetic */ OVA A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44999LIu(MT8 mt8, OVA ova, String str) {
        super(str);
        this.A01 = ova;
        this.A00 = mt8;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        this.A01.CBl(this.A00);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
