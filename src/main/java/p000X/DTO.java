package p000X;

import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.advancedcryptotransportmedia.mca.MailboxAdvancedCryptoTransportMediaJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes6.dex */
public final class DTO implements MailboxCallback {

    /* renamed from: $t */
    public final int f1346$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final boolean A07;

    public DTO(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, boolean z) {
        this.f1346$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A06 = obj3;
        this.A03 = obj4;
        this.A04 = obj5;
        this.A05 = obj6;
        this.A02 = obj7;
        this.A07 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        if (this.f1346$t != 0) {
            String str = (String) C1290766h.A00.A00(4);
            NotificationScope notificationScopeA00 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C56243Rys(str, this, 12), str);
            ((MailboxFutureImpl) this.A03).setNotification(str, notificationScopeA00);
            MailboxAdvancedCryptoTransportMediaJNI.dispatchVOOOOOOOZ(2, accountSession, this.A06, this.A01, this.A02, this.A04, this.A05, notificationScopeA00, this.A07);
            return;
        }
        String str2 = (String) C99364kY.A00.A00(48);
        NotificationScope notificationScopeA002 = accountSession.getSessionedNotificationCenterCallbackManager().A00(new C28291DTl(str2, this, 4), str2);
        ((MailboxFutureImpl) this.A01).setNotification(str2, notificationScopeA002);
        MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOOOOOOZ(0, accountSession, this.A06, this.A03, this.A04, this.A05, this.A02, notificationScopeA002, this.A07);
    }
}
