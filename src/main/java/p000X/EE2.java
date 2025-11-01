package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class EE2 {
    public HMY A00;
    public InterfaceC76223ei A01;
    public final C273418w A02 = AbstractC165607oQ.A0K();
    public final C4LW A03 = EDM.A00(this, 6);

    public static final SettableFuture A00(FbUserSession fbUserSession, long j) {
        SettableFuture settableFutureA0f = C18N.A0f();
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 99122);
        ECr eCr = new ECr(settableFutureA0f, 11);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCr);
        if (!interfaceExecutorC879147rARm.CtE(new EEI((int) j, 0, mailboxFeature, mailboxFutureImplA06))) {
            mailboxFutureImplA06.cancel(false);
        }
        return settableFutureA0f;
    }

    public final void A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A01 != null) {
            C4GJ c4gjA0l = AbstractC22359AkK.A0l(fbUserSession);
            InterfaceC76223ei interfaceC76223ei = this.A01;
            if (interfaceC76223ei == null) {
                C24750yX.A0O("trendingCommunitiesStoredProcedureChangedListener");
                throw C0RU.createAndThrow();
            }
            AbstractC45281yp.A01(interfaceC76223ei, c4gjA0l);
        }
    }

    public final void A02(FbUserSession fbUserSession, long j, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        this.A01 = new C49633Nrt(0, j, fbUserSession, this);
        C4GJ c4gjA0l = AbstractC22359AkK.A0l(fbUserSession);
        InterfaceC76223ei interfaceC76223ei = this.A01;
        if (interfaceC76223ei == null) {
            C24750yX.A0O("trendingCommunitiesStoredProcedureChangedListener");
            throw C0RU.createAndThrow();
        }
        AbstractC45281yp.A00(interfaceC76223ei, c4gjA0l);
        SettableFuture settableFutureA00 = A00(fbUserSession, j);
        C273418w.A0J(this.A02, this.A03, settableFutureA00);
        if (z) {
            MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 99122);
            long jA0B = C18N.A0B(C1CO.A08(), 36600744929072679L);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            if (interfaceExecutorC879147rA0P.CtE(C35681Gye.A00(mailboxFeatureA0Z, mailboxFutureImplA04, 14, jA0B))) {
                return;
            }
            mailboxFutureImplA04.cancel(false);
        }
    }
}
