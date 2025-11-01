package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.orca.mca.MailboxOrcaJNI;

/* renamed from: X.5QA */
/* loaded from: classes4.dex */
public final class C5QA implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ C37771kB A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ String A04;

    public C5QA(C1070751e c1070751e, C37771kB c37771kB, Number number, String str, int i) {
        this.A02 = c37771kB;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A04 = str;
        this.A03 = number;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        String str = (String) C37771kB.A00.A00(2);
        NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new C56269RzL(this, 1), str, 1);
        this.A01.setNotification(str, notificationScopeA01);
        MailboxOrcaJNI.dispatchVOOOO(3, mailbox, this.A04, this.A03, notificationScopeA01);
    }
}
