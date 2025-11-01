package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Tgw, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59025Tgw implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C9T0 A04;
    public final /* synthetic */ MailboxFutureImpl A05;

    public C59025Tgw(C9T0 c9t0, MailboxFutureImpl mailboxFutureImpl, int i, int i2, long j, long j2) {
        this.A04 = c9t0;
        this.A05 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = j;
        this.A02 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A05, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxMessageList", "TempMessageAttachmentListAttachmentsInRange", C56229Ryd.A00(this, 26));
    }
}
