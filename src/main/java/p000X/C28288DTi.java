package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.DTi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28288DTi implements MailboxCallback {

    /* renamed from: $t */
    public final int f1351$t;
    public final int A00;
    public final long A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    public C28288DTi(C1070751e c1070751e, C37781kC c37781kC, int i, int i2, long j, long j2) {
        this.f1351$t = i2;
        this.A03 = c37781kC;
        this.A00 = i;
        this.A04 = c1070751e;
        switch (i2) {
            case 2:
            case 3:
                this.A01 = j;
                this.A02 = j2;
                break;
            default:
                this.A02 = j;
                this.A01 = j2;
                break;
        }
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        Object c27262Cra;
        C22420AlK c22420AlKA01;
        String strA00;
        String str;
        int i;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        switch (this.f1351$t) {
            case 0:
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                c27262Cra = new C27262Cra();
                c22420AlKA01 = C22420AlK.A01(this, 56);
                strA00 = AbstractC56223RyW.A00(73);
                str = "MagicalMessengerGetClientMessagesAfterTimestamp";
                i = 0;
                i2 = 1;
                break;
            case 1:
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                c27262Cra = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 86);
                strA00 = C18M.A00(140);
                str = "QuickPromotionEvent";
                i = 0;
                i2 = 1;
                L7B l7b = C479629e.A00;
                break;
            case 2:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                c27262Cra = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 92);
                strA00 = "MCAMailboxTam";
                str = "TamPollVotersList";
                i = 0;
                L7B l7b2 = C37781kC.A00;
                i2 = 0;
                break;
            case 3:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                c27262Cra = AbstractC165617oR.A0R();
                c22420AlKA01 = C22420AlK.A01(this, 95);
                strA00 = "MCAMailboxTam";
                str = "TamClientDoesThreadHaveActivitySinceTimestamp";
                i = 0;
                L7B l7b22 = C37781kC.A00;
                i2 = 0;
                break;
            default:
                AbstractC1070851f.A06(this.A00);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                c27262Cra = false;
                c22420AlKA01 = C22420AlK.A01(this, 96);
                strA00 = "MCAMailboxTam";
                str = "TamClientThreadMuteUntil";
                i2 = 1;
                L7B l7b3 = C37781kC.A00;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c27262Cra, i, i2, strA00, str, c22420AlKA01);
    }

    public C28288DTi(Object obj, Object obj2, int i, int i2, long j, long j2) {
        this.f1351$t = i2;
        this.A03 = obj;
        this.A04 = obj2;
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
    }
}
