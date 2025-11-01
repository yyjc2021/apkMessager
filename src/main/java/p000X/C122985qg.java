package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.5qg */
/* loaded from: classes4.dex */
public final class C122985qg implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ C1070651d A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;

    public C122985qg(C1070751e c1070751e, C1070651d c1070651d, Number number, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A03 = c1070651d;
        this.A01 = i;
        this.A02 = c1070751e;
        this.A00 = i2;
        this.A04 = number;
        this.A06 = z;
        this.A0A = z2;
        this.A09 = z3;
        this.A08 = z4;
        this.A07 = z5;
        this.A05 = z6;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A01);
        C1070751e c1070751e = this.A02;
        MailboxNullable mailboxNullable = new MailboxNullable(null);
        int i = this.A00;
        C79R c79r = new C79R(this, 3);
        String strA00 = ECE.A00(42);
        L7B l7b = C1070651d.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullable, i, 0, strA00, "SearchableContacts", c79r);
    }
}
