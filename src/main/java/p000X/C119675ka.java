package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* renamed from: X.5ka */
/* loaded from: classes4.dex */
public final class C119675ka extends MailboxFeature {
    public MailboxFutureImpl A00(Boolean bool, Number number, String str, String str2, String str3, String str4, List list, int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C59091Ti4(this, mailboxFutureImplA04, bool, number, str, str2, str3, str4, list, i, j))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }

    public void A01(String str, boolean z) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C35644Gwt(this, mailboxFutureImplA04, str, 0, z))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
