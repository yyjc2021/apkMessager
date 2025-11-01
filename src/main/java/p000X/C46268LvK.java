package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.LvK */
/* loaded from: classes9.dex */
public final class C46268LvK extends MailboxFeature {
    public static L7B A00 = new LAE(7);

    public MailboxFutureImpl A00(MailboxCallback mailboxCallback, String str) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (mailboxCallback != null) {
            mailboxFutureImplA04.D4A(mailboxCallback);
        }
        if (!interfaceExecutorC879147rARm.CtE(new L7O(this, mailboxFutureImplA04, str, 6))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }

    public C5Qk A01(MailboxCallback mailboxCallback, MailboxCallback mailboxCallback2, Number number, String str, String str2, int i, long j, long j2, long j3, long j4, long j5, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (mailboxCallback2 != null) {
            mailboxFutureImplA042.D4A(mailboxCallback2);
        }
        mailboxFutureImplA04.D4A(mailboxCallback);
        AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new C49649Nsj(mailboxFutureImplA042, mailboxFutureImplA04, this, number, str, str2, i, j, j2, j3, j4, j5, z), false);
        return new C5Qk(mailboxFutureImplA04, mailboxFutureImplA042);
    }
}
