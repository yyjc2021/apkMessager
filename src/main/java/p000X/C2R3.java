package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.2R3 */
/* loaded from: classes2.dex */
public final class C2R3 implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C2R2 A02;
    public final /* synthetic */ boolean A03;

    public C2R3(MailboxFutureImpl mailboxFutureImpl, C2R2 c2r2, long j, boolean z) {
        this.A02 = c2r2;
        this.A01 = mailboxFutureImpl;
        this.A00 = j;
        this.A03 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A01, new MailboxNullable(null), 0, 0, "MCAMailboxRecentMessages", "GetTimestampsForLastThreeMessages", new C62252rv(this, 2));
    }
}
