package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import java.util.List;

/* renamed from: X.TiP, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59112TiP implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ InterfaceC113135Si A05;
    public final /* synthetic */ InterfaceC114275Yq A06;
    public final /* synthetic */ C1070751e A07;
    public final /* synthetic */ C37781kC A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ Number A0A;
    public final /* synthetic */ Number A0B;
    public final /* synthetic */ Number A0C;
    public final /* synthetic */ Number A0D;
    public final /* synthetic */ Number A0E;
    public final /* synthetic */ Number A0F;
    public final /* synthetic */ Number A0G;
    public final /* synthetic */ Number A0H;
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
    public final /* synthetic */ String A0S;
    public final /* synthetic */ String A0T;
    public final /* synthetic */ String A0U;
    public final /* synthetic */ String A0V;
    public final /* synthetic */ String A0W;
    public final /* synthetic */ String A0X;
    public final /* synthetic */ String A0Y;
    public final /* synthetic */ String A0Z;
    public final /* synthetic */ String A0a;
    public final /* synthetic */ String A0b;
    public final /* synthetic */ String A0c;
    public final /* synthetic */ String A0d;
    public final /* synthetic */ String A0e;
    public final /* synthetic */ String A0f;
    public final /* synthetic */ String A0g;
    public final /* synthetic */ String A0h;
    public final /* synthetic */ List A0i;

    public C59112TiP(InterfaceC113135Si interfaceC113135Si, InterfaceC114275Yq interfaceC114275Yq, C1070751e c1070751e, C37781kC c37781kC, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, Number number7, Number number8, Number number9, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, List list, int i, int i2, int i3, int i4, long j) {
        this.A08 = c37781kC;
        this.A01 = i;
        this.A07 = c1070751e;
        this.A03 = i2;
        this.A02 = i3;
        this.A00 = i4;
        this.A04 = j;
        this.A0f = str;
        this.A0e = str2;
        this.A0H = number;
        this.A0R = str3;
        this.A0S = str4;
        this.A0M = str5;
        this.A0L = str6;
        this.A0J = str7;
        this.A0K = str8;
        this.A0Q = str9;
        this.A0P = str10;
        this.A0N = str11;
        this.A0O = str12;
        this.A0g = str13;
        this.A0X = str14;
        this.A0W = str15;
        this.A0h = str16;
        this.A0d = str17;
        this.A0D = number2;
        this.A0C = number3;
        this.A0T = str18;
        this.A0a = str19;
        this.A0b = str20;
        this.A0E = number4;
        this.A0F = number5;
        this.A0U = str21;
        this.A0V = str22;
        this.A09 = number6;
        this.A0A = number7;
        this.A0Y = str23;
        this.A0c = str24;
        this.A0Z = str25;
        this.A0G = number8;
        this.A06 = interfaceC114275Yq;
        this.A0B = number9;
        this.A0I = str26;
        this.A0i = list;
        this.A05 = interfaceC113135Si;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A01);
        C1070751e c1070751e = this.A07;
        TD3 td3 = new TD3();
        C56230Rye c56230RyeA00 = C56230Rye.A00(this, 20);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, td3, 0, 1, "MCAMailboxTam", "TamClientXmaSendStandalone", c56230RyeA00);
    }
}
