package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMp, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21435AMp implements InterfaceC22152Agc {
    public final AnonymousClass709 A00;
    public final InterfaceC22181AhA A01;
    public final InterfaceC22051Aen A02;
    public final InterfaceC22150Aga A03;

    @NeverInline
    public /* synthetic */ C21435AMp(InterfaceC22181AhA interfaceC22181AhA, InterfaceC22150Aga interfaceC22150Aga) {
        C169277vg c169277vg = new C169277vg();
        C24750yX.A0G(interfaceC22150Aga, 1);
        this.A03 = interfaceC22150Aga;
        this.A01 = interfaceC22181AhA;
        this.A02 = c169277vg;
        this.A00 = AnonymousClass709.A0E;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC93764aE.A13(c44101wk, c6ba, interfaceC21908AcS);
        C24750yX.A0G(list, 4);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        CharSequence charSequence = ((C142646ln) interfaceC164647mX).A01;
        InterfaceC22150Aga interfaceC22150Aga = this.A03;
        Context contextA00 = C41681s6.A00(c44101wk);
        int iArV = interfaceC22150Aga.ArV(contextA00);
        long jA08 = AbstractC165617oR.A08(c44101wk, this.A02.AzN(interfaceC164647mX));
        int iArU = interfaceC22150Aga.ArU(contextA00);
        Integer numValueOf = Integer.valueOf(this.A01.AX0(interfaceC21908AcS));
        C22394Aku c22394Aku = new C22394Aku(39, c44101wk, this, interfaceC21908AcS);
        long jA0B = AbstractC165627oS.A0B();
        C9M5 c9m5 = new C9M5();
        c9m5.A04 = charSequence;
        c9m5.A01 = iArV;
        c9m5.A03 = jA08;
        c9m5.A00 = iArU;
        c9m5.A02 = jA0B;
        c9m5.A05 = numValueOf;
        c9m5.A06 = c22394Aku;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9m5;
    }
}
