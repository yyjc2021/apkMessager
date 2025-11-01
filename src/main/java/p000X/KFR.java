package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class KFR implements InterfaceC44323Kui {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C4Hb A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    @NeverInline
    public KFR(C4Hb c4Hb, String str, String str2, String str3, long j) {
        this.A01 = c4Hb;
        this.A00 = j;
        this.A02 = str;
        this.A03 = str2;
        this.A04 = str3;
    }

    @Override // p000X.InterfaceC44323Kui
    public void DHO(J6W j6w) {
        if (j6w != null) {
            C4Hb c4Hb = this.A01;
            String str = j6w.A09;
            if (str == null || C24750yX.areEqual(((C46J) c4Hb).A09, str)) {
                j6w.A09 = ((C46J) c4Hb).A09;
                j6w.A00 = this.A00;
                j6w.A06 = this.A02;
                j6w.A07 = this.A03;
                j6w.A08 = this.A04;
            }
        }
    }
}
