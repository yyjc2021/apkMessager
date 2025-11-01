package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.TgY, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59001TgY implements MailboxCallback {
    public final /* synthetic */ C52742Wq A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C59001TgY(C52742Wq c52742Wq, MailboxFutureImpl mailboxFutureImpl, String str, String str2, String str3) {
        this.A00 = c52742Wq;
        this.A01 = mailboxFutureImpl;
        this.A03 = str;
        this.A04 = str2;
        this.A02 = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A01;
        C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 69);
        L7B l7b = C52742Wq.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxCommunity", "OptimisticEditMessage", c56231RyfA00);
    }
}
