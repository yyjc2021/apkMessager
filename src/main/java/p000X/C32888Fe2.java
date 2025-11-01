package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Fe2 */
/* loaded from: classes7.dex */
public final class C32888Fe2 {
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;

    public final void A00(boolean z) {
        C18N.A1I(C273418w.A0A(this.A00), C1DM.A3M, z);
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A01);
        GyK gyK = GyK.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, gyK);
        if (interfaceExecutorC879147rARm.CtE(new C35639Gwo(8, mailboxFutureImplA06, mailboxFeatureA0Z, z))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
