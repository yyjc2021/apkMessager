package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import java.util.List;

/* renamed from: X.2fY */
/* loaded from: classes2.dex */
public final class C56412fY implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C2TU A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public C56412fY(MailboxFutureImpl mailboxFutureImpl, C2TU c2tu, List list, List list2, List list3, int i, boolean z, boolean z2) {
        this.A02 = c2tu;
        this.A01 = mailboxFutureImpl;
        this.A00 = i;
        this.A03 = list;
        this.A05 = list2;
        this.A04 = list3;
        this.A07 = z;
        this.A06 = z2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl = this.A01;
        MailboxNullable mailboxNullable = new MailboxNullable(null);
        C62252rv c62252rv = new C62252rv(this, 3);
        L7B l7b = C2TU.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullable, 0, 0, "MCAMailboxStories", "OrcaFetchStories", c62252rv);
    }
}
