package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.LvJ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46267LvJ extends MailboxFeature {
    public static L7B A00 = new LAE(9);

    public void A00(MailboxCallback mailboxCallback, PrivacyContext privacyContext, int i, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(new NsG(i, 2, j, mailboxFutureImplA06, privacyContext, this))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
