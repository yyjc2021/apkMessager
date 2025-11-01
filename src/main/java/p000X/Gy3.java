package p000X;

import com.facebook.broadcastflow.mca.MailboxBroadcastFlowJNI;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.util.NotificationScope;
import java.util.List;

/* loaded from: classes7.dex */
public final class Gy3 implements MailboxCallback {
    public final /* synthetic */ C52Y A00;
    public final /* synthetic */ MailboxFutureImpl A01;
    public final /* synthetic */ PrivacyContext A02;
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
    public final /* synthetic */ Number A0K;
    public final /* synthetic */ Number A0L;
    public final /* synthetic */ Number A0M;
    public final /* synthetic */ Number A0N;
    public final /* synthetic */ Number A0O;
    public final /* synthetic */ Number A0P;
    public final /* synthetic */ Number A0Q;
    public final /* synthetic */ List A0R;

    public Gy3(C52Y c52y, MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, Boolean bool13, Boolean bool14, Boolean bool15, Boolean bool16, Boolean bool17, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, List list) {
        this.A00 = c52y;
        this.A01 = mailboxFutureImpl;
        this.A0O = number;
        this.A0M = number2;
        this.A0L = number3;
        this.A09 = bool;
        this.A03 = bool2;
        this.A0H = bool3;
        this.A08 = bool4;
        this.A0E = bool5;
        this.A04 = bool6;
        this.A0J = bool7;
        this.A0N = number4;
        this.A0P = number5;
        this.A0I = bool8;
        this.A0R = list;
        this.A0G = bool9;
        this.A06 = bool10;
        this.A07 = bool11;
        this.A0C = bool12;
        this.A0A = bool13;
        this.A0B = bool14;
        this.A0F = bool15;
        this.A0D = bool16;
        this.A0Q = number6;
        this.A0K = number7;
        this.A05 = bool17;
        this.A02 = privacyContext;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        String strA1G = ECF.A1G(C52Y.A00, 1);
        NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new C35687Gyl(this, 2), strA1G, 1);
        this.A01.setNotification(strA1G, notificationScopeA01);
        MailboxBroadcastFlowJNI.dispatchVOOOOOOOOOOOOOOOOOOOOOOOOOOOO(0, mailbox, this.A0O, this.A0M, this.A0L, this.A09, this.A03, this.A0H, this.A08, this.A0E, this.A04, this.A0J, this.A0N, this.A0P, this.A0I, this.A0R, this.A0G, this.A06, this.A07, this.A0C, this.A0A, this.A0B, this.A0F, this.A0D, this.A0Q, this.A0K, this.A05, this.A02, notificationScopeA01);
    }
}
