package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;

/* renamed from: X.ThD */
/* loaded from: classes11.dex */
public final class C59038ThD implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ C37781kC A04;
    public final /* synthetic */ String A05;

    public C59038ThD(C1070751e c1070751e, C37781kC c37781kC, String str, int i, int i2, long j) {
        this.A04 = c37781kC;
        this.A01 = i;
        this.A03 = c1070751e;
        this.A00 = i2;
        this.A02 = j;
        this.A05 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A01);
        C1070751e c1070751e = this.A03;
        C56230Rye c56230RyeA00 = C56230Rye.A00(this, 24);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, false, 0, 1, "MCAMailboxTam", "TamTransportAttachmentUpdatePath", c56230RyeA00);
    }
}
