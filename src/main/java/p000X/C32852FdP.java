package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function1;

/* renamed from: X.FdP */
/* loaded from: classes7.dex */
public final class C32852FdP {
    public C273418w A00;

    public final void A00(Function1 function1) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A00);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, EDK.A01(mailboxFeatureA0Z, mailboxFutureImplA04, 68), false);
        mailboxFutureImplA04.addResultCallback(new ECr(function1, 126));
    }
}
