package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Th3, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59031Th3 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3387$t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final Object A03;
    public final Object A04;

    public C59031Th3(int i, int i2, int i3, long j, Object obj, Object obj2) {
        this.f3387$t = i3;
        this.A03 = obj2;
        this.A01 = i;
        this.A04 = obj;
        this.A00 = i2;
        this.A02 = j;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Object objA0R;
        int i;
        C56229Ryd c56229RydA00;
        String str;
        String str2;
        int i2;
        int i3 = this.f3387$t;
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A01);
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A04;
        switch (i3) {
            case 0:
                objA0R = AbstractC165617oR.A0R();
                i = this.A00;
                c56229RydA00 = C56229Ryd.A00(this, 92);
                str = "MCAMailboxSearch";
                str2 = "GetClientThreadPkForResultIdWithPriority";
                i2 = 0;
                L7B l7b = C1070651d.A00;
                break;
            case 1:
                i = 0;
                objA0R = false;
                c56229RydA00 = C56229Ryd.A00(this, 156);
                str = "MCAMailboxTam";
                str2 = "TamClientParticipantUpdateAdminStatus";
                i2 = 1;
                L7B l7b2 = C37781kC.A00;
                break;
            default:
                i = 0;
                objA0R = false;
                c56229RydA00 = C56229Ryd.A00(this, 166);
                str = "MCAMailboxTam";
                str2 = "TamClientThreadUpdateGroupMemberAddMode";
                i2 = 1;
                L7B l7b22 = C37781kC.A00;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c56229RydA00);
    }
}
