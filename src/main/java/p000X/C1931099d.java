package p000X;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.99d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1931099d extends ClickableSpan {
    public Context A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public String A03;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C24750yX.A0G(view, 0);
        C190488y4 c190488y4 = (C190488y4) AbstractC272018e.A05(69163);
        String str = this.A03;
        ThreadKey threadKey = this.A02;
        c190488y4.A05(threadKey, str);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        if (interfaceC875145mA00.Baj()) {
            c190488y4.A04(this.A01, threadKey, "magic word");
            AbstractC26433CdO.A00(interfaceC875145mA00, threadKey, "magic word");
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        textPaint.setUnderlineText(false);
        textPaint.setFakeBoldText(true);
    }
}
