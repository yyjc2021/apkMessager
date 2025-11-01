package p000X;

import android.net.Uri;
import android.text.TextPaint;
import android.view.View;

/* renamed from: X.Ikq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39263Ikq extends AbstractC36574HZh {
    public int A00;
    public GSD A01;
    public String A02;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C56332fO c56332fOA07 = C56332fO.A07((InterfaceC12540aG) C272118f.A01(16518));
        if (C0JZ.A00(c56332fOA07)) {
            Uri uri = Uri.parse(this.A02);
            String scheme = uri.getScheme();
            if (scheme != null && scheme.startsWith("fb")) {
                scheme = AbstractC10760Rg.A0k(scheme, "://", uri.getHost());
            }
            c56332fOA07.A0C("callsite", "LinkableTextWithEntitiesComponentSpec");
            c56332fOA07.A0C("scheme", scheme);
            c56332fOA07.Beo();
        }
        this.A01.A03(view.getContext(), null, this.A02);
    }

    @Override // p000X.AbstractC36574HZh, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.A00);
    }
}
