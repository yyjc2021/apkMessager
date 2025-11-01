package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;

/* loaded from: classes9.dex */
public final class Ns1 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ C37781kC A02;
    public final /* synthetic */ boolean A03;

    public Ns1(C1070751e c1070751e, C37781kC c37781kC, int i, boolean z) {
        this.A02 = c37781kC;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A03 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A01;
        L7S l7sA00 = L7S.A00(this, 77);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, false, 0, 1, "MCAMailboxTam", "TamTransportScheduleEphemeralMessageErrorLoggingTaskIfNeeded", l7sA00);
    }
}
