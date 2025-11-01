package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;

/* renamed from: X.17y */
/* loaded from: classes.dex */
public final class C271517y implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f64$t;
    public final Object A00;

    @NeverInline
    public C271517y(Object obj, int i) {
        this.f64$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17500kW interfaceC17500kW) {
        C14290dM c14290dM;
        if (interfaceC09350Kg instanceof C14290dM) {
            c14290dM = (C14290dM) interfaceC09350Kg;
            int i = c14290dM.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14290dM.label = i - Integer.MIN_VALUE;
            } else {
                c14290dM = new C14290dM(this, interfaceC09350Kg);
            }
        }
        Object obj = c14290dM.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c14290dM.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A00;
            c14290dM.label = 1;
            if (C0B1.A02(c14290dM, interfaceC17500kW, interfaceC17470kT) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x003e  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        switch (this.f64$t) {
            case 0:
                ((Collection) this.A00).add(obj);
                break;
            case 1:
                return A00(interfaceC09350Kg, (InterfaceC17500kW) obj);
            case 2:
                ((C03G) this.A00).element = obj;
                throw new C11600Uy(this);
            case 3:
                ((C03G) this.A00).element = obj;
                throw new C11600Uy(this);
            case 4:
                ((C03G) this.A00).element = obj;
                break;
            default:
                if (interfaceC09350Kg instanceof C0Z2) {
                    C0Z2 c0z2 = (C0Z2) interfaceC09350Kg;
                    int i = c0z2.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0z2.label = i - Integer.MIN_VALUE;
                    } else {
                        c0z2 = new C0Z2(this, interfaceC09350Kg);
                    }
                    Object obj2 = c0z2.result;
                    C0AY c0ay = C0AY.A02;
                    int i2 = c0z2.label;
                    if (i2 == 0) {
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                        InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A00;
                        if (obj != null) {
                            c0z2.label = 1;
                            if (interfaceC17470kT.emit(obj, c0z2) == c0ay) {
                                return c0ay;
                            }
                        }
                    } else {
                        if (i2 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                        break;
                    }
                }
                break;
        }
        return C0Es.A00;
    }
}
