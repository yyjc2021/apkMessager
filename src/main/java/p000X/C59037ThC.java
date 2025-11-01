package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;

/* renamed from: X.ThC, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59037ThC implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ C37781kC A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public C59037ThC(C1070751e c1070751e, C37781kC c37781kC, String str, int i, long j, boolean z) {
        this.A03 = c37781kC;
        this.A00 = i;
        this.A02 = c1070751e;
        this.A01 = j;
        this.A04 = str;
        this.A05 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A02;
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 169);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, false, 0, 1, "MCAMailboxTam", "TamClientThreadScreenshotNotification", c56229RydA00);
    }
}
