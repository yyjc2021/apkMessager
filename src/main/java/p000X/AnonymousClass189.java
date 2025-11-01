package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.189, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass189 implements InterfaceC17500kW {

    /* renamed from: $t */
    public final int f75$t;
    public final Object A00;
    public final Object A01;

    public AnonymousClass189(Function2 function2, InterfaceC17500kW interfaceC17500kW, int i) {
        this.f75$t = i;
        if (1 - i != 0) {
            this.A01 = interfaceC17500kW;
            this.A00 = function2;
        } else {
            this.A00 = function2;
            this.A01 = interfaceC17500kW;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        if (r0 == 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0019, code lost:
    
        if (r5 != p000X.C0AY.A02) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019e A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.0M7] */
    /* JADX WARN: Type inference failed for: r1v17, types: [X.0M7] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0M7] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0kW] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009a -> B:18:0x004d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x009d -> B:21:0x0056). Please report as a decompilation issue!!! */
    @Override // p000X.InterfaceC17500kW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) {
        C0PR c0pr;
        Object objCollect;
        int i;
        ?? r1;
        AbstractC09620Lt c09030Hz;
        AnonymousClass189 anonymousClass189;
        C0PQ c0pq;
        int i2;
        AnonymousClass189 anonymousClass1892;
        C0B5 c0b5;
        Function3 function3;
        Object objInvoke;
        InterfaceC17500kW interfaceC17500kW;
        C271617z c271617z;
        long j;
        AnonymousClass189 anonymousClass1893;
        int i3;
        Throwable th;
        switch (this.f75$t) {
            case 0:
                try {
                    if (interfaceC09350Kg instanceof C0PQ) {
                        c0pq = (C0PQ) interfaceC09350Kg;
                        int i4 = c0pq.label;
                        if ((i4 & Integer.MIN_VALUE) != 0) {
                            c0pq.label = i4 - Integer.MIN_VALUE;
                        }
                        Object obj = c0pq.result;
                        objCollect = C0AY.A02;
                        i2 = c0pq.label;
                        ?? r12 = 1;
                        if (i2 != 0) {
                            C0AX.A01(obj);
                            try {
                                InterfaceC17500kW interfaceC17500kW2 = (InterfaceC17500kW) this.A01;
                                c0pq.L$0 = this;
                                c0pq.L$1 = interfaceC17470kT;
                                c0pq.label = 1;
                                if (interfaceC17500kW2.collect(interfaceC17470kT, c0pq) != objCollect) {
                                    anonymousClass1892 = this;
                                    C09030Hz c09030Hz2 = new C09030Hz(c0pq.getContext(), interfaceC17470kT);
                                    Function3 function32 = (Function3) anonymousClass1892.A00;
                                    c0pq.L$0 = c09030Hz2;
                                    c0pq.L$1 = null;
                                    c0pq.label = 3;
                                    objInvoke = function32.invoke(c09030Hz2, null, c0pq);
                                    r12 = c09030Hz2;
                                    if (objInvoke == objCollect) {
                                    }
                                }
                                return objCollect;
                            } catch (Throwable th2) {
                                th = th2;
                                anonymousClass1892 = this;
                                c0b5 = new C0B5();
                                c0b5.A00 = th;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                function3 = (Function3) anonymousClass1892.A00;
                                c0pq.L$0 = th;
                                c0pq.L$1 = null;
                                c0pq.label = 2;
                                if (AbstractC10380Pj.A00(th, c0pq, function3, c0b5) != objCollect) {
                                }
                            }
                        } else if (i2 == 1) {
                            interfaceC17470kT = (InterfaceC17470kT) c0pq.L$1;
                            anonymousClass1892 = (AnonymousClass189) c0pq.L$0;
                            try {
                                C0AX.A01(obj);
                                C09030Hz c09030Hz22 = new C09030Hz(c0pq.getContext(), interfaceC17470kT);
                                Function3 function322 = (Function3) anonymousClass1892.A00;
                                c0pq.L$0 = c09030Hz22;
                                c0pq.L$1 = null;
                                c0pq.label = 3;
                                objInvoke = function322.invoke(c09030Hz22, null, c0pq);
                                r12 = c09030Hz22;
                                if (objInvoke == objCollect) {
                                    return objCollect;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                c0b5 = new C0B5();
                                c0b5.A00 = th;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                function3 = (Function3) anonymousClass1892.A00;
                                c0pq.L$0 = th;
                                c0pq.L$1 = null;
                                c0pq.label = 2;
                                if (AbstractC10380Pj.A00(th, c0pq, function3, c0b5) != objCollect) {
                                    return objCollect;
                                }
                                throw th;
                            }
                        } else {
                            if (i2 == 2) {
                                Throwable th4 = (Throwable) c0pq.L$0;
                                C0AX.A01(obj);
                                throw th4;
                            }
                            if (i2 != 3) {
                                throw AnonymousClass001.A0N();
                            }
                            C0M7 c0m7 = (C0M7) c0pq.L$0;
                            C0AX.A01(obj);
                            r12 = c0m7;
                        }
                        return C0Es.A00;
                    }
                    if (i2 != 0) {
                    }
                    return C0Es.A00;
                } finally {
                }
                c0pq = new C0PQ(this, interfaceC09350Kg);
                Object obj2 = c0pq.result;
                objCollect = C0AY.A02;
                i2 = c0pq.label;
                ?? r122 = 1;
            case 1:
                try {
                    if (interfaceC09350Kg instanceof C0PR) {
                        c0pr = (C0PR) interfaceC09350Kg;
                        int i5 = c0pr.label;
                        r1 = -2147483648;
                        if ((i5 & Integer.MIN_VALUE) != 0) {
                            c0pr.label = i5 - Integer.MIN_VALUE;
                        }
                        Object obj3 = c0pr.result;
                        objCollect = C0AY.A02;
                        i = c0pr.label;
                        if (i != 0) {
                            C0AX.A01(obj3);
                            c09030Hz = new C09030Hz(c0pr.getContext(), interfaceC17470kT);
                            Function2 function2 = (Function2) this.A00;
                            c0pr.L$0 = this;
                            c0pr.L$1 = interfaceC17470kT;
                            c0pr.L$2 = c09030Hz;
                            c0pr.label = 1;
                            if (function2.invoke(c09030Hz, c0pr) != objCollect) {
                                anonymousClass189 = this;
                            }
                            return objCollect;
                        }
                        if (i != 1) {
                            if (i != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(obj3);
                            return C0Es.A00;
                        }
                        c09030Hz = (C0M7) c0pr.L$2;
                        interfaceC17470kT = (InterfaceC17470kT) c0pr.L$1;
                        anonymousClass189 = (AnonymousClass189) c0pr.L$0;
                        C0AX.A01(obj3);
                        c09030Hz.releaseIntercepted();
                        r1 = (InterfaceC17500kW) anonymousClass189.A01;
                        c0pr.L$0 = null;
                        c0pr.L$1 = null;
                        c0pr.L$2 = null;
                        c0pr.label = 2;
                        if (r1.collect(interfaceC17470kT, c0pr) == objCollect) {
                            return objCollect;
                        }
                        return C0Es.A00;
                    }
                    if (i != 0) {
                    }
                    c09030Hz.releaseIntercepted();
                    r1 = (InterfaceC17500kW) anonymousClass189.A01;
                    c0pr.L$0 = null;
                    c0pr.L$1 = null;
                    c0pr.L$2 = null;
                    c0pr.label = 2;
                    if (r1.collect(interfaceC17470kT, c0pr) == objCollect) {
                    }
                    return C0Es.A00;
                } finally {
                }
                c0pr = new C0PR(this, interfaceC09350Kg);
                Object obj32 = c0pr.result;
                objCollect = C0AY.A02;
                i = c0pr.label;
            case 2:
                if (interfaceC09350Kg instanceof C0OD) {
                    C0OD c0od = (C0OD) interfaceC09350Kg;
                    int i6 = c0od.label;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c0od.label = i6 - Integer.MIN_VALUE;
                    } else {
                        c0od = new C0OD(this, interfaceC09350Kg);
                    }
                    Object objInvoke2 = c0od.result;
                    C0AY c0ay = C0AY.A02;
                    int i7 = c0od.label;
                    if (i7 == 0) {
                        if (objInvoke2 instanceof C0AK) {
                            C0AX.A01(objInvoke2);
                        }
                        j = 0;
                        anonymousClass1893 = this;
                        InterfaceC17500kW interfaceC17500kW3 = (InterfaceC17500kW) anonymousClass1893.A01;
                        c0od.L$0 = anonymousClass1893;
                        c0od.L$1 = interfaceC17470kT;
                        c0od.L$2 = null;
                        c0od.J$0 = j;
                        i3 = 0;
                        c0od.I$0 = 0;
                        c0od.label = 1;
                        objInvoke2 = C0OE.A00(c0od, interfaceC17500kW3, interfaceC17470kT);
                        if (objInvoke2 == c0ay) {
                        }
                        th = (Throwable) objInvoke2;
                        if (th != null) {
                        }
                    } else if (i7 == 1) {
                        i3 = c0od.I$0;
                        j = c0od.J$0;
                        interfaceC17470kT = (InterfaceC17470kT) c0od.L$1;
                        anonymousClass1893 = (AnonymousClass189) c0od.L$0;
                        C0AX.A01(objInvoke2);
                        th = (Throwable) objInvoke2;
                        if (th != null) {
                        }
                    } else {
                        if (i7 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        j = c0od.J$0;
                        th = (Throwable) c0od.L$2;
                        interfaceC17470kT = (InterfaceC17470kT) c0od.L$1;
                        anonymousClass1893 = (AnonymousClass189) c0od.L$0;
                        C0AX.A01(objInvoke2);
                        if (!AnonymousClass001.A1U(objInvoke2)) {
                            j++;
                            InterfaceC17500kW interfaceC17500kW32 = (InterfaceC17500kW) anonymousClass1893.A01;
                            c0od.L$0 = anonymousClass1893;
                            c0od.L$1 = interfaceC17470kT;
                            c0od.L$2 = null;
                            c0od.J$0 = j;
                            i3 = 0;
                            c0od.I$0 = 0;
                            c0od.label = 1;
                            objInvoke2 = C0OE.A00(c0od, interfaceC17500kW32, interfaceC17470kT);
                            if (objInvoke2 == c0ay) {
                                return c0ay;
                            }
                            th = (Throwable) objInvoke2;
                            if (th != null) {
                                C08Q c08q = (C08Q) anonymousClass1893.A00;
                                Long l = new Long(j);
                                c0od.L$0 = anonymousClass1893;
                                c0od.L$1 = interfaceC17470kT;
                                c0od.L$2 = th;
                                c0od.J$0 = j;
                                c0od.label = 2;
                                objInvoke2 = c08q.invoke(interfaceC17470kT, th, l, c0od);
                                if (objInvoke2 == c0ay) {
                                    return c0ay;
                                }
                                if (!AnonymousClass001.A1U(objInvoke2)) {
                                    throw th;
                                }
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 3:
                interfaceC17500kW = (InterfaceC17500kW) this.A01;
                c271617z = new C271617z(this.A00, interfaceC17470kT, 6);
                objCollect = interfaceC17500kW.collect(c271617z, interfaceC09350Kg);
                break;
            default:
                interfaceC17500kW = (InterfaceC17500kW) this.A01;
                c271617z = new C271617z((Function2) this.A00, interfaceC17470kT, 7);
                objCollect = interfaceC17500kW.collect(c271617z, interfaceC09350Kg);
                break;
        }
    }

    @NeverInline
    public AnonymousClass189(Object obj, Object obj2, int i) {
        this.f75$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }
}
