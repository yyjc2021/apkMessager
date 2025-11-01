package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes7.dex */
public final class GxC implements MailboxCallback {

    /* renamed from: $t */
    public final int f1973$t;
    public final int A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    public GxC(int i, int i2, long j, Object obj, Object obj2, boolean z) {
        this.f1973$t = i2;
        this.A02 = obj2;
        this.A03 = obj;
        this.A00 = i;
        this.A01 = j;
        this.A04 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        MailboxFutureImpl mailboxFutureImpl;
        int i;
        Object objA0R;
        C30184ECb c30184ECbA00;
        String str;
        String str2;
        int i2;
        Mailbox mailbox = (Mailbox) obj;
        if (this.f1973$t != 0) {
            mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            objA0R = AbstractC165617oR.A0R();
            c30184ECbA00 = C30184ECb.A00(this, 61);
            str = "MCAMailboxThread";
            str2 = "ThreadLastSentMessages";
            i = 0;
            i2 = 1;
            L7B l7b = F86.A00;
        } else {
            AbstractC1070851f.A06(this.A00);
            mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            i = 0;
            objA0R = false;
            c30184ECbA00 = C30184ECb.A00(this, 58);
            str = "MCAMailboxTam";
            str2 = "TamClientThreadSetEnableDeviceBackup";
            i2 = 1;
            L7B l7b2 = C37781kC.A00;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, c30184ECbA00);
    }
}
