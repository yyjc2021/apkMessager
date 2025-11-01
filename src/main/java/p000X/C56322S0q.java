package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.S0q, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56322S0q implements MailboxCallback {

    /* renamed from: $t */
    public final int f3299$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    @NeverInline
    public C56322S0q(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f3299$t = i2;
        this.A01 = obj;
        this.A03 = obj2;
        this.A00 = i;
        this.A04 = obj3;
        this.A02 = obj4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        MailboxNullable mailboxNullableA0R;
        C56229Ryd c56229RydA00;
        String str;
        String str2;
        int i;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f3299$t) {
            case 0:
                mailboxFutureImpl = (MailboxFutureImpl) this.A03;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 22);
                str = "MCAMailboxMessageList";
                str2 = "UnreadAttachmentsForThreadsWithMessageLimit";
                i = 0;
                i2 = 1;
                break;
            case 1:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 44);
                str = "MCAMailboxOrca";
                str2 = "OrcaMessagesForNotification";
                i = 0;
                L7B l7b = C37771kB.A00;
                i2 = 0;
                break;
            case 2:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 51);
                str = "MCAMailboxOrca";
                str2 = "OrcaEnsureAdvancedCryptoContacts";
                i = 0;
                i2 = 1;
                L7B l7b2 = C37771kB.A00;
                break;
            default:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl2 = (MailboxFutureImpl) this.A03;
                MailboxNullable mailboxNullableA0x = ECF.A0x(null);
                PrivacyContext privacyContext = (PrivacyContext) this.A04;
                C56229Ryd c56229RydA002 = C56229Ryd.A00(this, 93);
                L7B l7b3 = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl2, mailboxNullableA0x, 0, 0, null, privacyContext, "MCAMailboxSearch", "GetOpenThreadKeyFromCutoverThreadKey", c56229RydA002);
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, mailboxNullableA0R, i, i2, str, str2, c56229RydA00);
    }
}
