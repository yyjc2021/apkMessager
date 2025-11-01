package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;

/* renamed from: X.TiE, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59101TiE implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ long A04;
    public final /* synthetic */ InterfaceC113135Si A05;
    public final /* synthetic */ C1070751e A06;
    public final /* synthetic */ C37781kC A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;

    public C59101TiE(InterfaceC113135Si interfaceC113135Si, C1070751e c1070751e, C37781kC c37781kC, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, int i3, long j, long j2) {
        this.A07 = c37781kC;
        this.A01 = i;
        this.A06 = c1070751e;
        this.A00 = i2;
        this.A02 = i3;
        this.A04 = j;
        this.A03 = j2;
        this.A09 = str;
        this.A0E = str2;
        this.A0D = str3;
        this.A0C = str4;
        this.A0A = str5;
        this.A08 = str6;
        this.A0B = str7;
        this.A05 = interfaceC113135Si;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        AbstractC1070851f.A06(this.A01);
        C1070751e c1070751e = this.A06;
        TC2 tc2 = new TC2();
        C56229Ryd c56229RydA00 = C56229Ryd.A00(this, 151);
        L7B l7b = C37781kC.A00;
        MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, c1070751e, tc2, 0, 1, "MCAMailboxTam", "TamClientNoteStickerReply", c56229RydA00);
    }
}
