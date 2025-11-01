package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;

/* renamed from: X.Thi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59069Thi implements MailboxCallback {

    /* renamed from: $t */
    public final int f3399$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    public C59069Thi(int i, long j, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f3399$t = i;
        this.A01 = obj;
        this.A04 = obj2;
        this.A00 = j;
        this.A06 = obj3;
        this.A03 = obj4;
        this.A02 = obj5;
        this.A05 = obj6;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        C56231Ryf c56231RyfA00;
        String str;
        String str2;
        int i;
        switch (this.f3399$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A04;
                objA0R = AbstractC165617oR.A0R();
                c56231RyfA00 = C56231Ryf.A00(this, 144);
                str = "MCAMailboxInbox";
                str2 = "GetThreadWindowMessages";
                i = 0;
                break;
            case 1:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                i = 0;
                objA0R = false;
                c56231RyfA00 = C56231Ryf.A00(this, 164);
                str = "MCAMailboxLocationSharing";
                str2 = "CreateStaticLocationShare";
                break;
            default:
                return;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, i, 1, str, str2, c56231RyfA00);
    }
}
