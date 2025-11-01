package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.2Se */
/* loaded from: classes2.dex */
public final class C52002Se implements MailboxCallback {
    public final /* synthetic */ C2S9 A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;

    public C52002Se(C2S9 c2s9, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, String str, String str2, String str3) {
        this.A00 = c2s9;
        this.A01 = mailboxFutureImpl;
        this.A05 = number;
        this.A04 = number2;
        this.A03 = number3;
        this.A02 = number4;
        this.A06 = number5;
        this.A08 = number6;
        this.A07 = number7;
        this.A0A = str;
        this.A09 = str2;
        this.A0B = str3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String str = (String) C2S9.A00.A00(47);
        NotificationScope notificationScopeA01 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A01(new C62562sQ(str, this, 1), str, 1);
        this.A01.setNotification(str, notificationScopeA01);
        MailboxCoreJNI.dispatchVOOOOOOOOOOOO(4, accountSession, this.A05, this.A04, this.A03, this.A02, this.A06, this.A08, this.A07, this.A0A, this.A09, this.A0B, notificationScopeA01);
    }
}
