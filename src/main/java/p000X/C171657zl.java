package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.7zl */
/* loaded from: classes5.dex */
public final class C171657zl implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C479629e A03;
    public final /* synthetic */ String A04;

    public C171657zl(MailboxFutureImpl mailboxFutureImpl, C479629e c479629e, String str, int i, int i2) {
        this.A03 = c479629e;
        this.A02 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = i2;
        this.A04 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A02;
        C188468uX c188468uX = new C188468uX(this, 1);
        L7B l7b = C479629e.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxQP", "UpsertQpTriggerEvent", c188468uX);
    }
}
