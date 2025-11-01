package p000X;

import com.facebook.fbservice.service.ServiceException;
import com.facebook.msys.mca.MailboxNullable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DgO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28763DgO implements Runnable {
    public static final String __redex_internal_original_name = "GroupInviteFragment$joinGroupMessageRequestCallback$1$1";
    public final /* synthetic */ B43 A00;
    public final /* synthetic */ MailboxNullable A01;

    @NeverInline
    public RunnableC28763DgO(B43 b43, MailboxNullable mailboxNullable) {
        this.A01 = mailboxNullable;
        this.A00 = b43;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Number number;
        MailboxNullable mailboxNullable = this.A01;
        if (mailboxNullable != null && (number = (Number) mailboxNullable.value) != null && number.intValue() > 0) {
            B43 b43 = this.A00;
            b43.A0C = true;
            C7I c7i = (C7I) b43;
            ((C1289265n) C273418w.A0D(c7i.A00)).A06(AbstractC22352AkD.A0b(c7i.A1Y()), "message_requests");
            return;
        }
        B43 b432 = this.A00;
        C34820Gfu c34820Gfu = b432.A02;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        C125865w9 c125865w9 = (C125865w9) AbstractC22356AkH.A0l(b432, 49309);
        c125865w9.A02(c125865w9.A04(ServiceException.A00(new Throwable("Failed to join group invite."))));
    }
}
