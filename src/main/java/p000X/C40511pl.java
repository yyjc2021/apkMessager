package p000X;

import com.facebook.advancedcryptotransport.mca.MailboxAdvancedCryptoTransportJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.SlimMailbox;
import com.facebook.msys.util.NotificationScope;
import java.util.List;
import java.util.Map;

/* renamed from: X.1pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40511pl implements MailboxCallback {
    public final /* synthetic */ C1XD A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ Number A02;
    public final /* synthetic */ Number A03;
    public final /* synthetic */ Number A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09 = "256002347743983";
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;
    public final /* synthetic */ String A0F;
    public final /* synthetic */ String A0G;
    public final /* synthetic */ String A0H;
    public final /* synthetic */ String A0I;
    public final /* synthetic */ String A0J;
    public final /* synthetic */ String A0K;
    public final /* synthetic */ String A0L;
    public final /* synthetic */ String A0M;
    public final /* synthetic */ List A0N;
    public final /* synthetic */ boolean A0O;
    public final /* synthetic */ boolean A0P;
    public final /* synthetic */ boolean A0Q;
    public final /* synthetic */ boolean A0R;
    public final /* synthetic */ boolean A0S;
    public final /* synthetic */ boolean A0T;
    public final /* synthetic */ boolean A0U;
    public final /* synthetic */ boolean A0V;
    public final /* synthetic */ boolean A0W;
    public final /* synthetic */ boolean A0X;

    public C40511pl(C1XD c1xd, MailboxFutureImpl mailboxFutureImpl, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, List list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.A00 = c1xd;
        this.A01 = mailboxFutureImpl;
        this.A0N = list;
        this.A06 = number;
        this.A0M = str;
        this.A0I = str2;
        this.A0D = str3;
        this.A0F = str4;
        this.A0C = str5;
        this.A0K = str6;
        this.A0G = str7;
        this.A0H = str8;
        this.A04 = number2;
        this.A08 = str9;
        this.A0E = str10;
        this.A0J = str11;
        this.A0B = str12;
        this.A0A = str13;
        this.A02 = number3;
        this.A0L = str14;
        this.A03 = number4;
        this.A07 = number5;
        this.A05 = number6;
        this.A0T = z;
        this.A0P = z2;
        this.A0O = z3;
        this.A0Q = z4;
        this.A0R = z5;
        this.A0S = z6;
        this.A0W = z7;
        this.A0U = z8;
        this.A0X = z9;
        this.A0V = z10;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        SlimMailbox slimMailbox = (SlimMailbox) obj;
        String str = (String) C1XD.A00.A00(11);
        NotificationScope notificationScopeA01 = slimMailbox.getSessionedNotificationCenterCallbackManager().A01(new InterfaceC90064Id() { // from class: X.1s2
            @Override // p000X.InterfaceC90064Id
            public void CQS(Map map) {
                if (map == null) {
                    C06D.A02(map);
                    throw C0RU.createAndThrow();
                }
                this.A00.A01.setResult(new MailboxNullable(map.get(C1XD.A00.A00(0))));
            }
        }, str, 1);
        this.A01.setNotification(str, notificationScopeA01);
        MailboxAdvancedCryptoTransportJNI.dispatchVOOOOOOOOOOOOOOOOOOOOOOOOOOOOZZZZZZZZZZZZZZ(1, slimMailbox, notificationScopeA01, this.A0N, "256002347743983", this.A06, this.A0M, this.A0I, this.A0D, this.A0F, this.A0C, this.A0K, this.A0G, this.A0H, this.A04, this.A08, null, this.A0E, this.A0J, null, this.A0B, this.A0A, this.A02, this.A0L, this.A03, null, this.A07, null, this.A05, this.A0T, this.A0P, this.A0O, true, false, false, this.A0Q, this.A0R, this.A0S, this.A0W, this.A0U, false, this.A0X, this.A0V);
    }
}
