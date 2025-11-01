package p000X;

import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;

/* renamed from: X.6BJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6BJ implements InterfaceC163867lB {
    public final InterfaceC163227k6 A00;

    public C6BJ(InterfaceC163227k6 interfaceC163227k6) {
        this.A00 = interfaceC163227k6;
    }

    @Override // p000X.InterfaceC163867lB
    public void A9A(Spannable spannable, int i, int i2, final String str) {
        C24750yX.A0G(str, 0);
        final InterfaceC163227k6 interfaceC163227k6 = this.A00;
        spannable.setSpan(new URLSpan(interfaceC163227k6, str) { // from class: X.6SK
            public final InterfaceC163227k6 A00;

            {
                super(str);
                this.A00 = interfaceC163227k6;
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof C6SK)) {
                    return false;
                }
                C6SK c6sk = (C6SK) obj;
                return C24750yX.areEqual(getURL(), c6sk.getURL()) && C24750yX.areEqual(this.A00, c6sk.A00);
            }

            public int hashCode() {
                return (getURL().hashCode() * 31) + this.A00.hashCode();
            }

            @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
            public void onClick(View view) {
                C24750yX.A0G(view, 0);
                this.A00.CBk(view, getURL());
            }
        }, i, i2, 33);
    }

    @Override // p000X.InterfaceC163867lB
    public ClickableSpan[] AwG(Spannable spannable, int i, int i2) {
        Object[] spans = spannable.getSpans(i, i2, C6SK.class);
        C24750yX.A0C(spans);
        return (ClickableSpan[]) spans;
    }
}
