package p000X;

import com.facebook.core.mca.MailboxCoreJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* loaded from: classes7.dex */
public final class Gy4 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C2S9 A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ Boolean A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ Number A0A;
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
    public final /* synthetic */ String A0N;
    public final /* synthetic */ String A0O;
    public final /* synthetic */ String A0P;
    public final /* synthetic */ String A0Q;
    public final /* synthetic */ String A0R;
    public final /* synthetic */ List A0S;

    public Gy4(C2S9 c2s9, MailboxFutureImpl mailboxFutureImpl, Boolean bool, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, List list, int i, long j) {
        this.A02 = c2s9;
        this.A03 = mailboxFutureImpl;
        this.A00 = i;
        this.A01 = j;
        this.A0Q = str;
        this.A0J = str2;
        this.A0O = str3;
        this.A0A = number;
        this.A0P = str4;
        this.A0K = str5;
        this.A0F = str6;
        this.A0E = str7;
        this.A0D = str8;
        this.A0G = str9;
        this.A0N = str10;
        this.A0M = str11;
        this.A08 = number2;
        this.A07 = number3;
        this.A0C = str12;
        this.A0B = str13;
        this.A0R = str14;
        this.A06 = number4;
        this.A05 = number5;
        this.A09 = number6;
        this.A0I = str15;
        this.A0H = str16;
        this.A04 = bool;
        this.A0L = str17;
        this.A0S = list;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(C2S9.A00, 44);
        NotificationScope notificationScopeA00 = C35687Gyl.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 3);
        this.A03.setNotification(strA1G, notificationScopeA00);
        MailboxCoreJNI.dispatchVIJOOOOOOOOOOOOOOOOOOOOOOOOOOOOO(12, this.A00, this.A01, mailbox, this.A0Q, this.A0J, this.A0O, this.A0A, this.A0P, this.A0K, this.A0F, this.A0E, this.A0D, this.A0G, this.A0N, this.A0M, this.A08, this.A07, this.A0C, this.A0B, this.A0R, this.A06, this.A05, this.A09, null, this.A0I, null, this.A0H, this.A04, this.A0L, this.A0S, notificationScopeA00);
    }
}
