package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class EE3 {
    public InterfaceC36270HLw A00;
    public InterfaceC76223ei A01;
    public final C273418w A02 = AbstractC165607oQ.A0K();
    public final C4LW A03 = EDM.A00(this, 5);

    public static final SettableFuture A00(FbUserSession fbUserSession, int i, int i2, boolean z, boolean z2) {
        SettableFuture settableFutureA0f = C18N.A0f();
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 99122);
        ECr eCr = new ECr(settableFutureA0f, 10);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCr);
        if (!interfaceExecutorC879147rARm.CtE(new NsS(mailboxFeature, mailboxFutureImplA06, i, i2, i + i2, 0, z2, z))) {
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
                C24750yX.A0O("trendingChannelsStoredProcedureChangedListener");
                throw C0RU.createAndThrow();
            }
            AbstractC45281yp.A01(interfaceC76223ei, c4gjA0l);
        }
    }

    public final void A02(FbUserSession fbUserSession, int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        int i4;
        this.A01 = new C35626Gwb(fbUserSession, this, i2, i3, z, z2);
        C4GJ c4gjA0l = AbstractC22359AkK.A0l(fbUserSession);
        InterfaceC76223ei interfaceC76223ei = this.A01;
        if (interfaceC76223ei == null) {
            C24750yX.A0O("trendingChannelsStoredProcedureChangedListener");
            throw C0RU.createAndThrow();
        }
        AbstractC45281yp.A00(interfaceC76223ei, c4gjA0l);
        C273418w.A0J(this.A02, this.A03, A00(fbUserSession, i2, i3, z, z2));
        if (z3) {
            return;
        }
        Integer num = i2 > 0 ? i3 > 0 ? C0RG.A00 : C0RG.A01 : i3 > 0 ? C0RG.A0C : C0RG.A0N;
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 99122);
        switch (num.intValue()) {
            case 0:
                i4 = 0;
                break;
            case 1:
                i4 = 1;
                break;
            case 2:
                i4 = 2;
                break;
            default:
                i4 = 3;
                break;
        }
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        if (interfaceExecutorC879147rA0P.CtE(new C59054ThT(mailboxFeatureA0Z, mailboxFutureImplA04, i4, i, 1, C18N.A0B(C1CO.A08(), 36600744929072679L), i3))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
