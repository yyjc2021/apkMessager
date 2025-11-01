package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.5Q1 */
/* loaded from: classes4.dex */
public final class C5Q1 implements MailboxCallback {
    public final /* synthetic */ MailboxFutureImpl A00;
    public final /* synthetic */ C112715Pz A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ boolean A04;

    public C5Q1(MailboxFutureImpl mailboxFutureImpl, C112715Pz c112715Pz, Number number, Number number2, boolean z) {
        this.A01 = c112715Pz;
        this.A00 = mailboxFutureImpl;
        this.A02 = number;
        this.A03 = number2;
        this.A04 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A00;
        C79R c79r = new C79R(this, 5);
        L7B l7b = C112715Pz.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, "MCAMailboxShim", "SHIMTransportHybridThreadUpdateLimitSharingSettings", c79r);
    }
}
