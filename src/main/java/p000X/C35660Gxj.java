package p000X;

import com.facebook.msgorcapinnedmessages.mca.MailboxMSGOrcaPinnedMessages$LoadViewDataOptions;
import com.facebook.msgorcapinnedmessages.mca.MailboxMSGOrcaPinnedMessagesJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.Gxj */
/* loaded from: classes7.dex */
public final class C35660Gxj implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ MailboxMSGOrcaPinnedMessages$LoadViewDataOptions A02;
    public final /* synthetic */ F88 A03;
    public final /* synthetic */ MailboxFutureImpl A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public C35660Gxj(MailboxMSGOrcaPinnedMessages$LoadViewDataOptions mailboxMSGOrcaPinnedMessages$LoadViewDataOptions, F88 f88, MailboxFutureImpl mailboxFutureImpl, String str, int i, long j, boolean z, boolean z2, boolean z3) {
        this.A03 = f88;
        this.A04 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A05 = str;
        this.A02 = mailboxMSGOrcaPinnedMessages$LoadViewDataOptions;
        this.A06 = z;
        this.A08 = z2;
        this.A07 = z3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(F88.A00, 0);
        NotificationScope notificationScopeA00 = mailbox.getSessionedNotificationCenterCallbackManager().A00(new C28290DTk(this, 6), strA1G);
        this.A04.setNotification(strA1G, notificationScopeA00);
        MailboxMSGOrcaPinnedMessagesJNI.dispatchVIJOOOOOZZZZ(2, this.A00, this.A01, mailbox, this.A05, null, this.A02, notificationScopeA00, false, this.A06, this.A08, this.A07);
    }
}
