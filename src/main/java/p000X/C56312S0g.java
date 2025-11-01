package p000X;

import android.net.Uri;
import com.facebook.memmediautils.mca.MailboxMEMMediaUtilsJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* renamed from: X.S0g, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56312S0g implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ Uri A03;
    public final /* synthetic */ C56579SIt A04;
    public final /* synthetic */ MailboxFutureImpl A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ List A09;
    public final /* synthetic */ byte[] A0A;
    public final /* synthetic */ byte[] A0B;
    public final /* synthetic */ byte[] A0C;
    public final /* synthetic */ byte[] A0D;

    public C56312S0g(Uri uri, C56579SIt c56579SIt, MailboxFutureImpl mailboxFutureImpl, Number number, String str, String str2, List list, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i, int i2, long j) {
        this.A04 = c56579SIt;
        this.A05 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = j;
        this.A0B = bArr;
        this.A0A = bArr2;
        this.A0D = bArr3;
        this.A07 = str;
        this.A0C = bArr4;
        this.A09 = list;
        this.A03 = uri;
        this.A08 = str2;
        this.A06 = number;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String strA1G = ECF.A1G(C56579SIt.A00, 4);
        NotificationScope notificationScopeA00 = C56243Rys.A00((C41651s1) accountSession.getNotificationCenterCallbackManager(), this, strA1G, 39);
        this.A05.setNotification(strA1G, notificationScopeA00);
        MailboxMEMMediaUtilsJNI.dispatchVIIJOOOOOOOOOOO(0, this.A00, this.A01, this.A02, accountSession, this.A0B, this.A0A, this.A0D, this.A07, this.A0C, this.A09, this.A03, this.A08, this.A06, notificationScopeA00);
    }
}
