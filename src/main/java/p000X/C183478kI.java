package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.orca.mca.MailboxOrcaJNI;

/* renamed from: X.8kI */
/* loaded from: classes5.dex */
public final class C183478kI implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ C1070751e A05;
    public final /* synthetic */ C37771kB A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ boolean A0B;
    public final /* synthetic */ boolean A0C;
    public final /* synthetic */ boolean A0D;
    public final /* synthetic */ boolean A0E;
    public final /* synthetic */ boolean A0F;
    public final /* synthetic */ boolean A0G;
    public final /* synthetic */ boolean A0H;
    public final /* synthetic */ boolean A0I;

    public C183478kI(C1070751e c1070751e, C37771kB c37771kB, Number number, Number number2, String str, String str2, int i, int i2, int i3, int i4, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.A06 = c37771kB;
        this.A03 = i;
        this.A05 = c1070751e;
        this.A02 = i2;
        this.A01 = i3;
        this.A00 = i4;
        this.A04 = j;
        this.A0A = str;
        this.A08 = number;
        this.A09 = str2;
        this.A07 = number2;
        this.A0B = z;
        this.A0H = z2;
        this.A0F = z3;
        this.A0I = z4;
        this.A0E = z5;
        this.A0D = z6;
        this.A0C = z7;
        this.A0G = z8;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AccountSession accountSession = (AccountSession) obj;
        AbstractC1070851f.A06(this.A03);
        String str = (String) C37771kB.A00.A00(3);
        NotificationScope notificationScopeA01 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A01(new C187808sb(str, this, 2), str, 1);
        this.A05.setNotification(str, notificationScopeA01);
        MailboxOrcaJNI.dispatchVIIIJOOOOOOOOZZZZZZZZZZZ(4, this.A02, this.A01, this.A00, this.A04, accountSession, this.A0A, this.A08, this.A09, null, null, this.A07, notificationScopeA01, this.A0B, this.A0H, this.A0F, this.A0I, false, false, this.A0E, this.A0D, false, this.A0C, this.A0G);
    }
}
