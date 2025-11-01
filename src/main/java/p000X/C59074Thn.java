package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import java.util.List;

/* renamed from: X.Thn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59074Thn implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ C37781kC A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ List A06;
    public final /* synthetic */ List A07;

    public C59074Thn(C1070751e c1070751e, C37781kC c37781kC, List list, List list2, List list3, int i, long j, long j2) {
        this.A04 = c37781kC;
        this.A00 = i;
        this.A03 = c1070751e;
        this.A02 = j;
        this.A01 = j2;
        this.A05 = list;
        this.A06 = list2;
        this.A07 = list3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A03;
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 160);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, false, 0, 1, "MCAMailboxTam", "TamClientPollUpdate", c56229RydA00);
    }
}
