package p000X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.advancedcryptotransportdiskmanager.mca.MailboxAdvancedCryptoTransportDiskManagerJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;

/* loaded from: classes6.dex */
public final class DTN implements MailboxCallback {

    /* renamed from: $t */
    public final int f1345$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final boolean A06;

    public DTN(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, boolean z) {
        this.f1345$t = i;
        this.A00 = obj;
        this.A05 = obj3;
        this.A03 = obj4;
        this.A01 = obj5;
        this.A04 = obj6;
        this.A06 = z;
        this.A02 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f1345$t == 0) {
            ((MailboxObservableImpl) this.A02).setResult(MailboxAdvancedCryptoTransportJNI.dispatchOOOOOOZ(26, obj, this.A05, this.A03, this.A01, this.A04, this.A06));
            return;
        }
        AccountSession accountSession = (AccountSession) obj;
        String str = (String) C99364kY.A00.A00(39);
        NotificationScope notificationScopeA01 = accountSession.getSessionedNotificationCenterCallbackManager().A01(new C28291DTl(str, this, 5), str, 1);
        ((MailboxFutureImpl) this.A01).setNotification(str, notificationScopeA01);
        MailboxAdvancedCryptoTransportDiskManagerJNI.dispatchVOOOOOOZ(1, accountSession, this.A03, this.A04, this.A05, this.A02, notificationScopeA01, this.A06);
    }
}
