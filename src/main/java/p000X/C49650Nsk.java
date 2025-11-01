package p000X;

import com.facebook.messengerpsi.mca.MailboxMessengerPSIJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* renamed from: X.Nsk */
/* loaded from: classes9.dex */
public final class C49650Nsk implements MailboxCallback {
    public final /* synthetic */ C101754p6 A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ Number A0A;
    public final /* synthetic */ Number A0B;
    public final /* synthetic */ List A0C;
    public final /* synthetic */ List A0D;
    public final /* synthetic */ List A0E;

    public C49650Nsk(C101754p6 c101754p6, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, Number number8, Number number9, Number number10, List list, List list2, List list3) {
        this.A00 = c101754p6;
        this.A01 = mailboxFutureImpl;
        this.A0E = list;
        this.A0D = list2;
        this.A09 = number;
        this.A03 = number2;
        this.A0C = list3;
        this.A05 = number3;
        this.A06 = number4;
        this.A08 = number5;
        this.A02 = number6;
        this.A0A = number7;
        this.A0B = number8;
        this.A04 = number9;
        this.A07 = number10;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C101754p6.A00, 14);
        NotificationScope notificationScopeA00 = C49662Nsw.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G, 2);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxMessengerPSIJNI.dispatchVOOOOOOOOOOOOOOO(10, accountSession, this.A0E, this.A0D, this.A09, this.A03, this.A0C, this.A05, this.A06, this.A08, this.A02, this.A0A, this.A0B, this.A04, this.A07, notificationScopeA00);
    }
}
