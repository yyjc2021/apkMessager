package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* loaded from: classes7.dex */
public final class GxT implements MailboxCallback {

    /* renamed from: $t */
    public final int f1982$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    public GxT(MailboxFutureImpl mailboxFutureImpl, C5Y9 c5y9, List list, int i, long j, long j2, boolean z) {
        this.f1982$t = i;
        this.A02 = c5y9;
        this.A03 = mailboxFutureImpl;
        this.A01 = j;
        this.A00 = j2;
        this.A04 = list;
        this.A05 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Object c34062G2o;
        ECV ecvA02;
        String str;
        String str2;
        int i = this.f1982$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
        if (i != 0) {
            c34062G2o = new C34063G2p();
            ecvA02 = ECV.A02(this, 157);
            str = "MCAMailboxReplyReminder";
            str2 = "ReminderNotificationContentForReadPush";
        } else {
            c34062G2o = new C34062G2o();
            ecvA02 = ECV.A02(this, 156);
            str = "MCAMailboxReplyReminder";
            str2 = "ReminderNotificationContentForPush";
        }
        L7B l7b = C5Y9.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c34062G2o, 0, 1, str, str2, ecvA02);
    }
}
