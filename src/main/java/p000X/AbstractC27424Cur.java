package p000X;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cur, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27424Cur {
    public static final AbstractC27424Cur A00;

    static {
        C29011Dl1 c29011Dl1 = new C29011Dl1(C0Es.A00, null, 0);
        C59927U0g c59927U0g = new C59927U0g(3);
        C23222AzG c23222AzG = new C23222AzG();
        c23222AzG.A00 = c29011Dl1;
        c23222AzG.A01 = c59927U0g;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c23222AzG;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0169 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016d A[PHI: r9
      0x016d: PHI (r9v9 java.lang.Object) = (r9v0 java.lang.Object), (r9v10 java.lang.Object) binds: [B:79:0x016a, B:77:0x0167] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg, Function2 function2) throws Throwable {
        C22613AoX c22613AoXA00;
        Object c27564Cxf;
        Object obj;
        Object obj2;
        C74783br c74783br;
        C22389Akp c22389Akp;
        C74783br c74783br2;
        C22389Akp c22389Akp2;
        C74783br c74783br3;
        Function2 l74;
        int i;
        Object objInvoke;
        Function2 function22 = function2;
        if (C22613AoX.A03(3, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i2 = c22613AoXA00.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        try {
            try {
                try {
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            th = th;
        }
        switch (c22613AoXA00.A00) {
            case 0:
                C0AX.A01(objA00);
                if (this instanceof C23223AzH) {
                    c27564Cxf = new C27564Cxf();
                    try {
                        Function2 function23 = ((C23223AzH) this).A00;
                        c22613AoXA00.A01 = function22;
                        c22613AoXA00.A02 = c27564Cxf;
                        c22613AoXA00.A00 = 1;
                        objA00 = function23.invoke(c27564Cxf, c22613AoXA00);
                        if (objA00 == c0ay) {
                            return c0ay;
                        }
                        c22613AoXA00.A01 = c27564Cxf;
                        c22613AoXA00.A02 = null;
                        c22613AoXA00.A00 = 2;
                        objA00 = function22.invoke(objA00, c22613AoXA00);
                        if (objA00 == c0ay) {
                            return c0ay;
                        }
                        c74783br3 = C74783br.A00;
                        l74 = new C44832L7p(c27564Cxf, null, 34);
                        c22613AoXA00.A01 = objA00;
                        i = 4;
                        c22613AoXA00.A00 = i;
                        return AbstractC42681u7.A00(c22613AoXA00, c74783br3, l74) == c0ay ? c0ay : objA00;
                    } catch (Throwable th2) {
                        th = th2;
                        C74783br c74783br4 = C74783br.A00;
                        L74 l742 = new L74(c27564Cxf, th, null, 39);
                        c22613AoXA00.A01 = null;
                        c22613AoXA00.A02 = null;
                        c22613AoXA00.A00 = 3;
                        objA00 = AbstractC42681u7.A00(c22613AoXA00, c74783br4, l742);
                        if (objA00 == c0ay) {
                            return c0ay;
                        }
                        throw ((Throwable) objA00);
                    }
                }
                if (!(this instanceof C23222AzG)) {
                    throw C18N.A16();
                }
                C23222AzG c23222AzG = (C23222AzG) this;
                Function1 function1 = c23222AzG.A00;
                obj2 = c23222AzG.A01;
                C74783br c74783br5 = C74783br.A00;
                C44832L7p c44832L7p = new C44832L7p(function1, null, 33);
                c22613AoXA00.A01 = function22;
                c22613AoXA00.A02 = obj2;
                c22613AoXA00.A00 = 5;
                objA00 = AbstractC42681u7.A00(c22613AoXA00, c74783br5, c44832L7p);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                try {
                    c22613AoXA00.A01 = obj2;
                    c22613AoXA00.A02 = objA00;
                    c22613AoXA00.A00 = 6;
                    objInvoke = function22.invoke(objA00, c22613AoXA00);
                    if (objInvoke != c0ay) {
                        obj = objA00;
                        objA00 = objInvoke;
                        c74783br3 = C74783br.A00;
                        l74 = new L74(obj2, obj, null, 38);
                        c22613AoXA00.A01 = objA00;
                        c22613AoXA00.A02 = null;
                        i = 9;
                        c22613AoXA00.A00 = i;
                        if (AbstractC42681u7.A00(c22613AoXA00, c74783br3, l74) == c0ay) {
                        }
                    }
                } catch (CancellationException e) {
                    e = e;
                    c74783br2 = C74783br.A00;
                    c22389Akp2 = new C22389Akp(obj2, e, objA00, (InterfaceC09350Kg) null, 22);
                    c22613AoXA00.A01 = e;
                    c22613AoXA00.A02 = null;
                    c22613AoXA00.A00 = 7;
                    if (AbstractC42681u7.A00(c22613AoXA00, c74783br2, c22389Akp2) != c0ay) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = objA00;
                    Ma7.A00(th);
                    c74783br = C74783br.A00;
                    c22389Akp = new C22389Akp(th, obj2, obj, (InterfaceC09350Kg) null, 23);
                    c22613AoXA00.A01 = th;
                    c22613AoXA00.A02 = null;
                    c22613AoXA00.A00 = 8;
                    if (AbstractC42681u7.A00(c22613AoXA00, c74783br, c22389Akp) != c0ay) {
                    }
                }
                break;
            case 1:
                c27564Cxf = c22613AoXA00.A02;
                function22 = (Function2) c22613AoXA00.A01;
                C0AX.A01(objA00);
                c22613AoXA00.A01 = c27564Cxf;
                c22613AoXA00.A02 = null;
                c22613AoXA00.A00 = 2;
                objA00 = function22.invoke(objA00, c22613AoXA00);
                if (objA00 == c0ay) {
                }
                c74783br3 = C74783br.A00;
                l74 = new C44832L7p(c27564Cxf, null, 34);
                c22613AoXA00.A01 = objA00;
                i = 4;
                c22613AoXA00.A00 = i;
                if (AbstractC42681u7.A00(c22613AoXA00, c74783br3, l74) == c0ay) {
                }
                break;
            case 2:
                c27564Cxf = c22613AoXA00.A01;
                C0AX.A01(objA00);
                c74783br3 = C74783br.A00;
                l74 = new C44832L7p(c27564Cxf, null, 34);
                c22613AoXA00.A01 = objA00;
                i = 4;
                c22613AoXA00.A00 = i;
                if (AbstractC42681u7.A00(c22613AoXA00, c74783br3, l74) == c0ay) {
                }
                break;
            case 3:
                C0AX.A01(objA00);
                throw ((Throwable) objA00);
            case 4:
            case 9:
                Object obj3 = c22613AoXA00.A01;
                C0AX.A01(objA00);
                return obj3;
            case 5:
                obj2 = c22613AoXA00.A02;
                function22 = (Function2) c22613AoXA00.A01;
                C0AX.A01(objA00);
                c22613AoXA00.A01 = obj2;
                c22613AoXA00.A02 = objA00;
                c22613AoXA00.A00 = 6;
                objInvoke = function22.invoke(objA00, c22613AoXA00);
                if (objInvoke != c0ay) {
                }
            case 6:
                obj = c22613AoXA00.A02;
                obj2 = c22613AoXA00.A01;
                try {
                    C0AX.A01(objA00);
                    c74783br3 = C74783br.A00;
                    l74 = new L74(obj2, obj, null, 38);
                    c22613AoXA00.A01 = objA00;
                    c22613AoXA00.A02 = null;
                    i = 9;
                    c22613AoXA00.A00 = i;
                    if (AbstractC42681u7.A00(c22613AoXA00, c74783br3, l74) == c0ay) {
                    }
                } catch (CancellationException e2) {
                    e = e2;
                    objA00 = obj;
                    c74783br2 = C74783br.A00;
                    c22389Akp2 = new C22389Akp(obj2, e, objA00, (InterfaceC09350Kg) null, 22);
                    c22613AoXA00.A01 = e;
                    c22613AoXA00.A02 = null;
                    c22613AoXA00.A00 = 7;
                    if (AbstractC42681u7.A00(c22613AoXA00, c74783br2, c22389Akp2) != c0ay) {
                        return c0ay;
                    }
                    throw e;
                } catch (Throwable th4) {
                    th = th4;
                    Ma7.A00(th);
                    c74783br = C74783br.A00;
                    c22389Akp = new C22389Akp(th, obj2, obj, (InterfaceC09350Kg) null, 23);
                    c22613AoXA00.A01 = th;
                    c22613AoXA00.A02 = null;
                    c22613AoXA00.A00 = 8;
                    if (AbstractC42681u7.A00(c22613AoXA00, c74783br, c22389Akp) != c0ay) {
                        return c0ay;
                    }
                    throw th;
                }
                break;
            case 7:
                Throwable th5 = (Throwable) c22613AoXA00.A01;
                C0AX.A01(objA00);
                throw th5;
            case 8:
                Throwable th6 = (Throwable) c22613AoXA00.A01;
                C0AX.A01(objA00);
                throw th6;
            case 10:
            case 12:
                C0AX.A01(objA00);
            case 11:
                Function2 function24 = (Function2) c22613AoXA00.A01;
                C0AX.A01(objA00);
                c22613AoXA00.A01 = null;
                c22613AoXA00.A00 = 12;
                Object objA002 = ((AbstractC27424Cur) objA00).A00(c22613AoXA00, function24);
                return objA002 == c0ay ? c0ay : objA002;
            default:
                throw AnonymousClass001.A0N();
        }
    }
}
