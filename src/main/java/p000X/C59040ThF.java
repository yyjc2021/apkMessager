package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;
import java.util.Map;

/* renamed from: X.ThF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59040ThF implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C52742Wq A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ Map A06;

    public C59040ThF(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, String str, List list, Map map, long j) {
        this.A01 = c52742Wq;
        this.A03 = mailboxFutureImpl;
        this.A02 = mailboxFutureImpl2;
        this.A00 = j;
        this.A04 = str;
        this.A05 = list;
        this.A06 = map;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, this.A02, false, 0, 1, MailboxFeature.listenForTaskCompletion(C52742Wq.A00, this.A03, mailbox), null, "MCAMailboxCommunity", "VerifyThreadsActivityStatus", C56231Ryf.A00(this, 84));
    }
}
