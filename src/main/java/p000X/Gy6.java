package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.search.mca.MailboxSearchJNI;

/* loaded from: classes7.dex */
public final class Gy6 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1070751e A01;
    public final /* synthetic */ C1070651d A02;
    public final /* synthetic */ Boolean A03;
    public final /* synthetic */ Boolean A04;
    public final /* synthetic */ Boolean A05;
    public final /* synthetic */ Boolean A06;
    public final /* synthetic */ Boolean A07;
    public final /* synthetic */ Boolean A08;
    public final /* synthetic */ Boolean A09;
    public final /* synthetic */ Boolean A0A;
    public final /* synthetic */ Boolean A0B;
    public final /* synthetic */ Boolean A0C;
    public final /* synthetic */ Boolean A0D;
    public final /* synthetic */ Boolean A0E;
    public final /* synthetic */ Boolean A0F;
    public final /* synthetic */ Boolean A0G;
    public final /* synthetic */ Boolean A0H;
    public final /* synthetic */ Boolean A0I;
    public final /* synthetic */ Boolean A0J;
    public final /* synthetic */ Boolean A0K;
    public final /* synthetic */ Boolean A0L;
    public final /* synthetic */ Boolean A0M;
    public final /* synthetic */ Boolean A0N;
    public final /* synthetic */ Boolean A0O;
    public final /* synthetic */ Boolean A0P;
    public final /* synthetic */ Boolean A0Q;
    public final /* synthetic */ Boolean A0R;
    public final /* synthetic */ Boolean A0S;
    public final /* synthetic */ Boolean A0T;
    public final /* synthetic */ Number A0U;
    public final /* synthetic */ Number A0V;
    public final /* synthetic */ Object A0W;
    public final /* synthetic */ String A0X;

    public Gy6(C1070751e c1070751e, C1070651d c1070651d, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, Boolean bool15, Boolean bool16, Boolean bool17, Boolean bool18, Boolean bool19, Boolean bool20, Boolean bool21, Boolean bool22, Boolean bool23, Boolean bool24, Boolean bool25, Boolean bool26, Boolean bool27, Number number, Number number2, Object obj, String str, int i) {
        this.A02 = c1070651d;
        this.A00 = i;
        this.A01 = c1070751e;
        this.A0X = str;
        this.A0W = obj;
        this.A0V = number;
        this.A0U = number2;
        this.A09 = bool;
        this.A0F = bool2;
        this.A0J = bool3;
        this.A0H = bool4;
        this.A03 = bool5;
        this.A0L = bool6;
        this.A0G = bool7;
        this.A06 = bool8;
        this.A0M = bool9;
        this.A0N = bool10;
        this.A0C = bool11;
        this.A04 = bool12;
        this.A0S = bool13;
        this.A0B = bool14;
        this.A0A = bool15;
        this.A0K = bool16;
        this.A0D = bool17;
        this.A0E = bool18;
        this.A0T = bool19;
        this.A0O = bool20;
        this.A0Q = bool21;
        this.A07 = bool22;
        this.A08 = bool23;
        this.A0P = bool24;
        this.A0I = bool25;
        this.A0R = bool26;
        this.A05 = bool27;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        String strA1G = ECF.A1G(C1070651d.A00, 2);
        NotificationScope notificationScopeA00 = C35687Gyl.A00(mailbox.getSessionedNotificationCenterCallbackManager(), this, strA1G, 12);
        this.A01.setNotification(strA1G, notificationScopeA00);
        MailboxSearchJNI.dispatchVOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO(9, mailbox, this.A0X, this.A0W, this.A0V, "[]", this.A0U, this.A09, this.A0F, this.A0J, this.A0H, this.A03, this.A0L, this.A0G, this.A06, this.A0M, this.A0N, this.A0C, this.A04, this.A0S, this.A0B, this.A0A, this.A0K, this.A0D, this.A0E, this.A0T, this.A0O, this.A0Q, this.A07, this.A08, this.A0P, this.A0I, this.A0R, this.A05, notificationScopeA00);
    }
}
