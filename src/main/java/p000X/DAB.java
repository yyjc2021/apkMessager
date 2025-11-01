package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes6.dex */
public final class DAB {
    public static final void A00(FbUserSession fbUserSession, MailboxCallback mailboxCallback, int i, long j) {
        C24750yX.A0G(fbUserSession, 0);
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 99127);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, mailboxCallback);
        if (interfaceExecutorC879147rA0P.CtE(new Th4(i, 1, j, mailboxFeatureA0Z, mailboxFutureImplA06, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA06.cancel(false);
    }

    public static final void A01(FbUserSession fbUserSession, MailboxCallback mailboxCallback, int i, long j) {
        C24750yX.A0G(fbUserSession, 0);
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 99127);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rA0P, mailboxCallback);
        if (interfaceExecutorC879147rA0P.CtE(new Th4(i, 2, j, mailboxFeatureA0Z, mailboxFutureImplA05, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA05.cancel(false);
    }

    public static final void A02(FbUserSession fbUserSession, MailboxCallback mailboxCallback, int i, long j) {
        C24750yX.A0G(fbUserSession, 0);
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 99127);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA05 = AbstractC62092re.A05(interfaceExecutorC879147rA0P, mailboxCallback);
        if (interfaceExecutorC879147rA0P.CtE(new Th4(i, 3, j, mailboxFeatureA0Z, mailboxFutureImplA05, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA05.cancel(false);
    }

    public static final void A03(FbUserSession fbUserSession, MailboxCallback mailboxCallback, int i, long j) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 99127);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new Th4(i, 4, j, mailboxFeatureA0Z, mailboxFutureImplA06, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
        mailboxFutureImplA06.cancel(false);
    }
}
