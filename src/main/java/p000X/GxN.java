package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class GxN implements MailboxCallback {
    public final /* synthetic */ F87 A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ Boolean A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;

    public GxN(F87 f87, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, Boolean bool, Number number, Number number2, String str) {
        this.A00 = f87;
        this.A02 = mailboxFutureImpl;
        this.A01 = mailboxFutureImpl2;
        this.A06 = str;
        this.A05 = number;
        this.A04 = number2;
        this.A03 = bool;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, this.A01, false, 0, 1, MailboxFeature.listenForTaskCompletion(F87.A00, this.A02, mailbox), null, "MCAMailboxGroupLinks", "OptimisticFetchPendingGroupInvite", ECV.A02(this, 96));
    }
}
