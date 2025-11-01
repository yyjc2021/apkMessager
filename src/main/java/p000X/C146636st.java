package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.Set;

/* renamed from: X.6st */
/* loaded from: classes4.dex */
public final class C146636st {
    public C4AO A00;
    public final C273418w A01 = C273518x.A00(66287);

    public void A00(FbUserSession fbUserSession, HOX hox, String str, Set set) {
        AbstractC93764aE.A13(str, fbUserSession, set);
        C4AO c4ao = this.A00;
        if (c4ao != null) {
            c4ao.cancel();
        }
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession, 82253);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 69490);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new S0Y(mailboxFeature, mailboxFutureImplA04, str, 8), false);
        this.A00 = (C4AO) mailboxFutureImplA04.addResultCallback(new Gx9(3, set, hox, fbUserSession, c273418wA02, this));
    }
}
