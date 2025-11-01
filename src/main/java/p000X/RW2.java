package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RW2 implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logCompleteEvent$1";
    public final /* synthetic */ C50993OiD A00;
    public final /* synthetic */ QXJ A01;
    public final /* synthetic */ C6JQ A02;
    public final /* synthetic */ C6JP A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ List A06;
    public final /* synthetic */ boolean A07;

    public RW2(C50993OiD c50993OiD, QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, List list, boolean z) {
        this.A06 = list;
        this.A00 = c50993OiD;
        this.A03 = c6jp;
        this.A02 = c6jq;
        this.A01 = qxj;
        this.A04 = num;
        this.A07 = z;
        this.A05 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA03 = C50994OiE.A01.A03(this.A06);
        InterfaceC56021RuR interfaceC56021RuR = this.A00.A02;
        C6JP c6jp = this.A03;
        interfaceC56021RuR.BfR(this.A01, c6jp, this.A04, strA03, this.A05, this.A07);
    }
}
