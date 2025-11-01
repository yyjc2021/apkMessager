package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.HVa */
/* loaded from: classes8.dex */
public final class C36483HVa implements InterfaceC17500kW {

    /* renamed from: $t */
    public final int f2130$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C36483HVa(int i, Object obj, Object obj2, Object obj3) {
        this.f2130$t = i;
        this.A01 = obj3;
        this.A00 = obj2;
        this.A02 = obj;
    }

    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        Object objA00;
        InterfaceC17500kW interfaceC17500kW;
        C43260Kbp c43260Kbp;
        Object obj;
        Object obj2;
        int i;
        switch (this.f2130$t) {
            case 0:
                InterfaceC17500kW[] interfaceC17500kWArr = (InterfaceC17500kW[]) this.A01;
                objA00 = C0BF.A00(interfaceC09350Kg, new C43228KbF(interfaceC17500kWArr, 5), new C43339Kdg((C2JG) this.A02, (Map) this.A00, (InterfaceC09350Kg) null), interfaceC17470kT, interfaceC17500kWArr);
                break;
            case 1:
                interfaceC17500kW = (InterfaceC17500kW) this.A01;
                c43260Kbp = new C43260Kbp(1, this.A00, this.A02, interfaceC17470kT);
                objA00 = interfaceC17500kW.collect(c43260Kbp, interfaceC09350Kg);
                break;
            case 2:
                interfaceC17500kW = (InterfaceC17500kW) this.A02;
                obj = this.A01;
                obj2 = this.A00;
                i = 3;
                c43260Kbp = new C43260Kbp(i, obj2, interfaceC17470kT, obj);
                objA00 = interfaceC17500kW.collect(c43260Kbp, interfaceC09350Kg);
                break;
            case 3:
                interfaceC17500kW = (InterfaceC17500kW) this.A02;
                obj = this.A01;
                obj2 = this.A00;
                i = 4;
                c43260Kbp = new C43260Kbp(i, obj2, interfaceC17470kT, obj);
                objA00 = interfaceC17500kW.collect(c43260Kbp, interfaceC09350Kg);
                break;
            default:
                interfaceC17500kW = (InterfaceC17500kW) this.A02;
                obj = this.A01;
                obj2 = this.A00;
                i = 5;
                c43260Kbp = new C43260Kbp(i, obj2, interfaceC17470kT, obj);
                objA00 = interfaceC17500kW.collect(c43260Kbp, interfaceC09350Kg);
                break;
        }
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }
}
