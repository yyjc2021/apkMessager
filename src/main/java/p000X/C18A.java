package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* renamed from: X.18A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C18A implements InterfaceC17500kW {

    /* renamed from: $t */
    public final int f76$t;
    public final Object A00;

    @NeverInline
    public C18A(InterfaceC17500kW interfaceC17500kW, int i) {
        this.f76$t = i;
        this.A00 = interfaceC17500kW;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00c3 -> B:37:0x00ab). Please report as a decompilation issue!!! */
    @Override // p000X.InterfaceC17500kW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        Iterator it;
        int length;
        int i;
        C18A c18a;
        Object objA0S;
        C0CN c0cn;
        InterfaceC17500kW interfaceC17500kW;
        int i2;
        InterfaceC17470kT c271517y;
        Object objCollect;
        switch (this.f76$t) {
            case 0:
                if (interfaceC09350Kg instanceof C17440kQ) {
                    C17440kQ c17440kQ = (C17440kQ) interfaceC09350Kg;
                    int i3 = c17440kQ.label;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c17440kQ.label = i3 - Integer.MIN_VALUE;
                    } else {
                        c17440kQ = new C17440kQ(this, interfaceC09350Kg);
                    }
                    Object obj = c17440kQ.result;
                    C0AY c0ay = C0AY.A02;
                    int i4 = c17440kQ.label;
                    if (i4 == 0) {
                        C0AX.A01(obj);
                        it = ((Iterable) this.A00).iterator();
                    } else {
                        if (i4 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        it = (Iterator) c17440kQ.L$1;
                        interfaceC17470kT = (InterfaceC17470kT) c17440kQ.L$0;
                        C0AX.A01(obj);
                    }
                    while (it.hasNext()) {
                        Object next = it.next();
                        c17440kQ.L$0 = interfaceC17470kT;
                        c17440kQ.L$1 = it;
                        c17440kQ.label = 1;
                        if (interfaceC17470kT.emit(next, c17440kQ) == c0ay) {
                            return c0ay;
                        }
                    }
                }
                return C0Es.A00;
            case 1:
                if (interfaceC09350Kg instanceof C17430kP) {
                    C17430kP c17430kP = (C17430kP) interfaceC09350Kg;
                    int i5 = c17430kP.label;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c17430kP.label = i5 - Integer.MIN_VALUE;
                    } else {
                        c17430kP = new C17430kP(this, interfaceC09350Kg);
                    }
                    Object obj2 = c17430kP.result;
                    C0AY c0ay2 = C0AY.A02;
                    int i6 = c17430kP.label;
                    if (i6 == 0) {
                        C0AX.A01(obj2);
                        length = ((Object[]) this.A00).length;
                        i = 0;
                        c18a = this;
                        if (i < length) {
                        }
                    } else {
                        if (i6 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        length = c17430kP.I$1;
                        i = c17430kP.I$0;
                        interfaceC17470kT = (InterfaceC17470kT) c17430kP.L$1;
                        c18a = (C18A) c17430kP.L$0;
                        C0AX.A01(obj2);
                        i++;
                        if (i < length) {
                            Object obj3 = ((Object[]) c18a.A00)[i];
                            c17430kP.L$0 = c18a;
                            c17430kP.L$1 = interfaceC17470kT;
                            c17430kP.I$0 = i;
                            c17430kP.I$1 = length;
                            c17430kP.label = 1;
                            if (interfaceC17470kT.emit(obj3, c17430kP) == c0ay2) {
                                return c0ay2;
                            }
                            i++;
                            if (i < length) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                c0cn = new C0CN();
                interfaceC17500kW = (InterfaceC17500kW) this.A00;
                i2 = 1;
                c271517y = new C271617z(c0cn, interfaceC17470kT, i2);
                objCollect = interfaceC17500kW.collect(c271517y, interfaceC09350Kg);
                if (objCollect == C0AY.A02) {
                    return objCollect;
                }
                return C0Es.A00;
            case 3:
                if (interfaceC09350Kg instanceof C14830eF) {
                    C14830eF c14830eF = (C14830eF) interfaceC09350Kg;
                    int i7 = c14830eF.label;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        c14830eF.label = i7 - Integer.MIN_VALUE;
                    } else {
                        c14830eF = new C14830eF(this, interfaceC09350Kg);
                    }
                    Object obj4 = c14830eF.result;
                    C0AY c0ay3 = C0AY.A02;
                    int i8 = c14830eF.label;
                    try {
                        if (i8 == 0) {
                            C0AX.A01(obj4);
                            objA0S = AnonymousClass001.A0S();
                            C0CN c0cn2 = new C0CN();
                            InterfaceC17500kW interfaceC17500kW2 = (InterfaceC17500kW) this.A00;
                            AnonymousClass180 anonymousClass180 = new AnonymousClass180(1, objA0S, c0cn2, interfaceC17470kT);
                            c14830eF.L$0 = objA0S;
                            c14830eF.label = 1;
                            if (interfaceC17500kW2.collect(anonymousClass180, c14830eF) == c0ay3) {
                                return c0ay3;
                            }
                        } else {
                            if (i8 != 1) {
                                throw AnonymousClass001.A0N();
                            }
                            objA0S = c14830eF.L$0;
                            C0AX.A01(obj4);
                        }
                    } catch (C11600Uy e) {
                        if (e.A00 != objA0S) {
                            throw e;
                        }
                    }
                }
                return C0Es.A00;
            case 4:
                interfaceC17500kW = (InterfaceC17500kW) this.A00;
                c271517y = new C271517y(interfaceC17470kT, 5);
                objCollect = interfaceC17500kW.collect(c271517y, interfaceC09350Kg);
                if (objCollect == C0AY.A02) {
                }
                return C0Es.A00;
            default:
                c0cn = new C0CN();
                interfaceC17500kW = (InterfaceC17500kW) this.A00;
                i2 = 8;
                c271517y = new C271617z(c0cn, interfaceC17470kT, i2);
                objCollect = interfaceC17500kW.collect(c271517y, interfaceC09350Kg);
                if (objCollect == C0AY.A02) {
                }
                return C0Es.A00;
        }
    }

    public C18A(Object obj, int i) {
        this.f76$t = i;
        this.A00 = obj;
    }
}
