package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;

/* renamed from: X.Th1, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59029Th1 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3385$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public C59029Th1(Object obj, Object obj2, Object obj3, String str, int i, int i2) {
        this.f3385$t = i2;
        this.A01 = obj3;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = i;
        this.A04 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3385$t) {
            case 0:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0R = AbstractC165617oR.A0R();
                C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 49);
                L7B l7b = C37771kB.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, 0, 0, "MCAMailboxOrca", "MessageSendErrorsForMessage", c56229RydA00);
                break;
            case 1:
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, false, 0, 1, null, (PrivacyContext) this.A03, "MCAMailboxPresence", "ReportAppState", C56229Ryd.A00(this, 59));
                break;
            default:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0x = ECF.A0x(null);
                PrivacyContext privacyContext = (PrivacyContext) this.A03;
                C56229Ryd c56229RydA002 = C56229Ryd.A00(this, 101);
                String strA00 = ECE.A00(403);
                L7B l7b2 = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0x, 0, 0, null, privacyContext, "MCAMailboxSearch", strA00, c56229RydA002);
                break;
        }
    }
}
