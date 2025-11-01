package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;

/* loaded from: classes11.dex */
public final class Th9 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C1070751e A02;
    public final /* synthetic */ C1070651d A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;

    public Th9(C1070751e c1070751e, C1070651d c1070651d, Number number, String str, int i, int i2) {
        this.A03 = c1070651d;
        this.A00 = i;
        this.A02 = c1070751e;
        this.A01 = i2;
        this.A05 = str;
        this.A04 = number;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A02;
        MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 95);
        L7B l7b = C1070651d.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullableA0R, 0, 0, "MCAMailboxSearch", "MessageSearchQueryStatus", c56229RydA00);
    }
}
