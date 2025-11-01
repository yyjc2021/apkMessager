package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.orca.mca.MailboxOrcaJNI;

/* renamed from: X.TiF */
/* loaded from: classes11.dex */
public final class C59102TiF implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ C37771kB A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ boolean A0C;
    public final /* synthetic */ boolean A0D;
    public final /* synthetic */ boolean A0E;
    public final /* synthetic */ boolean A0F;
    public final /* synthetic */ boolean A0G;

    public C59102TiF(C1070751e c1070751e, C37771kB c37771kB, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A02 = c37771kB;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A06 = number;
        this.A0B = str;
        this.A03 = number2;
        this.A09 = number3;
        this.A0A = str2;
        this.A08 = number4;
        this.A07 = number5;
        this.A05 = number6;
        this.A04 = number7;
        this.A0G = z;
        this.A0F = z2;
        this.A0D = z3;
        this.A0C = z4;
        this.A0E = z5;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        String strA1G = ECF.A1G(C37771kB.A00, 1);
        NotificationScope notificationScopeA01 = C56233Ryh.A01(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 28, 1);
        this.A01.setNotification(strA1G, notificationScopeA01);
        MailboxOrcaJNI.dispatchVOOOOOOOOOOOZZZZZ(2, mailbox, this.A06, this.A0B, this.A03, this.A09, this.A0A, this.A08, this.A07, this.A05, this.A04, notificationScopeA01, this.A0G, this.A0F, this.A0D, this.A0C, this.A0E);
    }
}
