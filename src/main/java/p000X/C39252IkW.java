package p000X;

import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: X.IkW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C39252IkW extends C37420HqL {
    public View A00;

    public ClickableSpan[] A0q() {
        InterfaceC89924Hk interfaceC89924Hk = (InterfaceC89924Hk) this.A00;
        if (!(interfaceC89924Hk.getText() instanceof Spanned)) {
            return new ClickableSpan[0];
        }
        Spanned spanned = (Spanned) interfaceC89924Hk.getText();
        return (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
    }
}
