package p000X;

import com.facebook.minospushnotification.mca.MailboxMinosPushNotificationJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* renamed from: X.Nsg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49646Nsg implements MailboxCallback {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C46263LvF A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ byte[] A05;
    public final /* synthetic */ byte[] A06;
    public final /* synthetic */ byte[] A07;
    public final /* synthetic */ byte[] A08;
    public final /* synthetic */ byte[] A09;
    public final /* synthetic */ byte[] A0A;

    public C49646Nsg(C46263LvF c46263LvF, MailboxFutureImpl mailboxFutureImpl, String str, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, long j, long j2) {
        this.A02 = c46263LvF;
        this.A03 = mailboxFutureImpl;
        this.A01 = j;
        this.A00 = j2;
        this.A0A = bArr;
        this.A06 = bArr2;
        this.A05 = bArr3;
        this.A08 = bArr4;
        this.A07 = bArr5;
        this.A09 = bArr6;
        this.A04 = str;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C46263LvF.A00, 5);
        NotificationScope notificationScopeA00 = C49662Nsw.A00(accountSession.getSessionedNotificationCenterCallbackManager(), this, strA1G, 6);
        this.A03.setNotification(strA1G, notificationScopeA00);
        MailboxMinosPushNotificationJNI.dispatchVJJOOOOOOOOO(0, this.A01, this.A00, accountSession, this.A0A, this.A06, this.A05, this.A08, this.A07, this.A09, this.A04, notificationScopeA00);
    }
}
