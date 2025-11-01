package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;

/* loaded from: classes7.dex */
public final class EGC implements MailboxCallback {

    /* renamed from: $t */
    public final int f1650$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public EGC(C1070751e c1070751e, PrivacyContext privacyContext, C1070651d c1070651d, Number number, String str, int i, int i2) {
        this.f1650$t = i2;
        this.A01 = c1070651d;
        this.A00 = i;
        this.A02 = c1070751e;
        if (i2 != 0) {
            this.A04 = privacyContext;
            this.A05 = str;
            this.A03 = number;
        } else {
            this.A03 = privacyContext;
            this.A05 = str;
            this.A04 = number;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f1650$t != 0) {
            AbstractC1070851f.A06(this.A00);
            MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
            MailboxNullable mailboxNullableA0x = ECF.A0x(null);
            PrivacyContext privacyContext = (PrivacyContext) this.A04;
            C30184ECb c30184ECbA00 = C30184ECb.A00(this, 7);
            L7B l7b = C1070651d.A00;
            MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, mailboxNullableA0x, 0, 0, null, privacyContext, "MCAMailboxSearch", "LoadStatusForQuery", c30184ECbA00);
            return;
        }
        AbstractC1070851f.A06(this.A00);
        MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
        MailboxNullable mailboxNullableA0x2 = ECF.A0x(null);
        PrivacyContext privacyContext2 = (PrivacyContext) this.A03;
        C30184ECb c30184ECbA002 = C30184ECb.A00(this, 4);
        L7B l7b2 = C1070651d.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl2, mailboxNullableA0x2, 0, 1, null, privacyContext2, "MCAMailboxSearch", "GetSearchErrorStateInfo", c30184ECbA002);
    }
}
