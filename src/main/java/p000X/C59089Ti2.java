package p000X;

import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import java.util.List;
import java.util.Map;

/* renamed from: X.Ti2, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59089Ti2 implements MailboxCallback {
    public final /* synthetic */ C22C A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Boolean A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ List A05;
    public final /* synthetic */ List A06;
    public final /* synthetic */ Map A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;

    public C59089Ti2(C22C c22c, MailboxFutureImpl mailboxFutureImpl, Boolean bool, Number number, Number number2, List list, List list2, Map map, boolean z, boolean z2, boolean z3) {
        this.A00 = c22c;
        this.A01 = mailboxFutureImpl;
        this.A03 = number;
        this.A06 = list;
        this.A05 = list2;
        this.A07 = map;
        this.A04 = number2;
        this.A02 = bool;
        this.A09 = z;
        this.A08 = z2;
        this.A0A = z3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C22C.A00, 77);
        NotificationScope notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 34);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxEncryptedBackupsJNI.dispatchVOOOOOOOOZZZ(46, accountSession, this.A03, this.A06, this.A05, this.A07, this.A04, this.A02, notificationScopeA00, this.A09, this.A08, this.A0A);
    }
}
