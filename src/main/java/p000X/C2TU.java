package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* renamed from: X.2TU */
/* loaded from: classes2.dex */
public final class C2TU extends MailboxFeature {
    public static L7B A00 = new C62422sC(12);

    public MailboxFutureImpl A00(MailboxCallback mailboxCallback, List list, List list2, List list3, int i, boolean z, boolean z2) {
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = this.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (mailboxCallback != null) {
            mailboxFutureImpl.D4A(mailboxCallback);
        }
        if (!interfaceExecutorC879147rARm.CtE(new C56412fY(mailboxFutureImpl, this, list, list2, list3, i, z, z2))) {
            mailboxFutureImpl.cancel(false);
        }
        return mailboxFutureImpl;
    }
}
