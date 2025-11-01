package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.ThZ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59060ThZ implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ C1070751e A05;
    public final /* synthetic */ C37781kC A06;

    public C59060ThZ(C1070751e c1070751e, C37781kC c37781kC, int i, int i2, long j, long j2, long j3) {
        this.A06 = c37781kC;
        this.A01 = i;
        this.A05 = c1070751e;
        this.A00 = i2;
        this.A04 = j;
        this.A03 = j2;
        this.A02 = j3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A01);
        C1070751e c1070751e = this.A05;
        MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
        C56230Rye c56230RyeA00 = C56230Rye.A00(this, 26);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullableA0R, 0, 1, "MCAMailboxTam", "TamClientAttachmentGetCountInRange", c56230RyeA00);
    }
}
