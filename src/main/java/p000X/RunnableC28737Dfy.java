package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.messageexpiration.appjob.MessageExpirationHandler;

/* renamed from: X.Dfy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28737Dfy implements Runnable {
    public static final String __redex_internal_original_name = "MessageExpirationHandler$onForegroundAppJob$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessageExpirationHandler A01;

    public RunnableC28737Dfy(FbUserSession fbUserSession, MessageExpirationHandler messageExpirationHandler) {
        this.A01 = messageExpirationHandler;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MessageExpirationHandler messageExpirationHandler = this.A01;
        ((D9I) C273418w.A0D(messageExpirationHandler.A03)).A04(C0RG.A04, C0RG.A0C);
        FbUserSession fbUserSession = this.A00;
        if (MessageExpirationHandler.A00(messageExpirationHandler)) {
            ((C22K) AbstractC165617oR.A0m(messageExpirationHandler.A00, fbUserSession, 131126)).A03(C0RG.A08);
        }
        ((D9I) C273418w.A0D(messageExpirationHandler.A03)).A03();
    }
}
