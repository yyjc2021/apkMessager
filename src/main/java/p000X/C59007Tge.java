package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Tge, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59007Tge implements MailboxCallback {

    /* renamed from: $t */
    public final int f3374$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public C59007Tge(int i, long j, long j2, Object obj, Object obj2) {
        this.f3374$t = i;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = j;
        this.A01 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        Object objA0R;
        C56231Ryf c56231RyfA00;
        String str;
        String str2;
        int i2;
        int i3 = this.f3374$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
        if (i3 != 0) {
            objA0R = AbstractC165617oR.A0R();
            c56231RyfA00 = C56231Ryf.A00(this, 169);
            str = "MCAMailboxLocationSharing";
            str2 = "GetE2eeLiveLocationSessions";
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            objA0R = false;
            c56231RyfA00 = C56231Ryf.A00(this, 132);
            str = "MCAMailboxGamesBotThread";
            str2 = "GetGamesBotThreadCTA";
            i2 = 1;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c56231RyfA00);
    }
}
