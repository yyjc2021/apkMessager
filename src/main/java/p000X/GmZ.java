package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class GmZ implements HN2 {
    public final C273418w A00 = AbstractC93754aD.A0Q(65603);

    @Override // p000X.HN2
    public void Cke(FbUserSession fbUserSession, C4G6 c4g6, String str, String str2) throws NumberFormatException {
        try {
            long j = Long.parseLong(str);
            Iterator it = c4g6.Bd1().iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                String str3 = (String) C18N.A0o(it);
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A00);
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35647Gww(mailboxFeatureA0Z, mailboxFutureImplA04, str3, 2, j), false);
            }
        } catch (NumberFormatException e) {
            C18960nH.A0H("MontageMsysReactionHandler", "Unable to parse card id. Cannot convert String to long", e);
        }
    }
}
