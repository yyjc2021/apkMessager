package p000X;

import android.text.TextPaint;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.9W7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9W7 extends AbstractC30254EFd {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C170257xI A01;
    public final /* synthetic */ InterfaceC21908AcS A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9W7(FbUserSession fbUserSession, C170257xI c170257xI, InterfaceC21908AcS interfaceC21908AcS, String str) {
        super(str, "android.widget.Button");
        this.A01 = c170257xI;
        this.A00 = fbUserSession;
        this.A02 = interfaceC21908AcS;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        C170257xI c170257xI = this.A01;
        C0X0 c0x0BjJ = c170257xI.A08.BjJ();
        if (c0x0BjJ != null) {
            A0R a0r = (A0R) C273418w.A0D(c170257xI.A03);
            ThreadKey threadKey = c170257xI.A06;
            Long lA12 = AbstractC165607oQ.A12(threadKey);
            C2M9 c2m9 = threadKey.A06;
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(a0r.A00), "messaging_ai_agent_interactions");
            if (c62112rgA0A.isSampled()) {
                C62112rg.A07(c62112rgA0A, "view_name", 8);
                c62112rgA0A.A0F("action_type");
                c62112rgA0A.A7f("selected_item", "meta_ai_intent_detection_long_press_mustache_text");
                AbstractC93734aB.A1K(c2m9 != null ? A0R.A00(c2m9) : null, c62112rgA0A);
                AbstractC165617oR.A13(c62112rgA0A, lA12 != null ? lA12.toString() : null);
            }
            c170257xI.A05.A0M(c170257xI.A01, c0x0BjJ, C2ON.A0U, threadKey, new C187438rn(40, this.A02, this), AZ5.A00);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
