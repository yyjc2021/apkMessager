package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Tgc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59005Tgc implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C9Sz A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ String A04;

    public C59005Tgc(C9Sz c9Sz, MailboxFutureImpl mailboxFutureImpl, String str, long j, long j2) {
        this.A02 = c9Sz;
        this.A03 = mailboxFutureImpl;
        this.A01 = j;
        this.A00 = j2;
        this.A04 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, false, 0, 1, "MCAMailboxMarketplaceCTA", "ProcessMarketplaceGenericXMACallFunctionCTA", C56229Ryd.A00(this, 8));
    }
}
