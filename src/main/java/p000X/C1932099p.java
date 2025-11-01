package p000X;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.99p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1932099p extends URLSpan {
    public final InterfaceC22082AfI A00;
    public final Integer A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C1932099p(InterfaceC22082AfI interfaceC22082AfI, Integer num, String str, boolean z, boolean z2) {
        super(str);
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A01 = num;
        this.A03 = z;
        this.A04 = z2;
        this.A00 = interfaceC22082AfI;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        InterfaceC22082AfI interfaceC22082AfI = this.A00;
        if (interfaceC22082AfI != null) {
            interfaceC22082AfI.CBm(this.A02);
        } else {
            super.onClick(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        Integer num = this.A01;
        if (num != null) {
            textPaint.setColor(num.intValue());
            textPaint.setFakeBoldText(this.A03);
            textPaint.setUnderlineText(this.A04);
        }
    }
}
