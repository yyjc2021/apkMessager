package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.5qe */
/* loaded from: classes4.dex */
public final class C122965qe implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ C1070651d A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    public C122965qe(C1070751e c1070751e, C1070651d c1070651d, Number number, int i, int i2, boolean z, boolean z2, boolean z3) {
        this.A03 = c1070651d;
        this.A01 = i;
        this.A02 = c1070751e;
        this.A00 = i2;
        this.A04 = number;
        this.A07 = z;
        this.A05 = z2;
        this.A06 = z3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A01);
        C1070751e c1070751e = this.A02;
        MailboxNullable mailboxNullable = new MailboxNullable(null);
        int i = this.A00;
        C79R c79r = new C79R(this, 4);
        String strA00 = ECE.A00(42);
        L7B l7b = C1070651d.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullable, i, 0, strA00, "SearchableThreads", c79r);
    }
}
