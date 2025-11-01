package p000X;

import com.fbpay.ptt.impl.javacpp.ServerCertsVerifierImpl;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L84 implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f2649$t;

    public L84(int i) {
        this.f2649$t = i;
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        switch (this.f2649$t) {
            case 0:
                return new C45146LTa();
            case 1:
                C1288265b c1288265b = (C1288265b) AbstractC93754aD.A0l(49520);
                C1BN.A0A();
                if (c1288265b != null) {
                    c1288265b.A03 = C18N.A1X(C1CO.A03(), 72339605885880569L);
                }
                return c1288265b;
            case 2:
                M7C m7c = new M7C();
                m7c.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return m7c;
            case 3:
                return new ServerCertsVerifierImpl();
            default:
                return null;
        }
    }
}
