package p000X;

import com.fbpay.w3c.CardDetails;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kec */
/* loaded from: classes8.dex */
public final class C43390Kec extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2554$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43390Kec(int i, Object obj, Object obj2, Object obj3, boolean z, boolean z2) {
        super(0);
        this.f2554$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = z;
        this.A04 = z2;
        this.A00 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C38542IPj c38542IPj;
        int i;
        switch (this.f2554$t) {
            case 0:
                C2H4 c2h4 = (C2H4) this.A01;
                C29Y c29y = C29X.A02;
                C29X c29xA00 = C61682qx.A00(null, C0RG.A04, 1, AbstractC165627oS.A0G());
                ILI ili = (ILI) this.A02;
                boolean z = this.A03;
                boolean z2 = this.A04;
                Function0 function0 = (Function0) this.A00;
                C41681s6 c41681s6 = c2h4.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                NG9 ng9 = ili.A01;
                c2h4A0V.A00(new C38517IOk(ng9, (CardDetails) ili.A02.get(0), false));
                if (!z) {
                    C24750yX.A0G(ng9, 1);
                    C38398IJv c38398IJv = new C38398IJv();
                    c38398IJv.A00 = ng9;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V.A00(c38398IJv);
                    C18O.A1L(ng9, 1, function0);
                    ILJ ilj = new ILJ();
                    ilj.A00 = ng9;
                    ilj.A02 = z2;
                    ilj.A01 = function0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c2h4A0V.A00(ilj);
                }
                return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
            case 1:
                if (this.A04 && (i = (c38542IPj = (C38542IPj) this.A02).A00) >= 0 && i < c38542IPj.A04.size()) {
                    boolean z3 = this.A03;
                    C120855mo c120855mo = (C120855mo) this.A01;
                    if (z3) {
                        c120855mo.A02(C0RG.A0C, i, 0);
                    } else {
                        c120855mo.A01(i, 0);
                    }
                    AbstractC22352AkD.A1T(this.A00);
                }
                return AbstractC165627oS.A0S(45);
            default:
                if (!this.A03) {
                    return null;
                }
                InterfaceC44260Kth interfaceC44260Kth = (InterfaceC44260Kth) this.A00;
                if (((KAA) interfaceC44260Kth).A00 == 0 || this.A04) {
                    return null;
                }
                interfaceC44260Kth.requestPermission();
                ((IPA) this.A02).A02.A08(new C39548Iqp(KNN.A00));
                AbstractC22352AkD.A1T(this.A01);
                return null;
        }
    }
}
