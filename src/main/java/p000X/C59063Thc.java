package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* renamed from: X.Thc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59063Thc implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ CBS A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ List A06;
    public final /* synthetic */ boolean A07;

    public C59063Thc(CBS cbs, MailboxFutureImpl mailboxFutureImpl, MailboxFutureImpl mailboxFutureImpl2, String str, List list, int i, int i2, boolean z) {
        this.A02 = cbs;
        this.A04 = mailboxFutureImpl;
        this.A03 = mailboxFutureImpl2;
        this.A01 = i;
        this.A00 = i2;
        this.A06 = list;
        this.A05 = str;
        this.A07 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, this.A03, false, 0, 1, MailboxFeature.listenForTaskCompletion(CBS.A00, this.A04, mailbox), null, "MCAMailboxCuckoo", "OptInInteropForUserWithPrimaryDevice", C56231Ryf.A00(this, 112));
    }
}
