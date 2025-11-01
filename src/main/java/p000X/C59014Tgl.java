package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.Tgl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59014Tgl implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ C37781kC A04;

    public C59014Tgl(C1070751e c1070751e, C37781kC c37781kC, int i, long j, long j2) {
        this.A04 = c37781kC;
        this.A00 = i;
        this.A03 = c1070751e;
        this.A02 = j;
        this.A01 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A03;
        MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 141);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullableA0R, 0, 0, "MCAMailboxTam", "TamPollDetails", c56229RydA00);
    }
}
