package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import java.util.Map;

/* renamed from: X.29f */
/* loaded from: classes2.dex */
public final class C479729f implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C479629e A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Map A04;

    public C479729f(MailboxFutureImpl mailboxFutureImpl, C479629e c479629e, Number number, Map map, int i) {
        this.A02 = c479629e;
        this.A01 = mailboxFutureImpl;
        this.A00 = i;
        this.A03 = number;
        this.A04 = map;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A01;
        MailboxNullable mailboxNullable = new MailboxNullable(null);
        C62252rv c62252rv = new C62252rv(this, 1);
        L7B l7b = C479629e.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullable, 0, 1, "MCAMailboxQP", "BestQuickPromotion", c62252rv);
    }
}
