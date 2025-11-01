package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Nsa */
/* loaded from: classes9.dex */
public final class C49640Nsa implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ MailboxFutureImpl A05;
    public final /* synthetic */ C46268LvK A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;

    public C49640Nsa(MailboxFutureImpl mailboxFutureImpl, C46268LvK c46268LvK, String str, String str2, int i, long j, long j2, long j3, long j4) {
        this.A06 = c46268LvK;
        this.A05 = mailboxFutureImpl;
        this.A00 = i;
        this.A04 = j;
        this.A03 = j2;
        this.A02 = j3;
        this.A01 = j4;
        this.A07 = str;
        this.A08 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A05;
        L7S l7sA00 = L7S.A00(this, 53);
        L7B l7b = C46268LvK.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxReactionV2", "OptimisticUpsertUserCentricReaction", l7sA00);
    }
}
