package p000X;

import com.facebook.memcontext.mca.MailboxMEMContextJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* renamed from: X.2dt */
/* loaded from: classes2.dex */
public final class C55482dt implements MailboxCallback {
    public final /* synthetic */ C55462dr A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;
    public final /* synthetic */ String A0F;
    public final /* synthetic */ List A0H;
    public final /* synthetic */ boolean A0I;
    public final /* synthetic */ boolean A0J;
    public final /* synthetic */ boolean A0K;
    public final /* synthetic */ boolean A0L;
    public final /* synthetic */ boolean A0M;
    public final /* synthetic */ boolean A0N;
    public final /* synthetic */ String A0G = "256002347743983";
    public final /* synthetic */ String A09 = "256002347743983";

    public C55482dt(C55462dr c55462dr, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, Number number4, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.A00 = c55462dr;
        this.A01 = mailboxFutureImpl;
        this.A0H = list;
        this.A04 = number;
        this.A0F = str;
        this.A0D = str2;
        this.A08 = str3;
        this.A0A = str4;
        this.A07 = str5;
        this.A0E = str6;
        this.A0B = str7;
        this.A0C = str8;
        this.A03 = number2;
        this.A06 = str9;
        this.A02 = number3;
        this.A05 = number4;
        this.A0L = z;
        this.A0J = z2;
        this.A0I = z3;
        this.A0K = z4;
        this.A0M = z5;
        this.A0N = z6;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        String str = (String) C55462dr.A00.A00(1);
        NotificationScope notificationScopeA01 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A01(new C62482sI(str, this, 1), str, 1);
        this.A01.setNotification(str, notificationScopeA01);
        MailboxMEMContextJNI.dispatchVOOOOOOOOOOOOOOOOOOOOOOOOZZZZZZZZZZZZZ(2, accountSession, notificationScopeA01, this.A0H, "256002347743983", "256002347743983", this.A04, this.A0F, this.A0D, this.A08, this.A0A, this.A07, this.A0E, this.A0B, this.A0C, this.A03, this.A06, null, null, null, null, this.A02, null, this.A05, null, this.A0L, this.A0J, this.A0I, true, false, false, false, this.A0K, false, this.A0M, false, false, this.A0N);
    }
}
