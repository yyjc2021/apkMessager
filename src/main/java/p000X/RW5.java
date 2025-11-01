package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class RW5 implements Runnable {
    public static final String __redex_internal_original_name = "GrootPlayerLogger$logVideoPlaybackFallback$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C50993OiD A01;
    public final /* synthetic */ C53860QhX A02;
    public final /* synthetic */ C6PD A03;
    public final /* synthetic */ C6PD A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ List A07;

    public RW5(C50993OiD c50993OiD, C53860QhX c53860QhX, C6PD c6pd, C6PD c6pd2, String str, String str2, List list, long j) {
        this.A01 = c50993OiD;
        this.A03 = c6pd;
        this.A04 = c6pd2;
        this.A00 = j;
        this.A06 = str;
        this.A07 = list;
        this.A05 = str2;
        this.A02 = c53860QhX;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC56021RuR interfaceC56021RuR = this.A01.A02;
        C6PD c6pd = this.A03;
        C6PD c6pd2 = this.A04;
        long j = this.A00;
        String str = this.A06;
        List list = this.A07;
        interfaceC56021RuR.Bhe(this.A02, c6pd, c6pd2, str, this.A05, list != null ? list.size() : -1, j);
    }
}
