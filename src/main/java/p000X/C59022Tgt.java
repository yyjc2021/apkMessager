package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Tgt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59022Tgt implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C119675ka A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C59022Tgt(C119675ka c119675ka, MailboxFutureImpl mailboxFutureImpl, String str, String str2, String str3, long j) {
        this.A01 = c119675ka;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
        this.A05 = str;
        this.A04 = str2;
        this.A03 = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A02, false, 0, 1, "MCAMailboxMemories", "RecordMemoryEngagementEvent", C56229Ryd.A00(this, 20));
    }
}
