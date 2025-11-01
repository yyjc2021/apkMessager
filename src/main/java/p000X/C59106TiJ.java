package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;

/* renamed from: X.TiJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59106TiJ implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ InterfaceC113135Si A04;
    public final /* synthetic */ InterfaceC114275Yq A05;
    public final /* synthetic */ C1070751e A06;
    public final /* synthetic */ C37781kC A07;
    public final /* synthetic */ Number A08;
    public final /* synthetic */ Number A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;
    public final /* synthetic */ String A0F;
    public final /* synthetic */ String A0G;
    public final /* synthetic */ String A0H;

    public C59106TiJ(InterfaceC113135Si interfaceC113135Si, InterfaceC114275Yq interfaceC114275Yq, C1070751e c1070751e, C37781kC c37781kC, Number number, Number number2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, int i3, long j) {
        this.A07 = c37781kC;
        this.A00 = i;
        this.A06 = c1070751e;
        this.A02 = i2;
        this.A01 = i3;
        this.A03 = j;
        this.A0G = str;
        this.A04 = interfaceC113135Si;
        this.A05 = interfaceC114275Yq;
        this.A0F = str2;
        this.A0A = str3;
        this.A0H = str4;
        this.A0E = str5;
        this.A0B = str6;
        this.A0C = str7;
        this.A08 = number;
        this.A09 = number2;
        this.A0D = str8;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A00);
        C1070751e c1070751e = this.A06;
        TD4 td4 = new TD4();
        C56230Rye c56230RyeA00 = C56230Rye.A00(this, 19);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, td4, 0, 1, "MCAMailboxTam", "TamClientXmaShareWithText", c56230RyeA00);
    }
}
