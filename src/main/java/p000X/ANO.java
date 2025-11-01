package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANO implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final InterfaceC22049Ael A01;
    public final C166527qP A02;

    @NeverInline
    public ANO(InterfaceC22049Ael interfaceC22049Ael) {
        C24750yX.A0G(interfaceC22049Ael, 1);
        this.A01 = interfaceC22049Ael;
        this.A00 = EnumC149266xR.A0e;
        this.A02 = new C166527qP(new C0DF(interfaceC22049Ael));
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C24750yX.A0J(c1gb, interfaceC21908AcS);
        if (this.A02.BZY(interfaceC21908AcS, i)) {
            boolean z = AbstractC165607oQ.A0w(interfaceC21908AcS).A0F;
            InterfaceC22220Ahx interfaceC22220AhxAzj = this.A01.Azj(interfaceC21908AcS);
            if (interfaceC22220AhxAzj != null) {
                C9L9 c9l9 = new C9L9();
                c9l9.A03 = z;
                c9l9.A00 = c1gb;
                c9l9.A01 = interfaceC22220AhxAzj;
                c9l9.A02 = interfaceC21908AcS;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c9l9;
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
