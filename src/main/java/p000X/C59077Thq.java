package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* renamed from: X.Thq, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59077Thq implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C52742Wq A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ Boolean A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ List A08;

    public C59077Thq(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, Boolean bool, Number number, String str, List list, int i, long j, long j2) {
        this.A03 = c52742Wq;
        this.A04 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
        this.A06 = number;
        this.A05 = bool;
        this.A07 = str;
        this.A08 = list;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A04;
        C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 68);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxCommunity", "MuteOrUnmuteCommunityMember", c56231RyfA00);
    }
}
