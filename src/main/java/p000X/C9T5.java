package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.9T5 */
/* loaded from: classes5.dex */
public final class C9T5 extends MailboxFeature {
    public void A00(int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C59119TiW(i, 1, j, this, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
