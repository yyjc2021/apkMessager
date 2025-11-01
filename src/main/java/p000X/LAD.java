package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* loaded from: classes9.dex */
public final class LAD extends MailboxFeature {
    public static L7B A00 = new LAE(0);

    public C5Qk A00(String str, List list, List list2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA042, interfaceExecutorC879147rARm, new C59056ThV(mailboxFutureImplA04, list, this, mailboxFutureImplA042, list2, str, 0), false);
        return new C5Qk(mailboxFutureImplA04, mailboxFutureImplA042);
    }
}
