package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.LvI */
/* loaded from: classes9.dex */
public final class C46266LvI extends MailboxFeature {
    public static L7B A00 = new LAE(5);

    public C5Qk A00(String str, int i, long j, long j2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new NsU(this, mailboxFutureImplA042, mailboxFutureImplA04, str, i, 0, j, j2), false);
        return new C5Qk(mailboxFutureImplA04, mailboxFutureImplA042);
    }
}
