package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.9WP */
/* loaded from: classes5.dex */
public final class C9WP extends AnonymousClass794 {
    public Context A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public AtomicBoolean A03;
    public AtomicReference A04;

    @Override // p000X.AnonymousClass794
    public void A0A() {
        FbUserSession fbUserSession = this.A01;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 69394);
        final C9T4 c9t4 = (C9T4) AbstractC29061Hl.A06(fbUserSession, 69395);
        ThreadKey threadKey = this.A02;
        long jA0w = threadKey.A0w();
        final InterfaceExecutorC879147r interfaceExecutorC879147rARm = c9t4.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new AF1(2, jA0w, c9t4, new AbstractC89134Dp(interfaceExecutorC879147rARm) { // from class: X.9T7
            @Override // p000X.AbstractC89134Dp
            public C4AO A00() {
                C9T4 c9t42 = c9t4;
                MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c9t42.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                if (!interfaceExecutorC879147rARm2.CtE(new C190858yi(4, c9t42, mailboxFutureImplA042, this))) {
                    mailboxFutureImplA042.cancel(false);
                }
                return mailboxFutureImplA042;
            }
        }, mailboxFutureImplA04), false);
        mailboxFutureImplA04.addResultCallback(new C187208rO(this, 18));
        long jA01 = AbstractC76803hP.A01(fbUserSession);
        long j = threadKey.A04;
        C190858yi c190858yi = new C190858yi(2, c273418wA02, c9t4, this);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c9t4, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c190858yi);
        if (interfaceExecutorC879147rA0P.CtE(new C59011Tgi(7, j, jA01, c9t4, mailboxFutureImplA06))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        this.A03.set(false);
        AbstractC89134Dp abstractC89134Dp = (AbstractC89134Dp) this.A04.getAndSet(null);
        if (abstractC89134Dp != null) {
            abstractC89134Dp.DGk();
        }
    }
}
