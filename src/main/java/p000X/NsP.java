package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.shim.mca.MailboxShimJNI;
import java.util.List;

/* loaded from: classes9.dex */
public final class NsP implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ C112715Pz A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ boolean A06;

    public NsP(MailboxFutureImpl mailboxFutureImpl, C112715Pz c112715Pz, String str, List list, long j, long j2, boolean z) {
        this.A03 = c112715Pz;
        this.A02 = mailboxFutureImpl;
        this.A01 = j;
        this.A00 = j2;
        this.A05 = list;
        this.A04 = str;
        this.A06 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(C112715Pz.A00, 0);
        NotificationScope notificationScopeA00 = C49662Nsw.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 10);
        this.A02.setNotification(strA1G, notificationScopeA00);
        MailboxShimJNI.dispatchVJJOOOOZ(0, this.A01, this.A00, mailbox, this.A05, this.A04, notificationScopeA00, this.A06);
    }
}
