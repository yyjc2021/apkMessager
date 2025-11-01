package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class ED9 implements MailboxCallback {

    /* renamed from: $t */
    public final int f1618$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public ED9(int i, int i2, Object obj, Object obj2) {
        this.f1618$t = i2;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        ECV ecvA02;
        String str;
        String str2;
        switch (this.f1618$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                ecvA02 = ECV.A02(this, 87);
                str = "MCAMailboxFTS";
                str2 = "MessengerFTSUpdateNetworkInterface";
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                ecvA02 = ECV.A02(this, 89);
                str = "MCAMailboxFTS";
                str2 = "IndexEBMessagesProgressUpdateStatus";
                break;
            default:
                C41331rM.A05((FbUserSession) this.A01, this.A00);
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, 1, str, str2, ecvA02);
    }
}
