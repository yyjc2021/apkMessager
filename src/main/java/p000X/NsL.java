package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;

/* loaded from: classes9.dex */
public final class NsL implements MailboxCallback {

    /* renamed from: $t */
    public final int f2923$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final Object A04;
    public final Object A05;

    public NsL(Object obj, Object obj2, int i, int i2, int i3, int i4, long j) {
        this.f2923$t = i4;
        this.A04 = obj2;
        this.A05 = obj;
        this.A01 = i;
        this.A02 = i2;
        this.A00 = i3;
        this.A03 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object objA0R;
        L7S l7sA00;
        String str;
        String str2;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f2923$t) {
            case 0:
                mailboxFutureImpl = (MailboxFutureImpl) this.A05;
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 48);
                str = "MCAMailboxQP";
                str2 = "OptimisticUpdateEventTimestamp";
                i2 = 1;
                L7B l7b = C479629e.A00;
                break;
            case 1:
                AbstractC1070851f.A06(this.A02);
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A05;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                L7S l7sA002 = L7S.A00(this, 59);
                String strA00 = ECE.A00(42);
                L7B l7b2 = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0R, 0, 0, strA00, "SearchEntities", l7sA002);
                return;
            default:
                AbstractC1070851f.A06(this.A02);
                mailboxFutureImpl = (MailboxFutureImpl) this.A05;
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 73);
                str = "MCAMailboxTam";
                str2 = "TamClientDisappearingMessageUpgradeInsertAdminMessage";
                i = 0;
                i2 = 1;
                L7B l7b3 = C37781kC.A00;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, l7sA00);
    }
}
