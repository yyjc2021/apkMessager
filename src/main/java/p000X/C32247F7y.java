package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.F7y, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32247F7y extends MailboxFeature {
    public void A00(MailboxCallback mailboxCallback, long j) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
        if (interfaceExecutorC879147rARm.CtE(C35681Gye.A00(this, mailboxFutureImplA06, 6, j))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
