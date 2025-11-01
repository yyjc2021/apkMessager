package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RWI implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logPausedEvent$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ C50993OiD A04;
    public final /* synthetic */ QXJ A05;
    public final /* synthetic */ C6JQ A06;
    public final /* synthetic */ C6JP A07;
    public final /* synthetic */ Integer A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ List A0E;
    public final /* synthetic */ boolean A0F;

    public RWI(C50993OiD c50993OiD, QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, String str4, String str5, List list, int i, int i2, int i3, long j, boolean z) {
        this.A0E = list;
        this.A04 = c50993OiD;
        this.A07 = c6jp;
        this.A06 = c6jq;
        this.A05 = qxj;
        this.A01 = i;
        this.A08 = num;
        this.A03 = j;
        this.A0D = str;
        this.A0C = str2;
        this.A09 = str3;
        this.A0A = str4;
        this.A00 = i2;
        this.A02 = i3;
        this.A0F = z;
        this.A0B = str5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA03 = C50994OiE.A01.A03(this.A0E);
        InterfaceC56021RuR interfaceC56021RuR = this.A04.A02;
        C6JP c6jp = this.A07;
        C6JQ c6jq = this.A06;
        QXJ qxj = this.A05;
        int i = this.A01;
        Integer num = this.A08;
        long j = this.A03;
        interfaceC56021RuR.BgP(qxj, c6jq, c6jp, num, this.A0D, this.A0C, this.A09, this.A0A, strA03, this.A0B, i, this.A00, this.A02, j, this.A0F);
    }
}
