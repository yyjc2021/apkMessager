package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;

/* renamed from: X.TiO, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59111TiO implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ int A03;
    public final /* synthetic */ int A04;
    public final /* synthetic */ long A05;
    public final /* synthetic */ long A06;
    public final /* synthetic */ InterfaceC113135Si A07;
    public final /* synthetic */ C1070751e A08;
    public final /* synthetic */ C37781kC A09;
    public final /* synthetic */ Number A0A;
    public final /* synthetic */ Number A0B;
    public final /* synthetic */ Number A0C;
    public final /* synthetic */ Number A0D;
    public final /* synthetic */ Number A0E;
    public final /* synthetic */ Number A0F;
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
    public final /* synthetic */ String A0S;
    public final /* synthetic */ String A0T;
    public final /* synthetic */ String A0U;
    public final /* synthetic */ String A0V;
    public final /* synthetic */ String A0W;
    public final /* synthetic */ String A0X;

    public C59111TiO(InterfaceC113135Si interfaceC113135Si, C1070751e c1070751e, C37781kC c37781kC, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, int i, int i2, int i3, int i4, int i5, long j, long j2) {
        this.A09 = c37781kC;
        this.A00 = i;
        this.A08 = c1070751e;
        this.A04 = i2;
        this.A03 = i3;
        this.A01 = i4;
        this.A02 = i5;
        this.A05 = j;
        this.A06 = j2;
        this.A0U = str;
        this.A0T = str2;
        this.A0D = number;
        this.A0G = str3;
        this.A0H = str4;
        this.A0V = str5;
        this.A0S = str6;
        this.A0C = number2;
        this.A0B = number3;
        this.A0W = str7;
        this.A0X = str8;
        this.A0E = number4;
        this.A0F = number5;
        this.A0R = str9;
        this.A0O = str10;
        this.A0N = str11;
        this.A0M = str12;
        this.A0Q = str13;
        this.A0P = str14;
        this.A07 = interfaceC113135Si;
        this.A0I = str15;
        this.A0L = str16;
        this.A0K = str17;
        this.A0J = str18;
        this.A0A = number6;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A08;
        TDK tdk = new TDK();
        C56230Rye c56230RyeA00 = C56230Rye.A00(this, 21);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, tdk, 0, 1, "MCAMailboxTam", "TamClientXmaReplyWithSticker", c56230RyeA00);
    }
}
