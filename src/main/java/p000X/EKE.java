package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.SlimMailbox;
import com.facebook.msys.util.NotificationScope;
import com.facebook.orcaslim.mca.MailboxOrcaSlimJNI;
import java.util.List;

/* loaded from: classes7.dex */
public final class EKE implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ C1TG A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ List A06;
    public final /* synthetic */ List A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;
    public final /* synthetic */ boolean A0B;
    public final /* synthetic */ boolean A0C;
    public final /* synthetic */ boolean A0D;
    public final /* synthetic */ boolean A0E;
    public final /* synthetic */ boolean A0F;
    public final /* synthetic */ boolean A0G;
    public final /* synthetic */ boolean A0H;
    public final /* synthetic */ boolean A0I;
    public final /* synthetic */ boolean A0J;
    public final /* synthetic */ boolean A0K;
    public final /* synthetic */ boolean A0L;
    public final /* synthetic */ boolean A0M;

    public EKE(MailboxFutureImpl mailboxFutureImpl, C1TG c1tg, Number number, Number number2, String str, List list, List list2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.A02 = c1tg;
        this.A01 = mailboxFutureImpl;
        this.A00 = i;
        this.A05 = str;
        this.A07 = list;
        this.A06 = list2;
        this.A04 = number;
        this.A03 = number2;
        this.A0H = z;
        this.A0G = z2;
        this.A0A = z3;
        this.A0I = z4;
        this.A0B = z5;
        this.A0D = z6;
        this.A0M = z7;
        this.A0K = z8;
        this.A0F = z9;
        this.A0E = z10;
        this.A0C = z11;
        this.A0J = z12;
        this.A08 = z13;
        this.A0L = z14;
        this.A09 = z15;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        SlimMailbox slimMailbox = (SlimMailbox) obj;
        String strA1G = ECF.A1G(C1TG.A00, 2);
        NotificationScope notificationScopeA01 = slimMailbox.getSessionedNotificationCenterCallbackManager().A01(new C187408rj(this, 4), strA1G, 1);
        this.A01.setNotification(strA1G, notificationScopeA01);
        MailboxOrcaSlimJNI.dispatchVIOOOOOOOZZZZZZZZZZZZZZZZZZZZZ(1, this.A00, slimMailbox, this.A05, this.A07, this.A06, this.A04, this.A03, notificationScopeA01, this.A0H, this.A0G, this.A0A, false, this.A0I, this.A0B, this.A0D, this.A0M, this.A0K, this.A0F, this.A0E, false, this.A0C, false, false, false, this.A0J, false, this.A08, this.A0L, this.A09);
    }
}
