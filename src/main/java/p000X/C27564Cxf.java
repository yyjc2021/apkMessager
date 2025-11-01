package p000X;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Cxf */
/* loaded from: classes6.dex */
public final class C27564Cxf {
    public final AtomicReference A00 = new AtomicReference(C17700kr.A00);

    /* JADX WARN: Removed duplicated region for block: B:54:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(AbstractC27424Cur abstractC27424Cur, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        Object objA00;
        Object obj;
        Object objA002;
        Object obj2 = abstractC27424Cur;
        if (C22613AoX.A03(5, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 5);
            }
        }
        Object obj3 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        switch (c22613AoXA00.A00) {
            case 0:
                C0AX.A01(obj3);
                if (abstractC27424Cur instanceof C23223AzH) {
                    Function2 function2 = ((C23223AzH) obj2).A00;
                    c22613AoXA00.A00 = 1;
                    objA00 = function2.invoke(this, c22613AoXA00);
                    return objA00 != c0ay ? c0ay : objA00;
                }
                if (!(abstractC27424Cur instanceof C23222AzG)) {
                    throw C18N.A16();
                }
                C74783br c74783br = C74783br.A00;
                L74 l74 = new L74(this, abstractC27424Cur, null, 40);
                c22613AoXA00.A01 = this;
                c22613AoXA00.A02 = abstractC27424Cur;
                c22613AoXA00.A00 = 2;
                objA002 = AbstractC42681u7.A00(c22613AoXA00, c74783br, l74);
                if (objA002 != c0ay) {
                    obj = this;
                    C74783br c74783br2 = C74783br.A00;
                    C22684Apk c22684Apk = new C22684Apk(obj, objA002, obj2, null, 5);
                    C22613AoX.A01(objA002, null, c22613AoXA00, 5);
                    return AbstractC42681u7.A00(c22613AoXA00, c74783br2, c22684Apk) != c0ay ? c0ay : objA002;
                }
            case 1:
            case 6:
            case 8:
                C0AX.A01(obj3);
                return obj3;
            case 2:
                obj2 = c22613AoXA00.A02;
                obj = c22613AoXA00.A01;
                C0AX.A01(obj3);
                objA002 = obj3;
                C74783br c74783br22 = C74783br.A00;
                C22684Apk c22684Apk2 = new C22684Apk(obj, objA002, obj2, null, 5);
                C22613AoX.A01(objA002, null, c22613AoXA00, 5);
                if (AbstractC42681u7.A00(c22613AoXA00, c74783br22, c22684Apk2) != c0ay) {
                }
                break;
            case 3:
            case 4:
                Throwable th = (Throwable) c22613AoXA00.A01;
                try {
                    C0AX.A01(obj3);
                    throw th;
                } catch (Throwable th2) {
                    Ma7.A00(th2);
                    AbstractC22810u3.A01(th, th2);
                    throw th;
                }
            case 5:
                Object obj4 = c22613AoXA00.A01;
                C0AX.A01(obj3);
                return obj4;
            case 7:
                C27564Cxf c27564Cxf = (C27564Cxf) c22613AoXA00.A01;
                C0AX.A01(obj3);
                c22613AoXA00.A01 = null;
                c22613AoXA00.A00 = 8;
                objA00 = c27564Cxf.A00((AbstractC27424Cur) obj3, c22613AoXA00);
                if (objA00 != c0ay) {
                }
                break;
            default:
                throw AnonymousClass001.A0N();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A01(InterfaceC09350Kg interfaceC09350Kg, Function2 function2, Function3 function3) {
        C22613AoX c22613AoXA00;
        Object objA00;
        Object obj;
        Object obj2 = function3;
        if (C22613AoX.A03(6, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 6);
            }
        }
        Object obj3 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj3);
            C74783br c74783br = C74783br.A00;
            C22389Akp c22389Akp = new C22389Akp(this, obj2, function2, (InterfaceC09350Kg) null, 25);
            C22613AoX.A01(this, obj2, c22613AoXA00, 1);
            objA00 = AbstractC42681u7.A00(c22613AoXA00, c74783br, c22389Akp);
            if (objA00 != c0ay) {
                obj = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                if (i2 != 4) {
                    throw AnonymousClass001.A0N();
                }
                Object obj4 = c22613AoXA00.A01;
                C0AX.A01(obj3);
                return obj4;
            }
            Throwable th = (Throwable) c22613AoXA00.A01;
            try {
                C0AX.A01(obj3);
                throw th;
            } catch (Throwable th2) {
                Ma7.A00(th2);
                AbstractC22810u3.A01(th, th2);
                throw th;
            }
        }
        obj2 = c22613AoXA00.A02;
        obj = c22613AoXA00.A01;
        C0AX.A01(obj3);
        objA00 = obj3;
        C74783br c74783br2 = C74783br.A00;
        C22684Apk c22684Apk = new C22684Apk(obj, objA00, obj2, null, 6);
        C22613AoX.A01(objA00, null, c22613AoXA00, 4);
        return AbstractC42681u7.A00(c22613AoXA00, c74783br2, c22684Apk) == c0ay ? c0ay : objA00;
    }
}
