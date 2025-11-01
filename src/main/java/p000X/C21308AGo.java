package p000X;

import android.text.Spannable;
import android.text.style.ClickableSpan;

/* renamed from: X.AGo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21308AGo implements InterfaceC163867lB {
    public InterfaceC22082AfI A00;
    public Integer A01;

    @Override // p000X.InterfaceC163867lB
    public void A9A(Spannable spannable, int i, int i2, String str) {
        C24750yX.A0G(str, 0);
        spannable.setSpan(new C1932099p(this.A00, this.A01, str, false, true), i, i2, 33);
    }

    @Override // p000X.InterfaceC163867lB
    public /* bridge */ /* synthetic */ ClickableSpan[] AwG(Spannable spannable, int i, int i2) {
        Object[] spans = spannable.getSpans(i, i2, C1932099p.class);
        C24750yX.A0C(spans);
        return (ClickableSpan[]) spans;
    }
}
