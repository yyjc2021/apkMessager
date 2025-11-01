package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.4gO */
/* loaded from: classes4.dex */
public final class C96934gO {
    public FbUserSession A00;
    public C273418w A01;
    public InterfaceC76223ei A02;
    public Set A03;
    public ReentrantReadWriteLock A04;

    public final SettableFuture A00() throws NumberFormatException {
        SettableFuture settableFutureA0f = C18N.A0f();
        MailboxFeature mailboxFeature = (MailboxFeature) C273418w.A0D(this.A01);
        long j = Long.parseLong(((FbUserSessionImpl) this.A00).A00);
        C22406Al6 c22406Al6 = new C22406Al6(settableFutureA0f, 17);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22406Al6);
        if (!interfaceExecutorC879147rARm.CtE(new Rz1(5, j, mailboxFeature, mailboxFutureImplA06))) {
            mailboxFutureImplA06.cancel(false);
        }
        return settableFutureA0f;
    }
}
