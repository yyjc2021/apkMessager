package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KPg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42884KPg implements InterfaceC44565Kyl {
    public Function0 A00;
    public final InterfaceC17500kW A01;
    public final C0WC A02;

    public C42884KPg() {
        C0VW c0vwA10 = AbstractC22352AkD.A10(C18N.A0g());
        this.A02 = c0vwA10;
        this.A01 = AbstractC22352AkD.A0z(c0vwA10);
    }

    @Override // p000X.InterfaceC44565Kyl
    public void C2r(C0VV c0vv) {
        Function0 function0 = this.A00;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CLg(C0VV c0vv) {
        Object value;
        C24750yX.A0G(c0vv, 0);
        if (c0vv.A00.A07() == 8) {
            C0WC c0wc = this.A02;
            do {
                value = c0wc.getValue();
            } while (!c0wc.AH4(value, AbstractC22360AkL.A0l(value)));
        }
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CMu(C0A1 c0a1, List list) {
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CVm(C0VM c0vm, C0VV c0vv) {
    }
}
