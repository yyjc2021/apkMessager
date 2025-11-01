package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class GBm {
    public void A00(FbUserSession fbUserSession, String str, double d) {
        C24750yX.A0I(fbUserSession, str);
        C32245F7w c32245F7w = (C32245F7w) C1C7.A05(fbUserSession, 99115);
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c32245F7w.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new Gx2(mailboxFutureImplA04, c32245F7w, str, d, jCurrentTimeMillis))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }

    public void A01(FbUserSession fbUserSession, String str, Function1 function1) {
        C24750yX.A0I(fbUserSession, str);
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 99115);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35640Gwp(mailboxFeatureA0Z, mailboxFutureImplA04, str, 16), false);
        mailboxFutureImplA04.addResultCallback(new ECr(function1, 122));
    }
}
