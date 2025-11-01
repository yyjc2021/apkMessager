package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.Thj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59070Thj implements MailboxCallback {

    /* renamed from: $t */
    public final int f3400$t;
    public final long A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;

    public C59070Thj(Object obj, Object obj2, String str, String str2, int i, long j, long j2, long j3) {
        this.f3400$t = i;
        this.A03 = obj2;
        this.A04 = obj;
        this.A02 = j;
        this.A01 = j2;
        this.A00 = j3;
        this.A05 = str;
        this.A06 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        boolean zA0g;
        C56229Ryd c56229RydA00;
        String str;
        String str2;
        int i;
        int i2;
        int i3 = this.f3400$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A04;
        if (i3 != 0) {
            i = 0;
            zA0g = false;
            c56229RydA00 = C56229Ryd.A00(this, 128);
            str = "MCAMailboxStatus";
            str2 = "RichStatusInsert";
            i2 = 1;
            L7B l7b = C476027o.A00;
        } else {
            zA0g = C18N.A0g();
            c56229RydA00 = C56229Ryd.A00(this, 84);
            str = "MCAMailboxReaction";
            str2 = "OptimisticUpsertReaction";
            i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            i2 = 1;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, zA0g, i, i2, str, str2, c56229RydA00);
    }
}
