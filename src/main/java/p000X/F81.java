package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class F81 extends MailboxFeature {
    @NeverInline
    public MailboxFutureImpl A00(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (mailboxCallback != null) {
            mailboxFutureImplA04.D4A(mailboxCallback);
        }
        if (!interfaceExecutorC879147rARm.CtE(C35681Gye.A00(this, mailboxFutureImplA04, 24, j))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
