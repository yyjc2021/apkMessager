package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.65T */
/* loaded from: classes4.dex */
public final class C65T extends C4C0 {
    public FbUserSession A00;
    public C273418w A01;
    public C65U A02;
    public AtomicBoolean A03;
    public AtomicReference A04;

    @Override // p000X.C4C0
    public void A06(FbUserSession fbUserSession) {
        C65U c65u = this.A02;
        if (c65u == null) {
            C24750yX.A0O("mailboxMarkInboxFolderSeen");
            throw C0RU.createAndThrow();
        }
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c65u.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C44867L9g(new AbstractC89134Dp(interfaceExecutorC879147rARm) { // from class: X.65V
            public C65V(InterfaceExecutorC879147r interfaceExecutorC879147rARm2) {
                super(interfaceExecutorC879147rARm2);
            }

            @Override // p000X.AbstractC89134Dp
            public C4AO A00() {
                C65U c65u2 = c65u;
                MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c65u2.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                if (!interfaceExecutorC879147rARm2.CtE(new C44867L9g(this, c65u2, mailboxFutureImpl, 3))) {
                    mailboxFutureImpl.cancel(false);
                }
                return mailboxFutureImpl;
            }
        }, c65u, mailboxFutureImplA04, 2), false);
        mailboxFutureImplA04.addResultCallback(new C64252vc(this, 1));
    }

    @Override // p000X.C4C0
    public void A07(FbUserSession fbUserSession) {
        AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A04.getAndSet(null);
        if (abstractC89134Dp != null) {
            abstractC89134Dp.DGk();
        }
    }
}
