package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.FjM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33065FjM {
    public static final void A00(FbUserSession fbUserSession, String str, long j, boolean z) {
        C18O.A1N(str, 2, fbUserSession);
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 66407);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C59034Th7(mailboxFeatureA0Z, mailboxFutureImplA04, str, 1, j, z))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
