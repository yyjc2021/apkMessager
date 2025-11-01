package p000X;

import com.facebook.msgorcapinnedmessages.mca.MailboxMSGOrcaPinnedMessages$LoadViewDataOptions;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class F88 extends MailboxFeature {
    public static L7B A00 = new F8A(1);

    @NeverInline
    public MailboxFutureImpl A00(int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new Th4(i, 8, j, this, new F8G(this, interfaceExecutorC879147rARm), mailboxFutureImplA04))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }

    public MailboxFutureImpl A01(MailboxMSGOrcaPinnedMessages$LoadViewDataOptions mailboxMSGOrcaPinnedMessages$LoadViewDataOptions, String str, int i, long j, boolean z, boolean z2, boolean z3) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C35660Gxj(mailboxMSGOrcaPinnedMessages$LoadViewDataOptions, this, mailboxFutureImplA04, str, i, j, z, z2, z3))) {
            mailboxFutureImplA04.cancel(false);
        }
        return mailboxFutureImplA04;
    }
}
