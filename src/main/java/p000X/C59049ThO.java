package p000X;

import com.facebook.messengerencryptedbackups.mca.MailboxMessengerEncryptedBackupsJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* renamed from: X.ThO, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59049ThO implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C56581SIv A01;
    public final /* synthetic */ MailboxFutureImpl A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ List A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public C59049ThO(C56581SIv c56581SIv, MailboxFutureImpl mailboxFutureImpl, List list, List list2, int i, boolean z, boolean z2) {
        this.A01 = c56581SIv;
        this.A02 = mailboxFutureImpl;
        this.A00 = i;
        this.A04 = list;
        this.A03 = list2;
        this.A06 = z;
        this.A05 = z2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C56581SIv.A00, 3);
        NotificationScope notificationScopeA01 = C56233Ryh.A01((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 27, AbstractC56224RyX.A05());
        this.A02.setNotification(strA1G, notificationScopeA01);
        MailboxMessengerEncryptedBackupsJNI.dispatchVIOOOOZZ(6, this.A00, accountSession, this.A04, this.A03, notificationScopeA01, this.A06, this.A05);
    }
}
