package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import java.util.List;

/* renamed from: X.5qc */
/* loaded from: classes4.dex */
public final class C122945qc implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ C37771kB A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ boolean A06;

    public C122945qc(C1070751e c1070751e, C37771kB c37771kB, List list, List list2, int i, int i2, boolean z) {
        this.A03 = c37771kB;
        this.A01 = i;
        this.A02 = c1070751e;
        this.A00 = i2;
        this.A05 = list;
        this.A04 = list2;
        this.A06 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A01);
        C1070751e c1070751e = this.A02;
        MailboxNullable mailboxNullable = new MailboxNullable(null);
        C79R c79r = new C79R(this, 2);
        String strA00 = AbstractC56223RyW.A00(25);
        L7B l7b = C37771kB.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullable, 0, 1, strA00, "OrcaThreadAttachments", c79r);
    }
}
