package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.DWn */
/* loaded from: classes6.dex */
public final class C28368DWn implements InterfaceC30103E8p {
    public C273418w A00;
    public EBB A01;

    @Override // p000X.InterfaceC30103E8p
    public void CvD(FbUserSession fbUserSession, Message message, ThreadKey threadKey, NavigationTrigger navigationTrigger, InterfaceC164647mX interfaceC164647mX, String str) {
        C18O.A1N(message, 2, str);
        C273418w.A0E(this.A00).execute(new RunnableC28798Dgx(this, message, str));
    }
}
