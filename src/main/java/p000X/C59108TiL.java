package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;

/* renamed from: X.TiL, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59108TiL implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ C1070751e A05;
    public final /* synthetic */ C37781kC A06;
    public final /* synthetic */ Number A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ Number A0A;
    public final /* synthetic */ Number A0B;
    public final /* synthetic */ Number A0C;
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

    public C59108TiL(C1070751e c1070751e, C37781kC c37781kC, Number number, Number number2, Number number3, Number number4, Number number5, Number number6, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i, int i2, int i3, long j, long j2) {
        this.A06 = c37781kC;
        this.A00 = i;
        this.A05 = c1070751e;
        this.A02 = i2;
        this.A01 = i3;
        this.A03 = j;
        this.A04 = j2;
        this.A0O = str;
        this.A0N = str2;
        this.A0M = str3;
        this.A0C = number;
        this.A0D = str4;
        this.A0E = str5;
        this.A0P = str6;
        this.A0L = str7;
        this.A09 = number2;
        this.A08 = number3;
        this.A0I = str8;
        this.A0J = str9;
        this.A0A = number4;
        this.A0B = number5;
        this.A0F = str10;
        this.A0K = str11;
        this.A0H = str12;
        this.A0G = str13;
        this.A07 = number6;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A05;
        TD2 td2 = new TD2();
        C56230Rye c56230RyeA00 = C56230Rye.A00(this, 18);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, td2, 0, 1, "MCAMailboxTam", "TamClientXmaReplyWithText", c56230RyeA00);
    }
}
