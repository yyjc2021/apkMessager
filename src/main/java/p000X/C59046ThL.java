package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.ThL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59046ThL implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C9Sz A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C59046ThL(C9Sz c9Sz, MailboxFutureImpl mailboxFutureImpl, String str, String str2, String str3, long j, long j2) {
        this.A02 = c9Sz;
        this.A03 = mailboxFutureImpl;
        this.A01 = j;
        this.A00 = j2;
        this.A06 = str;
        this.A05 = str2;
        this.A04 = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A03, false, 0, 1, "MCAMailboxMarketplaceCTA", "OptimisticProcessMarketplaceCallFunctionCTA", C56229Ryd.A00(this, 7));
    }
}
