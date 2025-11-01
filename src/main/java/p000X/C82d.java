package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.82d */
/* loaded from: classes5.dex */
public final class C82d implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C23O A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Object A04;
    public final /* synthetic */ Object A05;

    public C82d(MailboxFutureImpl mailboxFutureImpl, C23O c23o, Number number, Object obj, Object obj2, long j) {
        this.A02 = c23o;
        this.A01 = mailboxFutureImpl;
        this.A00 = j;
        this.A03 = number;
        this.A05 = obj;
        this.A04 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, this.A01, new MailboxNullable(null), 0, 1, "MCAMailboxTopBanners", "TopBannersList", new C188468uX(this, 2));
    }
}
