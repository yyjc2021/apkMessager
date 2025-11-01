package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import com.facebook.search.mca.MailboxSearchJNI;
import java.util.List;

/* loaded from: classes7.dex */
public final class Gy2 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ PrivacyContext A02;
    public final /* synthetic */ C1070651d A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ List A0B;
    public final /* synthetic */ List A0C;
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
    public final /* synthetic */ boolean A0N;

    public Gy2(C1070751e c1070751e, PrivacyContext privacyContext, C1070651d c1070651d, Number number, Number number2, Number number3, Number number4, String str, String str2, String str3, List list, List list2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.A03 = c1070651d;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A08 = str;
        this.A0B = list;
        this.A0A = str2;
        this.A09 = str3;
        this.A06 = number;
        this.A05 = number2;
        this.A07 = number3;
        this.A04 = number4;
        this.A0C = list2;
        this.A02 = privacyContext;
        this.A0H = z;
        this.A0M = z2;
        this.A0J = z3;
        this.A0N = z4;
        this.A0K = z5;
        this.A0F = z6;
        this.A0L = z7;
        this.A0G = z8;
        this.A0E = z9;
        this.A0I = z10;
        this.A0D = z11;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        String strA1G = ECF.A1G(C1070651d.A00, 0);
        NotificationScope notificationScopeA00 = ECO.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 39);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxSearchJNI.dispatchVOOOOOOOOOOOOOZZZZZZZZZZZZZZZ(4, mailbox, this.A08, this.A0B, this.A0A, this.A09, this.A06, null, this.A05, this.A07, this.A04, this.A0C, this.A02, notificationScopeA00, this.A0H, this.A0M, this.A0J, this.A0N, this.A0K, false, false, this.A0F, this.A0L, this.A0G, this.A0E, false, false, this.A0I, this.A0D);
    }
}
