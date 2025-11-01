package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* loaded from: classes9.dex */
public final class Ns5 implements MailboxCallback {

    /* renamed from: $t */
    public final int f2915$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;

    public Ns5(int i, long j, long j2, Object obj, Object obj2) {
        this.f2915$t = i;
        this.A02 = obj;
        this.A03 = obj2;
        this.A00 = j;
        this.A01 = j2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        Object objA0R;
        L7S l7sA00;
        String str;
        String str2;
        int i2;
        int i3 = this.f2915$t;
        Mailbox mailbox = (Mailbox) obj;
        MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
        switch (i3) {
            case 0:
                i = 0;
                objA0R = false;
                l7sA00 = L7S.A00(this, 22);
                str = "MCAMailboxInThreadBanner";
                str2 = "SetCTAEnabled";
                i2 = 1;
                break;
            case 1:
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 34);
                str = "MCAMailboxMessengerPSI";
                str2 = "MessengerPSINameForSenderID";
                i = 0;
                L7B l7b = C101754p6.A00;
                i2 = 0;
                break;
            default:
                objA0R = AbstractC165617oR.A0R();
                l7sA00 = L7S.A00(this, 36);
                str = "MCAMailboxMessengerPSI";
                str2 = "MessengerPSINameForThreadID";
                i = 0;
                L7B l7b2 = C101754p6.A00;
                i2 = 0;
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, i2, str, str2, l7sA00);
    }
}
