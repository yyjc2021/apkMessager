package p000X;

import com.facebook.messengerrankingextension.mca.MailboxMessengerRankingExtensionJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import java.util.Map;

/* renamed from: X.5XQ */
/* loaded from: classes4.dex */
public final class C5XQ implements MailboxCallback {
    public final /* synthetic */ C5XP A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ PrivacyContext A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Map A07;
    public final /* synthetic */ Map A08;

    public C5XQ(C5XP c5xp, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, Number number, Number number2, Number number3, Number number4, Map map, Map map2) {
        this.A00 = c5xp;
        this.A01 = mailboxFutureImpl;
        this.A03 = number;
        this.A04 = number2;
        this.A06 = number3;
        this.A05 = number4;
        this.A08 = map;
        this.A07 = map2;
        this.A02 = privacyContext;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String str = (String) C5XP.A00.A00(1);
        NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new C187808sb(str, this, 1), str, 1);
        this.A01.setNotification(str, notificationScopeA01);
        MailboxMessengerRankingExtensionJNI.dispatchVOOOOOOOOOO(0, mailbox, "mldw_key", this.A03, this.A04, this.A06, this.A05, this.A08, this.A07, this.A02, notificationScopeA01);
    }
}
