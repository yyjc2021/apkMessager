package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;

/* loaded from: classes7.dex */
public final class GxK implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ PrivacyContext A02;
    public final /* synthetic */ C1070651d A03;
    public final /* synthetic */ Object A04;
    public final /* synthetic */ boolean A05;

    public GxK(C1070751e c1070751e, PrivacyContext privacyContext, C1070651d c1070651d, Object obj, int i, boolean z) {
        this.A03 = c1070651d;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A02 = privacyContext;
        this.A04 = obj;
        this.A05 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A01;
        MailboxNullable mailboxNullableA0x = ECF.A0x(null);
        PrivacyContext privacyContext = this.A02;
        C30184ECb c30184ECbA00 = C30184ECb.A00(this, 15);
        L7B l7b = C1070651d.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, mailboxNullableA0x, 0, 0, null, privacyContext, "MCAMailboxSearch", "SearchThreadsContainingExactlySelectedUsers", c30184ECbA00);
    }
}
