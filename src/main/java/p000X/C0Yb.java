package p000X;

import kotlin.jvm.functions.Function3;

/* renamed from: X.0Yb, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Yb implements InterfaceC17500kW {
    public final /* synthetic */ Object A00;
    public final /* synthetic */ Function3 A01;
    public final /* synthetic */ InterfaceC17500kW A02;

    public C0Yb(Object obj, Function3 function3, InterfaceC17500kW interfaceC17500kW) {
        this.A00 = obj;
        this.A02 = interfaceC17500kW;
        this.A01 = function3;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    @Override // p000X.InterfaceC17500kW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        C12300Yo c12300Yo;
        C0Yb c0Yb;
        Object obj;
        Object obj2;
        if (interfaceC09350Kg instanceof C12300Yo) {
            c12300Yo = (C12300Yo) interfaceC09350Kg;
            int i = c12300Yo.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12300Yo.label = i - Integer.MIN_VALUE;
            } else {
                c12300Yo = new C12300Yo(interfaceC09350Kg, this);
            }
        }
        Object obj3 = c12300Yo.result;
        Object obj4 = C0AY.A02;
        int i2 = c12300Yo.label;
        if (i2 == 0) {
            if (obj3 instanceof C0AK) {
                C0AX.A01(obj3);
            }
            C03G c03g = new C03G();
            Object obj5 = this.A00;
            c03g.element = obj5;
            c12300Yo.L$0 = this;
            c12300Yo.L$1 = interfaceC17470kT;
            c12300Yo.L$2 = c03g;
            c12300Yo.label = 1;
            if (interfaceC17470kT.emit(obj5, c12300Yo) == obj4) {
                return obj4;
            }
            c0Yb = this;
            obj2 = c03g;
            obj = interfaceC17470kT;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj3);
                return C0Es.A00;
            }
            Object obj6 = c12300Yo.L$2;
            Object obj7 = c12300Yo.L$1;
            c0Yb = (C0Yb) c12300Yo.L$0;
            C0AX.A01(obj3);
            obj2 = obj6;
            obj = obj7;
        }
        InterfaceC17500kW interfaceC17500kW = c0Yb.A02;
        AnonymousClass180 anonymousClass180 = new AnonymousClass180(2, obj, obj2, c0Yb.A01);
        c12300Yo.L$0 = null;
        c12300Yo.L$1 = null;
        c12300Yo.L$2 = null;
        c12300Yo.label = 2;
        if (interfaceC17500kW.collect(anonymousClass180, c12300Yo) == obj4) {
            return obj4;
        }
        return C0Es.A00;
    }
}
