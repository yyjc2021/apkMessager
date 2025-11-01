package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.6FF */
/* loaded from: classes4.dex */
public final class C6FF implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C6FD A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public C6FF(C6FD c6fd, MailboxFutureImpl mailboxFutureImpl, Number number, int i, long j, boolean z, boolean z2) {
        this.A02 = c6fd;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A04 = number;
        this.A05 = z;
        this.A06 = z2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, new MailboxNullable(null), 0, 1, "MCAMailboxFBMessagingShareWithYou", "FacebookShareWithYou", new C79R(this, 1));
    }
}
