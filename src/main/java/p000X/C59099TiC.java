package p000X;

import com.facebook.encryptedbackups.mca.MailboxEncryptedBackupsJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import java.util.Map;

/* renamed from: X.TiC, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59099TiC implements MailboxCallback {
    public final /* synthetic */ C22C A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ Map A0A;
    public final /* synthetic */ Map A0B;
    public final /* synthetic */ Map A0C;
    public final /* synthetic */ byte[] A0D;

    public C59099TiC(C22C c22c, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, Number number4, String str, String str2, String str3, String str4, Map map, Map map2, Map map3, byte[] bArr) {
        this.A00 = c22c;
        this.A01 = mailboxFutureImpl;
        this.A08 = str;
        this.A07 = str2;
        this.A02 = number;
        this.A03 = number2;
        this.A0A = map;
        this.A0B = map2;
        this.A0D = bArr;
        this.A09 = str3;
        this.A06 = str4;
        this.A05 = number3;
        this.A04 = number4;
        this.A0C = map3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C22C.A00, 46);
        NotificationScope notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 36);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxEncryptedBackupsJNI.dispatchVOOOOOOOOOOOOOO(48, accountSession, this.A08, this.A07, this.A02, this.A03, this.A0A, this.A0B, this.A0D, this.A09, this.A06, this.A05, this.A04, this.A0C, notificationScopeA00);
    }
}
