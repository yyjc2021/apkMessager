package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Tgx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59026Tgx implements MailboxCallback {

    /* renamed from: $t */
    public final int f3381$t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    public C59026Tgx(int i, int i2, int i3, long j, Object obj, Object obj2) {
        this.f3381$t = i3;
        this.A03 = obj2;
        this.A01 = i;
        this.A04 = obj;
        this.A00 = i2;
        this.A02 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        C56229Ryd c56229RydA00;
        String str;
        String str2;
        int i;
        int i2;
        switch (this.f3381$t) {
            case 0:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A01);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                objA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 54);
                str = "MCAMailboxOrca";
                str2 = "OrcaMessageTextPayload";
                i = 0;
                L7B l7b = C37771kB.A00;
                i2 = 0;
                break;
            case 1:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A01);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                objA0R = false;
                c56229RydA00 = C56229Ryd.A00(this, 148);
                str = "MCAMailboxTam";
                str2 = "TamClientAttachmentRangeLoadMoreBefore";
                i2 = 1;
                L7B l7b2 = C37781kC.A00;
                break;
            default:
                mailbox = (Mailbox) obj;
                AbstractC1070851f.A06(this.A01);
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                i = 0;
                objA0R = false;
                c56229RydA00 = C56229Ryd.A00(this, 167);
                str = "MCAMailboxTam";
                str2 = "TamTransportAttachmentUpdateInterventionType";
                i2 = 1;
                L7B l7b22 = C37781kC.A00;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c56229RydA00);
    }
}
