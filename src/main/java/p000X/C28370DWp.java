package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.DWp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28370DWp implements InterfaceC30103E8p {
    public Context A00;
    public View A01;
    public FbUserSession A02;
    public C273418w A03;

    @Override // p000X.InterfaceC30103E8p
    public void CvD(FbUserSession fbUserSession, Message message, ThreadKey threadKey, NavigationTrigger navigationTrigger, InterfaceC164647mX interfaceC164647mX, String str) {
        InterfaceC164647mX interfaceC164647mX2;
        String str2;
        AbstractC165637oT.A1P(interfaceC164647mX, message, navigationTrigger);
        C24750yX.A0G(str, 5);
        C273418w.A0E(this.A03).execute(new DdZ(this));
        C5QF c5qf = new C5QF(message);
        C186408pw c186408pw = (C186408pw) interfaceC164647mX.B09(C1298169g.A00);
        if (c186408pw != null && (interfaceC164647mX2 = (InterfaceC164647mX) c186408pw.A00) != null && (str2 = ((AbstractC187088rA) interfaceC164647mX2).A08) != null && str2.length() != 0) {
            C8WK c8wk = new C8WK();
            c8wk.A09 = str2;
            c8wk.A0B = "";
            c8wk.A03 = C2A9.A0N;
            c5qf.A0G = new MessageRepliedTo(c8wk);
        }
        C273418w.A0J(this.A03, C28534DcO.A00(this, 41), AbstractC27681Czq.A01(AbstractC93734aB.A0g(c5qf), navigationTrigger, this.A02, str));
        C18O.A0M().A0I(this.A00, AnonymousClass001.A08("com.facebook.messaging.highlightstab.model.highlights_composer_message_send_success"));
    }
}
