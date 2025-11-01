package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.MemberRequestApprovalSetting;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.Cz9 */
/* loaded from: classes6.dex */
public final class C27639Cz9 {
    public final C273418w A01 = AbstractC22354AkF.A0J();
    public final C273418w A00 = C273318u.A00(66870);

    public final void A00(FbUserSession fbUserSession, E7U e7u, MemberRequestApprovalSetting memberRequestApprovalSetting, long j, long j2) {
        MailboxFeature mailboxFeatureA0Y = AbstractC22364AkP.A0Y(fbUserSession);
        long jA05 = AbstractC22355AkG.A05(j2, j);
        int i = memberRequestApprovalSetting.value;
        C22388Ako c22388AkoA00 = C22388Ako.A00(e7u, 44);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Y, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c22388AkoA00);
        if (interfaceExecutorC879147rA0P.CtE(new Th4(i, 0, jA05, mailboxFeatureA0Y, mailboxFutureImplA06, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA06.cancel(false);
    }

    public final void A01(FbUserSession fbUserSession, E7U e7u, ThreadKey threadKey, long j, long j2, long j3) {
        MailboxFeature mailboxFeatureA0Y = AbstractC22364AkP.A0Y(fbUserSession);
        long jA05 = AbstractC22355AkG.A05(j2, j);
        Long lA0j = threadKey != null ? AbstractC165617oR.A0j(threadKey) : null;
        PrivacyContext privacyContextA0c = AbstractC22361AkM.A0c(this.A01);
        C22388Ako c22388AkoA00 = C22388Ako.A00(e7u, 40);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Y, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        mailboxFutureImplA04.D4A(c22388AkoA00);
        if (interfaceExecutorC879147rA0P.CtE(new C59068Thh(1, jA05, j3, mailboxFeatureA0Y, mailboxFutureImplA042, mailboxFutureImplA04, privacyContextA0c, lA0j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA042.cancel(false);
    }

    public final void A02(FbUserSession fbUserSession, E7U e7u, ThreadKey threadKey, long j, long j2, long j3) {
        MailboxFeature mailboxFeatureA0Y = AbstractC22364AkP.A0Y(fbUserSession);
        long jA05 = AbstractC22355AkG.A05(j2, j);
        Long lA0j = threadKey != null ? AbstractC165617oR.A0j(threadKey) : null;
        PrivacyContext privacyContextA0c = AbstractC22361AkM.A0c(this.A01);
        C22388Ako c22388AkoA00 = C22388Ako.A00(e7u, 43);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Y, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        mailboxFutureImplA04.D4A(c22388AkoA00);
        if (interfaceExecutorC879147rA0P.CtE(new C59068Thh(0, jA05, j3, mailboxFeatureA0Y, mailboxFutureImplA042, mailboxFutureImplA04, privacyContextA0c, lA0j))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA042.cancel(false);
    }

    public final void A03(FbUserSession fbUserSession, CommunityMemberListSource communityMemberListSource, long j, long j2) {
        C24750yX.A0G(fbUserSession, 0);
        long j3 = communityMemberListSource.value;
        ((C52742Wq) C1C7.A05(fbUserSession, 65699)).A0H(new C28269DSp(0), AbstractC22361AkM.A0c(this.A01), AbstractC22355AkG.A05(j2, j), j3);
    }
}
