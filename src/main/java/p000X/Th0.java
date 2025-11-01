package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes11.dex */
public final class Th0 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3384$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public Th0(Object obj, Object obj2, Object obj3, String str, int i, long j) {
        this.f3384$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
        this.A04 = str;
        this.A03 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str;
        String str2;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        if (this.f3384$t != 0) {
            mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            i = 0;
            z = false;
            dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 36);
            str = "MCAMailboxThreadMembers";
            str2 = "OptimisticUpdateThreadQuickReaction";
            i2 = 1;
        } else {
            mailboxFutureImpl = (MailboxFutureImpl) this.A02;
            i = 0;
            z = false;
            dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 107);
            str = "MCAMailboxCore";
            str2 = "LoadMessagesAroundMessage";
            i2 = 1;
            L7B l7b = C2S9.A00;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, z, i, i2, str, str2, dbConnectionResolutionCallbackA00);
    }
}
