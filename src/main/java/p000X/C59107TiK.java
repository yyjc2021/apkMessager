package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;

/* renamed from: X.TiK, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59107TiK implements MailboxCallback {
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
    public final /* synthetic */ Boolean A0A;
    public final /* synthetic */ Number A0B;
    public final /* synthetic */ Number A0C;
    public final /* synthetic */ Number A0D;
    public final /* synthetic */ String A0E;
    public final /* synthetic */ String A0F;
    public final /* synthetic */ String A0G;
    public final /* synthetic */ String A0H;
    public final /* synthetic */ String A0I;
    public final /* synthetic */ String A0J;
    public final /* synthetic */ String A0K;
    public final /* synthetic */ String A0L;

    public C59107TiK(InterfaceC113135Si interfaceC113135Si, C1070751e c1070751e, C37781kC c37781kC, Boolean bool, Number number, Number number2, Number number3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, int i3, int i4, int i5, long j, long j2) {
        this.A09 = c37781kC;
        this.A03 = i;
        this.A08 = c1070751e;
        this.A00 = i2;
        this.A04 = i3;
        this.A01 = i4;
        this.A02 = i5;
        this.A06 = j;
        this.A05 = j2;
        this.A0I = str;
        this.A0H = str2;
        this.A0B = number;
        this.A0F = str3;
        this.A0E = str4;
        this.A0K = str5;
        this.A0A = bool;
        this.A0J = str6;
        this.A0D = number2;
        this.A0G = str7;
        this.A0L = str8;
        this.A07 = interfaceC113135Si;
        this.A0C = number3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A03);
        C1070751e c1070751e = this.A08;
        TC1 tc1 = new TC1();
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 152);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, tc1, 0, 1, "MCAMailboxTam", "TamClientNoteGifReply", c56229RydA00);
    }
}
