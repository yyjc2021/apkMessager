package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* loaded from: classes6.dex */
public final class CBS extends MailboxFeature {
    public static L7B A00 = new S0R(1);

    public MailboxFutureImpl A00(List list, List list2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C59012Tgj(1, this, mailboxFutureImplA04, list2, list))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }

    public C5Qk A01() {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new C56253Rz5(2, this, mailboxFutureImplA04, mailboxFutureImplA042), false);
        return new C5Qk(mailboxFutureImplA04, mailboxFutureImplA042);
    }

    public C5Qk A02(int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new DT3(i, 0, this, mailboxFutureImplA042, mailboxFutureImplA04), false);
        return new C5Qk(mailboxFutureImplA04, mailboxFutureImplA042);
    }

    public C5Qk A03(Number number, String str, int i) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new NsM(this, mailboxFutureImplA042, mailboxFutureImplA04, number, str, i, 0), false);
        return new C5Qk(mailboxFutureImplA04, mailboxFutureImplA042);
    }

    public C5Qk A04(String str, List list, int i, int i2, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new C59063Thc(this, mailboxFutureImplA042, mailboxFutureImplA04, str, list, i, i2, z), false);
        return new C5Qk(mailboxFutureImplA04, mailboxFutureImplA042);
    }
}
