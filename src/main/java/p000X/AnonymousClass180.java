package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.180 */
/* loaded from: classes.dex */
public final class AnonymousClass180 implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f66$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public AnonymousClass180(int i, Object obj, Object obj2, Object obj3) {
        this.f66$t = i;
        this.A00 = obj2;
        this.A01 = obj3;
        this.A02 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x013f, code lost:
    
        if (r0 == r5) goto L140;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0030  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C07500Bd c07500Bd;
        Object objInvoke;
        C0AY c0ay;
        int i;
        AnonymousClass180 anonymousClass180;
        InterfaceC17470kT interfaceC17470kT;
        Object objEmit;
        C14820eE c14820eE;
        int i2;
        C0YT c0yt;
        int i3;
        C03G c03g;
        AnonymousClass180 anonymousClass1802;
        switch (this.f66$t) {
            case 0:
                if (interfaceC09350Kg instanceof C07500Bd) {
                    c07500Bd = (C07500Bd) interfaceC09350Kg;
                    int i4 = c07500Bd.label;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c07500Bd.label = i4 - Integer.MIN_VALUE;
                    }
                    objInvoke = c07500Bd.result;
                    c0ay = C0AY.A02;
                    i = c07500Bd.label;
                    if (i == 0) {
                        if (i != 1) {
                            if (i == 2) {
                                obj = c07500Bd.L$1;
                                anonymousClass180 = (AnonymousClass180) c07500Bd.L$0;
                                C0AX.A01(objInvoke);
                            } else if (i != 3) {
                                throw AnonymousClass001.A0N();
                            }
                        }
                        C0AX.A01(objInvoke);
                        return C0Es.A00;
                    }
                    if (objInvoke instanceof C0AK) {
                        C0AX.A01(objInvoke);
                    }
                    if (!((C0BN) this.A00).element) {
                        Function2 function2 = (Function2) this.A01;
                        c07500Bd.L$0 = this;
                        c07500Bd.L$1 = obj;
                        c07500Bd.label = 2;
                        objInvoke = function2.invoke(obj, c07500Bd);
                        if (objInvoke != c0ay) {
                            anonymousClass180 = this;
                        }
                        return c0ay;
                    }
                    interfaceC17470kT = (InterfaceC17470kT) this.A02;
                    c07500Bd.label = 1;
                    objEmit = interfaceC17470kT.emit(obj, c07500Bd);
                    break;
                    if (!((Boolean) objInvoke).booleanValue()) {
                        ((C0BN) anonymousClass180.A00).element = true;
                        interfaceC17470kT = (InterfaceC17470kT) anonymousClass180.A02;
                        c07500Bd.L$0 = null;
                        c07500Bd.L$1 = null;
                        c07500Bd.label = 3;
                        objEmit = interfaceC17470kT.emit(obj, c07500Bd);
                    }
                    return C0Es.A00;
                }
                c07500Bd = new C07500Bd(this, interfaceC09350Kg);
                objInvoke = c07500Bd.result;
                c0ay = C0AY.A02;
                i = c07500Bd.label;
                if (i == 0) {
                }
                if (!((Boolean) objInvoke).booleanValue()) {
                }
                return C0Es.A00;
            case 1:
                if (interfaceC09350Kg instanceof C14820eE) {
                    c14820eE = (C14820eE) interfaceC09350Kg;
                    int i5 = c14820eE.label;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c14820eE.label = i5 - Integer.MIN_VALUE;
                    }
                    objInvoke = c14820eE.result;
                    c0ay = C0AY.A02;
                    i2 = c14820eE.label;
                    if (i2 != 0) {
                        C0AX.A01(objInvoke);
                        C0CN c0cn = (C0CN) this.A00;
                        int i6 = c0cn.element + 1;
                        c0cn.element = i6;
                        InterfaceC17470kT interfaceC17470kT2 = (InterfaceC17470kT) this.A01;
                        if (i6 >= 1) {
                            Object obj2 = this.A02;
                            c14820eE.label = 2;
                            objEmit = AbstractC14770e9.A00(obj, obj2, c14820eE, interfaceC17470kT2);
                            break;
                        } else {
                            c14820eE.label = 1;
                            objEmit = interfaceC17470kT2.emit(obj, c14820eE);
                            break;
                        }
                    } else {
                        if (i2 != 1 && i2 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objInvoke);
                        return C0Es.A00;
                    }
                }
                c14820eE = new C14820eE(this, interfaceC09350Kg);
                objInvoke = c14820eE.result;
                c0ay = C0AY.A02;
                i2 = c14820eE.label;
                if (i2 != 0) {
                }
            default:
                if (interfaceC09350Kg instanceof C0YT) {
                    c0yt = (C0YT) interfaceC09350Kg;
                    int i7 = c0yt.label;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        c0yt.label = i7 - Integer.MIN_VALUE;
                    }
                    objInvoke = c0yt.result;
                    c0ay = C0AY.A02;
                    i3 = c0yt.label;
                    if (i3 != 0) {
                        if (objInvoke instanceof C0AK) {
                            C0AX.A01(objInvoke);
                        }
                        c03g = (C03G) this.A00;
                        Function3 function3 = (Function3) this.A01;
                        Object obj3 = c03g.element;
                        c0yt.L$0 = this;
                        c0yt.L$1 = c03g;
                        c0yt.label = 1;
                        objInvoke = function3.invoke(obj3, obj, c0yt);
                        if (objInvoke != c0ay) {
                            anonymousClass1802 = this;
                        }
                        return c0ay;
                    }
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objInvoke);
                        return C0Es.A00;
                    }
                    c03g = (C03G) c0yt.L$1;
                    anonymousClass1802 = (AnonymousClass180) c0yt.L$0;
                    C0AX.A01(objInvoke);
                    c03g.element = objInvoke;
                    InterfaceC17470kT interfaceC17470kT3 = (InterfaceC17470kT) anonymousClass1802.A02;
                    Object obj4 = ((C03G) anonymousClass1802.A00).element;
                    c0yt.L$0 = null;
                    c0yt.L$1 = null;
                    c0yt.label = 2;
                    objEmit = interfaceC17470kT3.emit(obj4, c0yt);
                    break;
                }
                c0yt = new C0YT(this, interfaceC09350Kg);
                objInvoke = c0yt.result;
                c0ay = C0AY.A02;
                i3 = c0yt.label;
                if (i3 != 0) {
                }
                c03g.element = objInvoke;
                InterfaceC17470kT interfaceC17470kT32 = (InterfaceC17470kT) anonymousClass1802.A02;
                Object obj42 = ((C03G) anonymousClass1802.A00).element;
                c0yt.L$0 = null;
                c0yt.L$1 = null;
                c0yt.label = 2;
                objEmit = interfaceC17470kT32.emit(obj42, c0yt);
        }
    }
}
