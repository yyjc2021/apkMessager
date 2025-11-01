package p000X;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.188, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass188 implements InterfaceC17500kW {

    /* renamed from: $t */
    public final int f74$t;
    public final Object A00;
    public final Object A01;

    public AnonymousClass188(Function2 function2, InterfaceC17500kW interfaceC17500kW, int i) {
        this.f74$t = i;
        if (i != 0) {
            this.A00 = interfaceC17500kW;
            this.A01 = function2;
        } else {
            this.A01 = interfaceC17500kW;
            this.A00 = function2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0002. Please report as an issue. */
    @Override // p000X.InterfaceC17500kW
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        InterfaceC17500kW interfaceC17500kW;
        InterfaceC17470kT anonymousClass180;
        Object objCollect;
        InterfaceC17500kW[] interfaceC17500kWArr;
        C0BD c0bd;
        Function3 c0bp;
        switch (this.f74$t) {
            case 0:
                C0BN c0bn = new C0BN();
                interfaceC17500kW = (InterfaceC17500kW) this.A01;
                anonymousClass180 = new AnonymousClass180(0, interfaceC17470kT, c0bn, this.A00);
                objCollect = interfaceC17500kW.collect(anonymousClass180, interfaceC09350Kg);
                break;
            case 1:
                interfaceC17500kW = (InterfaceC17500kW) this.A00;
                anonymousClass180 = new C271617z((Function2) this.A01, interfaceC17470kT, 3);
                objCollect = interfaceC17500kW.collect(anonymousClass180, interfaceC09350Kg);
                break;
            case 2:
                interfaceC17500kWArr = (InterfaceC17500kW[]) this.A00;
                c0bd = C0BD.A00;
                c0bp = new C0BP(null, (C08Q) this.A01);
                objCollect = C0BF.A00(interfaceC09350Kg, c0bd, c0bp, interfaceC17470kT, interfaceC17500kWArr);
                break;
            case 3:
                interfaceC17500kWArr = (InterfaceC17500kW[]) this.A00;
                c0bd = C0BD.A00;
                c0bp = new C0Y4(null, (C08R) this.A01);
                objCollect = C0BF.A00(interfaceC09350Kg, c0bd, c0bp, interfaceC17470kT, interfaceC17500kWArr);
                break;
            default:
                interfaceC17500kWArr = (InterfaceC17500kW[]) this.A00;
                c0bd = C0BD.A00;
                c0bp = new C0BQ(null, (C08S) this.A01);
                objCollect = C0BF.A00(interfaceC09350Kg, c0bd, c0bp, interfaceC17470kT, interfaceC17500kWArr);
                break;
        }
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }

    public AnonymousClass188(Object obj, Object obj2, int i) {
        this.f74$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }
}
