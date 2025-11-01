package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.CuU */
/* loaded from: classes6.dex */
public final class C27407CuU {
    public final void A00(FbUserSession fbUserSession, boolean z) {
        C5Y4 c5y4 = new C5Y4(((MailboxFeature) C1C7.A02(null, fbUserSession, 65705)).mMailboxApiHandleMetaProvider);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c5y4.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C28277DSx(2, c5y4, mailboxFutureImplA04, z), false);
        C120065lK.A02(AbstractC22358AkJ.A0h(), null, null, z ? 13L : 12L, false);
    }
}
