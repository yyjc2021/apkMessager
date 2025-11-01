package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.ThB, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59036ThB implements MailboxCallback {
    public final /* synthetic */ double A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C46258LvA A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C59036ThB(MailboxFutureImpl mailboxFutureImpl, C46258LvA c46258LvA, String str, String str2, double d, long j) {
        this.A03 = c46258LvA;
        this.A02 = mailboxFutureImpl;
        this.A00 = d;
        this.A01 = j;
        this.A05 = str;
        this.A04 = str2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A02, false, 0, 1, "MCAMailboxSticker", "IssueAnimateStickerInSearchResults", C56229Ryd.A00(this, 137));
    }
}
