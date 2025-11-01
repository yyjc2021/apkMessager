package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANS implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final C149316xW A01;
    public final C206649r4 A02;
    public final InterfaceC22189AhI A03;

    @NeverInline
    public ANS(C206649r4 c206649r4, InterfaceC22189AhI interfaceC22189AhI) {
        C18P.A1I(interfaceC22189AhI, c206649r4);
        this.A03 = interfaceC22189AhI;
        this.A02 = c206649r4;
        this.A00 = EnumC149266xR.A0S;
        this.A01 = new C149316xW();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // p000X.InterfaceC165467o1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        EnumC142686lr enumC142686lr;
        int iA04 = AbstractC93754aD.A04(c44101wk, c1gb, 0);
        C24750yX.A0G(interfaceC21908AcS, 3);
        if (this.A01.BZY(interfaceC21908AcS, i)) {
            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
            InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
            if (interfaceC164647mX instanceof C5WZ) {
                boolean z = interfaceC164647mX != null;
                C142676lq c142676lq = (C142676lq) c131016Ek.A01.A01.A00(C142676lq.A01);
                if (c142676lq != null && (enumC142686lr = c142676lq.A00) != null) {
                    C26u c26uA00 = C26D.A00(c44101wk);
                    c26uA00.A2P(c1gb);
                    C9PD c9pd = new C9PD();
                    C9JL c9jl = new C9JL(c9pd, c44101wk, 0, 0);
                    String[] strArr = {"isPhotoMessage", "mediaBlurState", "mediaBlurTouchHandler", "overlayFactory"};
                    c9jl.A03 = strArr;
                    BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                    c9jl.A02 = bitSetA1D;
                    c9jl.A01 = c9pd;
                    c9jl.A00 = c44101wk;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c9pd.A04 = z;
                    bitSetA1D.set(0);
                    c9pd.A01 = interfaceC21908AcS;
                    c9pd.A02 = this.A02;
                    bitSetA1D.set(iA04);
                    c9pd.A03 = this.A03;
                    bitSetA1D.set(3);
                    c9pd.A00 = enumC142686lr;
                    bitSetA1D.set(1);
                    AbstractC88894Cm.A02(bitSetA1D, strArr);
                    c9jl.A0D();
                    return AbstractC165607oQ.A0X(c26uA00, c9jl.A01);
                }
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
