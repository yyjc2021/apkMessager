package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;

/* loaded from: classes7.dex */
public final class Gx1 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ C1070651d A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public Gx1(C1070751e c1070751e, C1070651d c1070651d, String str, int i, boolean z) {
        this.A02 = c1070651d;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A03 = str;
        this.A04 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A01;
        MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
        C30184ECb c30184ECbA00 = C30184ECb.A00(this, 16);
        L7B l7b = C1070651d.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullableA0R, 0, 0, "MCAMailboxSearch", "CommunitySearchResults", c30184ECbA00);
    }
}
