package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.TgS, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58995TgS implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C52742Wq A02;
    public final /* synthetic */ MailboxFutureImpl A03;

    public C58995TgS(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, long j, long j2) {
        this.A02 = c52742Wq;
        this.A03 = mailboxFutureImpl;
        this.A00 = j;
        this.A01 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A03;
        MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
        C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 66);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0R, 0, 1, "MCAMailboxCommunity", "LeaveCommunity", c56231RyfA00);
    }
}
