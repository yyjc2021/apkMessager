package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DiT */
/* loaded from: classes6.dex */
public final class RunnableC28892DiT implements Runnable {
    public static final String __redex_internal_original_name = "AdapterSender$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ DWu A02;
    public final /* synthetic */ InterfaceC164647mX A03;
    public final /* synthetic */ String A04;

    public RunnableC28892DiT(FbUserSession fbUserSession, ThreadKey threadKey, DWu dWu, InterfaceC164647mX interfaceC164647mX, String str) {
        this.A02 = dWu;
        this.A03 = interfaceC164647mX;
        this.A01 = threadKey;
        this.A00 = fbUserSession;
        this.A04 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        DWu dWu = this.A02;
        C4GG it = dWu.A05.iterator();
        while (it.hasNext()) {
            InterfaceC30102E8o interfaceC30102E8o = (InterfaceC30102E8o) it.next();
            InterfaceC164647mX interfaceC164647mX = this.A03;
            ThreadKey threadKey = this.A01;
            Message messageA4r = interfaceC30102E8o.A4r(threadKey, interfaceC164647mX);
            if (messageA4r != null) {
                dWu.A03.CvD(this.A00, messageA4r, threadKey, dWu.A02, interfaceC164647mX, this.A04);
                return;
            }
        }
        C18960nH.A0G("AdapterSender", "No message builder found to handle message");
    }
}
