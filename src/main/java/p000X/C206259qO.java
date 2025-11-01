package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.9qO */
/* loaded from: classes5.dex */
public final class C206259qO {
    public FbUserSession A00;

    public static final void A00(C206259qO c206259qO, Integer num, Long l) {
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(c206259qO.A00, 68382);
        long jA09 = AbstractC93754aD.A09(l);
        int iIntValue = num != null ? num.intValue() : 9;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C59119TiW(iIntValue, 6, jA09, mailboxFeature, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
