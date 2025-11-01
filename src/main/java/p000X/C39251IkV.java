package p000X;

import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: X.IkV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39251IkV extends C39252IkW {
    public View A00;

    public void A0r() {
        ClickableSpan[] clickableSpanArrA0q;
        if (A0q().length != 1 || (clickableSpanArrA0q = A0q()) == null || clickableSpanArrA0q.length <= 0 || clickableSpanArrA0q[0] == null) {
            return;
        }
        ClickableSpan[] clickableSpanArrA0q2 = A0q();
        ((clickableSpanArrA0q2 == null || clickableSpanArrA0q2.length <= 0) ? null : clickableSpanArrA0q2[0]).onClick(this.A00);
    }
}
