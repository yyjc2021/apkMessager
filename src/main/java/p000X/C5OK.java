package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.5OK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5OK extends AnonymousClass794 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final ThreadKey A02;
    public final InterfaceC76223ei A03;

    public C5OK(FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = threadKey;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 16585);
        this.A03 = new C187388rh(this, 5);
    }

    public static final void A00(C5OK c5ok) {
        ThreadKey threadKey = c5ok.A02;
        if (threadKey.A15()) {
            MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
            C3j2 c3j2 = new C3j2((C4GJ) c5ok.A01.A00.get());
            Long lValueOf = Long.valueOf(threadKey.A01);
            C22406Al6 c22406Al6 = new C22406Al6(c5ok, 12);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c3j2.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            mailboxFutureImpl.D4A(c22406Al6);
            if (interfaceExecutorC879147rARm.CtE(new Rz0(3, c3j2, mailboxFutureImpl, lValueOf))) {
                return;
            }
            mailboxFutureImpl.cancel(false);
        }
    }

    public static final void A01(C5OK c5ok) {
        ThreadKey threadKey = c5ok.A02;
        if (threadKey.A1R() || threadKey.A1H()) {
            MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
            C3j2 c3j2 = new C3j2((C4GJ) c5ok.A01.A00.get());
            long jA0w = threadKey.A0w();
            C22406Al6 c22406Al6 = new C22406Al6(c5ok, 13);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c3j2.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            mailboxFutureImpl.D4A(c22406Al6);
            if (interfaceExecutorC879147rARm.CtE(new Rz1(32, jA0w, c3j2, mailboxFutureImpl))) {
                return;
            }
            mailboxFutureImpl.cancel(false);
        }
    }
}
