package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import com.facebook.stories.mca.MailboxStoriesJNI;
import java.util.List;

/* renamed from: X.2TV */
/* loaded from: classes2.dex */
public final class C2TV implements MailboxCallback {
    public final /* synthetic */ MailboxFutureImpl A00;
    public final /* synthetic */ C2TU A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ List A08;

    public C2TV(MailboxFutureImpl mailboxFutureImpl, C2TU c2tu, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, List list) {
        this.A01 = c2tu;
        this.A00 = mailboxFutureImpl;
        this.A07 = number;
        this.A06 = number2;
        this.A05 = number3;
        this.A04 = number4;
        this.A03 = number5;
        this.A02 = number6;
        this.A08 = list;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String str = (String) C2TU.A00.A00(10);
        NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new C62562sQ(str, this, 2), str, 1);
        this.A00.setNotification(str, notificationScopeA01);
        MailboxStoriesJNI.dispatchVOOOOOOOOOO(4, mailbox, this.A07, this.A06, this.A05, this.A04, this.A03, this.A02, this.A08, "dadbbd68d34735f7a39b791542ad0ecd1b257eddf3e70ab790d47b3cedd8b093", notificationScopeA01);
    }
}
