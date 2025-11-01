package p000X;

import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANP implements InterfaceC165467o1 {
    public InterfaceC21901AcL A00;
    public InterfaceC22290AjA A01;
    public C7s2 A02;

    @NeverInline
    public ANP(InterfaceC22290AjA interfaceC22290AjA) {
        C24750yX.A0G(interfaceC22290AjA, 1);
        this.A01 = interfaceC22290AjA;
        this.A00 = EnumC149266xR.A14;
        this.A02 = new C7s2();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        AbstractC93764aE.A0j(0, c44101wk, c1gb, interfaceC21908AcS);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (!this.A02.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c44101wk);
        C195049Ib c195049IbA05 = C9PU.A05(c44101wk);
        c195049IbA05.A1O(2132344837);
        c195049IbA05.A1r(AnonymousClass277.LEFT);
        c195049IbA05.A00.A00 = ((AbstractC88894Cm) c195049IbA05).A02.A05(C01882._name_removed__res_0x7f190008);
        c195049IbA05.A02.set(0);
        Integer numValueOf = Integer.valueOf(this.A01.BIY(C41681s6.A00(c44101wk), interfaceC164647mX));
        C9PU c9pu = c195049IbA05.A00;
        c9pu.A02 = numValueOf;
        c9pu.A03 = 1;
        c9pu.A01 = 1;
        AbstractC88894Cm.A05(c195049IbA05.A02, c195049IbA05.A03, 1);
        c195049IbA05.A0D();
        anonymousClass273A00.A2P(c195049IbA05.A00);
        anonymousClass273A00.A2P(c1gb);
        return anonymousClass273A00.A00;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
