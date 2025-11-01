package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function1;

/* renamed from: X.GuQ */
/* loaded from: classes7.dex */
public final class C35563GuQ implements InterfaceC22002Adz {
    public C273418w A00;

    @Override // p000X.InterfaceC22002Adz
    public InterfaceC22001Ady CrC(String str, String str2, Function1 function1, long j) {
        ECr eCr = new ECr(function1, 18);
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(this.A00);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, eCr);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new GxH(mailboxFeatureA0Z, mailboxFutureImplA06, str, str2, 0, j), false);
        return new C35562GuP(mailboxFutureImplA06);
    }
}
