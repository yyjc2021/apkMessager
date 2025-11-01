package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class Gx3 implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ F7e A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;

    public Gx3(F7e f7e, MailboxFutureImpl mailboxFutureImpl, Number number, String str, long j, long j2) {
        this.A02 = f7e;
        this.A03 = mailboxFutureImpl;
        this.A01 = j;
        this.A00 = j2;
        this.A05 = str;
        this.A04 = number;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, new C34048G1u(), 0, 1, "MCAMailboxContentReplyReminder", "EligibleClientAttachmentForContentReminder", ECV.A02(this, 80));
    }
}
