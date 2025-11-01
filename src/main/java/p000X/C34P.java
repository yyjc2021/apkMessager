package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.34P */
/* loaded from: classes2.dex */
public final class C34P extends MailboxFeature {
    public void A00(long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (interfaceExecutorC879147rARm.CtE(new C28276DSw(16, j, this, mailboxFutureImplA04))) {
            return;
        }
        mailboxFutureImplA04.cancel(false);
    }
}
