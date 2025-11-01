package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.DWo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28369DWo implements InterfaceC30103E8p {
    public Context A00;
    public C273418w A01;
    public InterfaceC30079E7q A02;

    @Override // p000X.InterfaceC30103E8p
    public void CvD(FbUserSession fbUserSession, Message message, ThreadKey threadKey, NavigationTrigger navigationTrigger, InterfaceC164647mX interfaceC164647mX, String str) {
        C18O.A1N(message, 2, str);
        C273418w.A0E(this.A01).execute(new RunnableC28814DhD(message, this, str));
    }
}
