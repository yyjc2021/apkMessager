package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.17z */
/* loaded from: classes.dex */
public final class C271617z implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f65$t;
    public final Object A00;
    public final Object A01;

    public C271617z(C0CN c0cn, InterfaceC17470kT interfaceC17470kT, int i) {
        this.f65$t = i;
        if (1 - i != 0) {
            this.A01 = interfaceC17470kT;
            this.A00 = c0cn;
        } else {
            this.A01 = c0cn;
            this.A00 = interfaceC17470kT;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(int i, InterfaceC09350Kg interfaceC09350Kg) {
        C11720Vk c11720Vk;
        if (interfaceC09350Kg instanceof C11720Vk) {
            c11720Vk = (C11720Vk) interfaceC09350Kg;
            int i2 = c11720Vk.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c11720Vk.label = i2 - Integer.MIN_VALUE;
            } else {
                c11720Vk = new C11720Vk(this, interfaceC09350Kg);
            }
        }
        Object obj = c11720Vk.result;
        C0AY c0ay = C0AY.A02;
        int i3 = c11720Vk.label;
        if (i3 == 0) {
            C0AX.A01(obj);
            if (i > 0) {
                C0BN c0bn = (C0BN) this.A01;
                if (!c0bn.element) {
                    c0bn.element = true;
                    InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A00;
                    EnumC07490Bc enumC07490Bc = EnumC07490Bc.A02;
                    c11720Vk.label = 1;
                    if (interfaceC17470kT.emit(enumC07490Bc, c11720Vk) == c0ay) {
                        return c0ay;
                    }
                }
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:327:0x02db, code lost:
    
        if (r0 != r4) goto L330;
     */
    /* JADX WARN: Removed duplicated region for block: B:179:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x02c7  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C16370gy c16370gy;
        Object objInvoke;
        C0AY c0ay;
        int i;
        Object objEmit;
        C15750fq c15750fq;
        int i2;
        C14760e8 c14760e8;
        int i3;
        InterfaceC17470kT interfaceC17470kT;
        C14750e7 c14750e7;
        int i4;
        InterfaceC17470kT interfaceC17470kT2;
        C14070cx c14070cx;
        Object objInvoke2;
        int i5;
        C271617z c271617z;
        C13560c3 c13560c3;
        Object objInvoke3;
        int i6;
        C271617z c271617z2;
        C12550aH c12550aH;
        int i7;
        C0Y9 c0y9;
        int i8;
        C0OJ c0oj;
        int i9;
        InterfaceC17470kT interfaceC17470kT3;
        switch (this.f65$t) {
            case 0:
                if (interfaceC09350Kg instanceof C16370gy) {
                    c16370gy = (C16370gy) interfaceC09350Kg;
                    int i10 = c16370gy.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c16370gy.label = i10 - Integer.MIN_VALUE;
                    }
                    objInvoke = c16370gy.result;
                    c0ay = C0AY.A02;
                    i = c16370gy.label;
                    if (i != 0) {
                        C0AX.A01(objInvoke);
                        ((C0BN) this.A00).element = false;
                        InterfaceC17470kT interfaceC17470kT4 = (InterfaceC17470kT) this.A01;
                        c16370gy.label = 1;
                        objEmit = interfaceC17470kT4.emit(obj, c16370gy);
                        break;
                    } else {
                        if (i != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objInvoke);
                        return C0Es.A00;
                    }
                }
                c16370gy = new C16370gy(this, interfaceC09350Kg);
                objInvoke = c16370gy.result;
                c0ay = C0AY.A02;
                i = c16370gy.label;
                if (i != 0) {
                }
            case 1:
                if (interfaceC09350Kg instanceof C15750fq) {
                    c15750fq = (C15750fq) interfaceC09350Kg;
                    int i11 = c15750fq.label;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c15750fq.label = i11 - Integer.MIN_VALUE;
                    }
                    objInvoke = c15750fq.result;
                    c0ay = C0AY.A02;
                    i2 = c15750fq.label;
                    if (i2 == 0) {
                        if (i2 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objInvoke);
                        return C0Es.A00;
                    }
                    C0AX.A01(objInvoke);
                    C0CN c0cn = (C0CN) this.A01;
                    int i12 = c0cn.element;
                    if (i12 < 1) {
                        c0cn.element = i12 + 1;
                        return C0Es.A00;
                    }
                    InterfaceC17470kT interfaceC17470kT5 = (InterfaceC17470kT) this.A00;
                    c15750fq.label = 1;
                    objEmit = interfaceC17470kT5.emit(obj, c15750fq);
                    break;
                }
                c15750fq = new C15750fq(this, interfaceC09350Kg);
                objInvoke = c15750fq.result;
                c0ay = C0AY.A02;
                i2 = c15750fq.label;
                if (i2 == 0) {
                }
            case 2:
                if (interfaceC09350Kg instanceof C14760e8) {
                    c14760e8 = (C14760e8) interfaceC09350Kg;
                    int i13 = c14760e8.label;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c14760e8.label = i13 - Integer.MIN_VALUE;
                    }
                    objInvoke = c14760e8.result;
                    c0ay = C0AY.A02;
                    i3 = c14760e8.label;
                    if (i3 != 0) {
                        C0AX.A01(objInvoke);
                        interfaceC17470kT = (InterfaceC17470kT) this.A00;
                        Function2 function2 = (Function2) this.A01;
                        c14760e8.L$0 = interfaceC17470kT;
                        c14760e8.label = 1;
                        objInvoke = function2.invoke(obj, c14760e8);
                        if (objInvoke == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(objInvoke);
                            return C0Es.A00;
                        }
                        interfaceC17470kT = (InterfaceC17470kT) c14760e8.L$0;
                        C0AX.A01(objInvoke);
                    }
                    c14760e8.L$0 = null;
                    c14760e8.label = 2;
                    objEmit = interfaceC17470kT.emit(objInvoke, c14760e8);
                    break;
                }
                c14760e8 = new C14760e8(this, interfaceC09350Kg);
                objInvoke = c14760e8.result;
                c0ay = C0AY.A02;
                i3 = c14760e8.label;
                if (i3 != 0) {
                }
                c14760e8.L$0 = null;
                c14760e8.label = 2;
                objEmit = interfaceC17470kT.emit(objInvoke, c14760e8);
            case 3:
                if (interfaceC09350Kg instanceof C14750e7) {
                    c14750e7 = (C14750e7) interfaceC09350Kg;
                    int i14 = c14750e7.label;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        c14750e7.label = i14 - Integer.MIN_VALUE;
                    }
                    objInvoke = c14750e7.result;
                    c0ay = C0AY.A02;
                    i4 = c14750e7.label;
                    if (i4 != 0) {
                        C0AX.A01(objInvoke);
                        interfaceC17470kT2 = (InterfaceC17470kT) this.A00;
                        Function2 function22 = (Function2) this.A01;
                        c14750e7.L$0 = interfaceC17470kT2;
                        c14750e7.label = 1;
                        objInvoke = function22.invoke(obj, c14750e7);
                        if (objInvoke == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (i4 != 1) {
                            if (i4 != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(objInvoke);
                            return C0Es.A00;
                        }
                        interfaceC17470kT2 = (InterfaceC17470kT) c14750e7.L$0;
                        C0AX.A01(objInvoke);
                    }
                    c14750e7.L$0 = null;
                    c14750e7.label = 2;
                    objEmit = interfaceC17470kT2.emit(objInvoke, c14750e7);
                    break;
                }
                c14750e7 = new C14750e7(this, interfaceC09350Kg);
                objInvoke = c14750e7.result;
                c0ay = C0AY.A02;
                i4 = c14750e7.label;
                if (i4 != 0) {
                }
                c14750e7.L$0 = null;
                c14750e7.label = 2;
                objEmit = interfaceC17470kT2.emit(objInvoke, c14750e7);
            case 4:
                if (interfaceC09350Kg instanceof C14070cx) {
                    c14070cx = (C14070cx) interfaceC09350Kg;
                    int i15 = c14070cx.label;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        c14070cx.label = i15 - Integer.MIN_VALUE;
                    }
                    objInvoke2 = c14070cx.result;
                    c0ay = C0AY.A02;
                    i5 = c14070cx.label;
                    if (i5 != 0) {
                        if (objInvoke2 instanceof C0AK) {
                            C0AX.A01(objInvoke2);
                        }
                        Function2 function23 = (Function2) this.A00;
                        c14070cx.L$0 = this;
                        c14070cx.L$1 = obj;
                        c14070cx.label = 1;
                        objInvoke2 = function23.invoke(obj, c14070cx);
                        if (objInvoke2 != c0ay) {
                            c271617z = this;
                        }
                        return c0ay;
                    }
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    obj = c14070cx.L$1;
                    c271617z = (C271617z) c14070cx.L$0;
                    C0AX.A01(objInvoke2);
                    if (((Boolean) objInvoke2).booleanValue()) {
                        ((C03G) c271617z.A01).element = obj;
                        throw new C11600Uy(c271617z);
                    }
                    return C0Es.A00;
                }
                c14070cx = new C14070cx(this, interfaceC09350Kg);
                objInvoke2 = c14070cx.result;
                c0ay = C0AY.A02;
                i5 = c14070cx.label;
                if (i5 != 0) {
                }
                if (((Boolean) objInvoke2).booleanValue()) {
                }
                return C0Es.A00;
            case 5:
                if (interfaceC09350Kg instanceof C13560c3) {
                    c13560c3 = (C13560c3) interfaceC09350Kg;
                    int i16 = c13560c3.label;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        c13560c3.label = i16 - Integer.MIN_VALUE;
                    }
                    objInvoke3 = c13560c3.result;
                    c0ay = C0AY.A02;
                    i6 = c13560c3.label;
                    if (i6 != 0) {
                        C0AX.A01(objInvoke3);
                        Function2 function24 = (Function2) this.A00;
                        c13560c3.L$0 = this;
                        c13560c3.L$1 = obj;
                        c13560c3.label = 1;
                        objInvoke3 = function24.invoke(obj, c13560c3);
                        if (objInvoke3 != c0ay) {
                            c271617z2 = this;
                        }
                        return c0ay;
                    }
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    obj = c13560c3.L$1;
                    c271617z2 = (C271617z) c13560c3.L$0;
                    C0AX.A01(objInvoke3);
                    if (AnonymousClass001.A1U(objInvoke3)) {
                        ((C03G) c271617z2.A01).element = obj;
                        throw new C11600Uy(c271617z2);
                    }
                    return C0Es.A00;
                }
                c13560c3 = new C13560c3(this, interfaceC09350Kg);
                objInvoke3 = c13560c3.result;
                c0ay = C0AY.A02;
                i6 = c13560c3.label;
                if (i6 != 0) {
                }
                if (AnonymousClass001.A1U(objInvoke3)) {
                }
                return C0Es.A00;
            case 6:
                if (interfaceC09350Kg instanceof C12550aH) {
                    c12550aH = (C12550aH) interfaceC09350Kg;
                    int i17 = c12550aH.label;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        c12550aH.label = i17 - Integer.MIN_VALUE;
                    }
                    objInvoke = c12550aH.result;
                    c0ay = C0AY.A02;
                    i7 = c12550aH.label;
                    if (i7 == 0) {
                        if (i7 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objInvoke);
                        return C0Es.A00;
                    }
                    C0AX.A01(objInvoke);
                    InterfaceC17470kT interfaceC17470kT6 = (InterfaceC17470kT) this.A01;
                    if (((InterfaceC09800Mt) this.A00).BYW(obj)) {
                        c12550aH.label = 1;
                        objEmit = interfaceC17470kT6.emit(obj, c12550aH);
                        break;
                    }
                    return C0Es.A00;
                }
                c12550aH = new C12550aH(this, interfaceC09350Kg);
                objInvoke = c12550aH.result;
                c0ay = C0AY.A02;
                i7 = c12550aH.label;
                if (i7 == 0) {
                }
            case 7:
                if (interfaceC09350Kg instanceof C0OJ) {
                    c0oj = (C0OJ) interfaceC09350Kg;
                    int i18 = c0oj.label;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        c0oj.label = i18 - Integer.MIN_VALUE;
                    }
                    objInvoke = c0oj.result;
                    c0ay = C0AY.A02;
                    i9 = c0oj.label;
                    if (i9 != 0) {
                        if (objInvoke instanceof C0AK) {
                            C0AX.A01(objInvoke);
                        }
                        interfaceC17470kT3 = (InterfaceC17470kT) this.A01;
                        Function2 function25 = (Function2) this.A00;
                        c0oj.L$0 = obj;
                        c0oj.L$1 = interfaceC17470kT3;
                        c0oj.label = 1;
                        if (function25.invoke(obj, c0oj) == c0ay) {
                            return c0ay;
                        }
                    } else {
                        if (i9 != 1) {
                            if (i9 != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            if (objInvoke instanceof C0AK) {
                                C0AX.A01(objInvoke);
                            }
                            return C0Es.A00;
                        }
                        interfaceC17470kT3 = (InterfaceC17470kT) c0oj.L$1;
                        obj = c0oj.L$0;
                        C0AX.A01(objInvoke);
                    }
                    c0oj.L$0 = null;
                    c0oj.L$1 = null;
                    c0oj.label = 2;
                    objEmit = interfaceC17470kT3.emit(obj, c0oj);
                    break;
                }
                c0oj = new C0OJ(this, interfaceC09350Kg);
                objInvoke = c0oj.result;
                c0ay = C0AY.A02;
                i9 = c0oj.label;
                if (i9 != 0) {
                }
                c0oj.L$0 = null;
                c0oj.L$1 = null;
                c0oj.label = 2;
                objEmit = interfaceC17470kT3.emit(obj, c0oj);
            case 8:
                if (interfaceC09350Kg instanceof C0Y9) {
                    c0y9 = (C0Y9) interfaceC09350Kg;
                    int i19 = c0y9.label;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        c0y9.label = i19 - Integer.MIN_VALUE;
                    }
                    objInvoke = c0y9.result;
                    c0ay = C0AY.A02;
                    i8 = c0y9.label;
                    if (i8 == 0) {
                        if (i8 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objInvoke);
                        return C0Es.A00;
                    }
                    C0AX.A01(objInvoke);
                    InterfaceC17470kT interfaceC17470kT7 = (InterfaceC17470kT) this.A01;
                    C0CN c0cn2 = (C0CN) this.A00;
                    int i20 = c0cn2.element;
                    c0cn2.element = i20 + 1;
                    if (i20 < 0) {
                        throw new ArithmeticException("Index overflow has happened");
                    }
                    C0BU c0bu = new C0BU(i20, obj);
                    c0y9.label = 1;
                    objEmit = interfaceC17470kT7.emit(c0bu, c0y9);
                    break;
                }
                c0y9 = new C0Y9(this, interfaceC09350Kg);
                objInvoke = c0y9.result;
                c0ay = C0AY.A02;
                i8 = c0y9.label;
                if (i8 == 0) {
                }
            default:
                return A00(AnonymousClass001.A01(obj), interfaceC09350Kg);
        }
    }

    @NeverInline
    public C271617z(Function2 function2, InterfaceC17470kT interfaceC17470kT, int i) {
        this.f65$t = i;
        switch (i) {
            case 2:
            case 3:
                this.A00 = interfaceC17470kT;
                this.A01 = function2;
                break;
            default:
                this.A01 = interfaceC17470kT;
                this.A00 = function2;
                break;
        }
    }

    public C271617z(C0BN c0bn, InterfaceC17470kT interfaceC17470kT, int i) {
        this.f65$t = i;
        if (i != 0) {
            this.A01 = c0bn;
            this.A00 = interfaceC17470kT;
        } else {
            this.A00 = c0bn;
            this.A01 = interfaceC17470kT;
        }
    }

    @NeverInline
    public C271617z(Object obj, Object obj2, int i) {
        this.f65$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }
}
