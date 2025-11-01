package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Thd, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59064Thd implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C52312Tn A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public C59064Thd(C52312Tn c52312Tn, MailboxFutureImpl mailboxFutureImpl, String str, String str2, String str3, String str4, long j, long j2) {
        this.A02 = c52312Tn;
        this.A03 = mailboxFutureImpl;
        this.A01 = j;
        this.A00 = j2;
        this.A06 = str;
        this.A04 = str2;
        this.A05 = str3;
        this.A07 = str4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A03;
        C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 140);
        L7B l7b = C52312Tn.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxHighlightsTab", "HighlightsTabMessagesInsert", c56231RyfA00);
    }
}
