package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;

/* renamed from: X.ThA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59035ThA implements MailboxCallback {
    public final /* synthetic */ MailboxFutureImpl A00;
    public final /* synthetic */ C112715Pz A01;
    public final /* synthetic */ List A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public C59035ThA(MailboxFutureImpl mailboxFutureImpl, C112715Pz c112715Pz, List list, List list2, boolean z, boolean z2) {
        this.A01 = c112715Pz;
        this.A00 = mailboxFutureImpl;
        this.A03 = list;
        this.A02 = list2;
        this.A04 = z;
        this.A05 = z2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A00;
        C5Q2 c5q2 = new C5Q2(null, null);
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 117);
        L7B l7b = C112715Pz.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, c5q2, 0, 1, "MCAMailboxShim", "SHIMThreadsCalculateTransportKey", c56229RydA00);
    }
}
