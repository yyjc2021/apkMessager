package p000X;

import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IXE extends C48Z {
    public final /* synthetic */ int A00;
    public final /* synthetic */ BTS A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ AnonymousClass476 A03;
    public final /* synthetic */ C873844v A04;
    public final /* synthetic */ J52 A05;
    public final /* synthetic */ C37521HsG A06;
    public final /* synthetic */ JXF A07;
    public final /* synthetic */ Function0 A08;
    public final /* synthetic */ C08R A09;

    public IXE(BTS bts, C41681s6 c41681s6, AnonymousClass476 anonymousClass476, C873844v c873844v, J52 j52, C37521HsG c37521HsG, JXF jxf, Function0 function0, C08R c08r, int i) {
        this.A02 = c41681s6;
        this.A04 = c873844v;
        this.A01 = bts;
        this.A05 = j52;
        this.A07 = jxf;
        this.A06 = c37521HsG;
        this.A03 = anonymousClass476;
        this.A08 = function0;
        this.A09 = c08r;
        this.A00 = i;
    }

    @Override // p000X.C48Z
    public void A01(long j) {
        C41681s6 c41681s6 = this.A02;
        C873844v c873844v = this.A04;
        BTS bts = this.A01;
        J52 j52 = this.A05;
        JXF jxf = this.A07;
        JDC.A00(bts, c41681s6, this.A03, c873844v, j52, this.A06, jxf, this.A08, this.A09, this.A00 + 1);
    }
}
