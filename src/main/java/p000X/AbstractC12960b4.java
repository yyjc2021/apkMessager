package p000X;

import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0b4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC12960b4 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, Function2 function2, InterfaceC17500kW interfaceC17500kW) {
        C13930cj c13930cj;
        Object obj;
        C03G c03g;
        if (interfaceC09350Kg instanceof C13930cj) {
            c13930cj = (C13930cj) interfaceC09350Kg;
            int i = c13930cj.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                c13930cj.label = i2;
                obj = i2;
            } else {
                c13930cj = new C13930cj(interfaceC09350Kg);
                obj = i;
            }
        }
        Object obj2 = c13930cj.result;
        Object obj3 = C0AY.A02;
        int i3 = c13930cj.label;
        try {
            if (i3 == 0) {
                if (obj2 instanceof C0AK) {
                    C0AX.A01(obj2);
                }
                c03g = new C03G();
                c03g.element = AbstractC07280Ac.A01;
                InterfaceC17470kT c271617z = new C271617z(function2, c03g, 4);
                c13930cj.L$0 = function2;
                c13930cj.L$1 = c03g;
                c13930cj.L$2 = c271617z;
                c13930cj.label = 1;
                Object objCollect = interfaceC17500kW.collect(c271617z, c13930cj);
                obj = c271617z;
                function2 = function2;
                if (objCollect == obj3) {
                    return obj3;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                Object obj4 = c13930cj.L$2;
                c03g = (C03G) c13930cj.L$1;
                Object obj5 = c13930cj.L$0;
                obj = obj4;
                function2 = obj5;
                if (obj2 instanceof C0AK) {
                    C0AX.A01(obj2);
                    obj = obj4;
                    function2 = obj5;
                }
            }
        } catch (C11600Uy e) {
            if (e.A00 != obj) {
                throw e;
            }
        }
        Object obj6 = c03g.element;
        if (obj6 == AbstractC07280Ac.A01) {
            throw new NoSuchElementException(AnonymousClass001.A0Z(function2, "Expected at least one element matching the predicate ", AnonymousClass001.A0k()));
        }
        return obj6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(InterfaceC09350Kg interfaceC09350Kg, Function2 function2, InterfaceC17500kW interfaceC17500kW) {
        C13070bF c13070bF;
        Object obj;
        C03G c03g;
        if (interfaceC09350Kg instanceof C13070bF) {
            c13070bF = (C13070bF) interfaceC09350Kg;
            int i = c13070bF.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                c13070bF.label = i2;
                obj = i2;
            } else {
                c13070bF = new C13070bF(interfaceC09350Kg);
                obj = i;
            }
        }
        Object obj2 = c13070bF.result;
        Object obj3 = C0AY.A02;
        int i3 = c13070bF.label;
        try {
            if (i3 == 0) {
                C0AX.A01(obj2);
                c03g = new C03G();
                InterfaceC17470kT c271617z = new C271617z(function2, c03g, 5);
                c13070bF.L$0 = c03g;
                c13070bF.L$1 = c271617z;
                c13070bF.label = 1;
                Object objCollect = interfaceC17500kW.collect(c271617z, c13070bF);
                obj = c271617z;
                if (objCollect == obj3) {
                    return obj3;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                Object obj4 = c13070bF.L$1;
                c03g = (C03G) c13070bF.L$0;
                C0AX.A01(obj2);
                obj = obj4;
            }
        } catch (C11600Uy e) {
            if (e.A00 != obj) {
                throw e;
            }
        }
        return c03g.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW) {
        C13940ck c13940ck;
        Object obj;
        C03G c03g;
        if (interfaceC09350Kg instanceof C13940ck) {
            c13940ck = (C13940ck) interfaceC09350Kg;
            int i = c13940ck.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                c13940ck.label = i2;
                obj = i2;
            } else {
                c13940ck = new C13940ck(interfaceC09350Kg);
                obj = i;
            }
        }
        Object obj2 = c13940ck.result;
        Object obj3 = C0AY.A02;
        int i3 = c13940ck.label;
        try {
            if (i3 == 0) {
                C0AX.A01(obj2);
                c03g = new C03G();
                c03g.element = AbstractC07280Ac.A01;
                InterfaceC17470kT c271517y = new C271517y(c03g, 2);
                c13940ck.L$0 = c03g;
                c13940ck.L$1 = c271517y;
                c13940ck.label = 1;
                Object objCollect = interfaceC17500kW.collect(c271517y, c13940ck);
                obj = c271517y;
                if (objCollect == obj3) {
                    return obj3;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                Object obj4 = c13940ck.L$1;
                c03g = (C03G) c13940ck.L$0;
                C0AX.A01(obj2);
                obj = obj4;
            }
        } catch (C11600Uy e) {
            if (e.A00 != obj) {
                throw e;
            }
        }
        Object obj5 = c03g.element;
        if (obj5 == AbstractC07280Ac.A01) {
            throw new NoSuchElementException("Expected at least one element");
        }
        return obj5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW) {
        C13080bG c13080bG;
        Object obj;
        C03G c03g;
        if (interfaceC09350Kg instanceof C13080bG) {
            c13080bG = (C13080bG) interfaceC09350Kg;
            int i = c13080bG.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                c13080bG.label = i2;
                obj = i2;
            } else {
                c13080bG = new C13080bG(interfaceC09350Kg);
                obj = i;
            }
        }
        Object obj2 = c13080bG.result;
        Object obj3 = C0AY.A02;
        int i3 = c13080bG.label;
        try {
            if (i3 == 0) {
                C0AX.A01(obj2);
                c03g = new C03G();
                InterfaceC17470kT c271517y = new C271517y(c03g, 3);
                c13080bG.L$0 = c03g;
                c13080bG.L$1 = c271517y;
                c13080bG.label = 1;
                Object objCollect = interfaceC17500kW.collect(c271517y, c13080bG);
                obj = c271517y;
                if (objCollect == obj3) {
                    return obj3;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                Object obj4 = c13080bG.L$1;
                c03g = (C03G) c13080bG.L$0;
                C0AX.A01(obj2);
                obj = obj4;
            }
        } catch (C11600Uy e) {
            if (e.A00 != obj) {
                throw e;
            }
        }
        return c03g.element;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW) {
        C13050bD c13050bD;
        C03G c03g;
        if (interfaceC09350Kg instanceof C13050bD) {
            c13050bD = (C13050bD) interfaceC09350Kg;
            int i = c13050bD.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c13050bD.label = i - Integer.MIN_VALUE;
            } else {
                c13050bD = new C13050bD(interfaceC09350Kg);
            }
        }
        Object obj = c13050bD.result;
        Object obj2 = C0AY.A02;
        int i2 = c13050bD.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            c03g = new C03G();
            c03g.element = AbstractC07280Ac.A01;
            InterfaceC17470kT c271517y = new C271517y(c03g, 4);
            c13050bD.L$0 = c03g;
            c13050bD.label = 1;
            if (interfaceC17500kW.collect(c271517y, c13050bD) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c03g = (C03G) c13050bD.L$0;
            C0AX.A01(obj);
        }
        Object obj3 = c03g.element;
        if (obj3 == AbstractC07280Ac.A01) {
            throw new NoSuchElementException("Expected at least one element");
        }
        return obj3;
    }
}
