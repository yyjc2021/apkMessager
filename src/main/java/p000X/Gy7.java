package p000X;

import com.facebook.msys.cql.dataclasses.ReadOnlyMessageMetadataDataclassAdapter;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.util.NotificationScope;
import com.facebook.tam.mca.MailboxTamJNI;
import java.util.List;

/* loaded from: classes7.dex */
public final class Gy7 implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ InterfaceC113135Si A02;
    public final /* synthetic */ C1070751e A03;
    public final /* synthetic */ C37781kC A04;
    public final /* synthetic */ Number A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ List A0B;
    public final /* synthetic */ List A0C;
    public final /* synthetic */ List A0D;
    public final /* synthetic */ List A0E;
    public final /* synthetic */ List A0F;
    public final /* synthetic */ List A0G;
    public final /* synthetic */ List A0H;
    public final /* synthetic */ List A0I;
    public final /* synthetic */ List A0J;
    public final /* synthetic */ List A0K;
    public final /* synthetic */ List A0L;
    public final /* synthetic */ List A0M;
    public final /* synthetic */ List A0N;
    public final /* synthetic */ List A0O;
    public final /* synthetic */ List A0P;
    public final /* synthetic */ List A0Q;
    public final /* synthetic */ List A0R;
    public final /* synthetic */ List A0S;
    public final /* synthetic */ List A0T;
    public final /* synthetic */ List A0U;
    public final /* synthetic */ List A0V;
    public final /* synthetic */ List A0W;
    public final /* synthetic */ boolean A0X;

    public Gy7(InterfaceC113135Si interfaceC113135Si, C1070751e c1070751e, C37781kC c37781kC, Number number, Number number2, Number number3, String str, String str2, String str3, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, List list12, List list13, List list14, List list15, List list16, List list17, List list18, List list19, List list20, List list21, List list22, int i, long j, boolean z) {
        this.A04 = c37781kC;
        this.A00 = i;
        this.A03 = c1070751e;
        this.A01 = j;
        this.A0B = list;
        this.A0J = list2;
        this.A0G = list3;
        this.A0W = list4;
        this.A0T = list5;
        this.A0S = list6;
        this.A0U = list7;
        this.A0D = list8;
        this.A0E = list9;
        this.A0P = list10;
        this.A0V = list11;
        this.A0F = list12;
        this.A0H = list13;
        this.A0R = list14;
        this.A0C = list15;
        this.A0L = list16;
        this.A0K = list17;
        this.A0M = list18;
        this.A0O = list19;
        this.A0N = list20;
        this.A0Q = list21;
        this.A0I = list22;
        this.A08 = str;
        this.A0A = str2;
        this.A09 = str3;
        this.A06 = number;
        this.A05 = number2;
        this.A07 = number3;
        this.A02 = interfaceC113135Si;
        this.A0X = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox = (Mailbox) obj;
        AbstractC1070851f.A06(this.A00);
        String strA1G = ECF.A1G(C37781kC.A00, 0);
        NotificationScope notificationScopeA01 = mailbox.getSessionedNotificationCenterCallbackManager().A01(new ECO(strA1G, this, 45), strA1G, 1);
        this.A03.setNotification(strA1G, notificationScopeA01);
        MailboxTamJNI.dispatchVJOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOZ(1, this.A01, mailbox, null, this.A0B, this.A0J, this.A0G, this.A0W, this.A0T, this.A0S, this.A0U, this.A0D, this.A0E, this.A0P, this.A0V, this.A0F, this.A0H, this.A0R, this.A0C, this.A0L, this.A0K, this.A0M, this.A0O, this.A0N, this.A0Q, this.A0I, this.A08, this.A0A, this.A09, null, this.A06, this.A05, this.A07, ReadOnlyMessageMetadataDataclassAdapter.INSTANCE.toNullableRawObject(this.A02), notificationScopeA01, this.A0X);
    }
}
