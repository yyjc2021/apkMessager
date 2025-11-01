package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.ThT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59054ThT implements MailboxCallback {

    /* renamed from: $t */
    public final int f3395$t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final Object A04;
    public final Object A05;

    public C59054ThT(Object obj, Object obj2, int i, int i2, int i3, long j, long j2) {
        this.f3395$t = i3;
        this.A04 = obj;
        this.A05 = obj2;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = j;
        this.A03 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C56231Ryf c56231RyfA00;
        String strA00;
        String str;
        int i;
        int i2 = this.f3395$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A05;
        if (i2 != 0) {
            c56231RyfA00 = C56231Ryf.A00(this, 96);
            strA00 = ECE.A00(113);
            str = "FetchTrendingChannels";
            i = 1;
        } else {
            c56231RyfA00 = C56231Ryf.A00(this, 70);
            strA00 = "MCAMailboxCommunity";
            str = "OptimisticUpdateEventRSVP";
            i = 1;
            L7B l7b = C52742Wq.A00;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, false, 0, i, strA00, str, c56231RyfA00);
    }
}
