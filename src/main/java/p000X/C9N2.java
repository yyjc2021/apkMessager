package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9N2 */
/* loaded from: classes5.dex */
public final class C9N2 extends C1H4 {
    public final Function0 A00;
    public final Function0 A01;
    public final int A02;
    public final C29X A03;

    public C9N2(C29X c29x, Function0 function0, Function0 function02, int i) {
        this.A03 = c29x;
        this.A00 = function0;
        this.A01 = function02;
        this.A02 = i;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C187458rp(this, 15));
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, new C187458rp(this, 16));
        C2GG c2ggA05 = C2GF.A05(c479229a.A06);
        C29X c29x = this.A03;
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c2ggA05, c29x.A00(AbstractC165627oS.A0Y(AbstractC165637oT.A0V(C0RG.A1G, function1A01, 2), C0RG.A0Y, function1A012)));
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A2L(AbstractC480029j.A08(c479229a, 2132035579));
        c2ggA05.A2P(this.A02);
        AbstractC165617oR.A16(c2ggA05, EnumC34131dQ.A7n, c45761zkA0O);
        return AbstractC165617oR.A0C(c2ggA05);
    }
}
