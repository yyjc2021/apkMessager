package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.EEl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30238EEl implements MailboxCallback {

    /* renamed from: $t */
    public final int f1634$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;

    public C30238EEl(C1070751e c1070751e, C1070651d c1070651d, int i, int i2, int i3) {
        this.f1634$t = i3;
        this.A02 = c1070651d;
        this.A01 = i;
        this.A03 = c1070751e;
        this.A00 = i2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        int i;
        C30184ECb c30184ECbA00;
        String str;
        String str2;
        int i2;
        if (this.f1634$t != 0) {
            mailbox = (Mailbox) obj;
            AbstractC1070851f.A06(this.A01);
            mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            mailboxNullableA0R = AbstractC165617oR.A0R();
            c30184ECbA00 = C30184ECb.A00(this, 13);
            str = "MCAMailboxSearch";
            str2 = "SearchNullstatePymk";
            i = 0;
            L7B l7b = C1070651d.A00;
            i2 = 0;
        } else {
            mailbox = (Mailbox) obj;
            AbstractC1070851f.A06(this.A01);
            mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            mailboxNullableA0R = AbstractC165617oR.A0R();
            i = this.A00;
            c30184ECbA00 = C30184ECb.A00(this, 6);
            str = "MCAMailboxSearch";
            str2 = "QueryStateRankScores";
            i2 = 0;
            L7B l7b2 = C1070651d.A00;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i2, str, str2, c30184ECbA00);
    }
}
