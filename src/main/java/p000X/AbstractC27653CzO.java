package p000X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.CzO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27653CzO {
    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0055 -> B:22:0x005b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(CP7 cp7, Throwable th, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        Iterator it;
        Object objA0u;
        Object obj;
        Object obj2;
        if (C22613AoX.A03(4, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(interfaceC09350Kg);
            }
        }
        Object obj3 = c22613AoX.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        if (i2 == 0) {
            C0AX.A01(obj3);
            it = list.iterator();
            obj = cp7;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            th = (Throwable) c22613AoX.A03;
            it = (Iterator) c22613AoX.A02;
            Object obj4 = c22613AoX.A01;
            try {
                C0AX.A01(obj3);
                obj4 = obj4;
            } catch (Throwable th2) {
                objA0u = AbstractC22352AkD.A0u(th2);
                obj2 = obj4;
            }
            objA0u = C0Es.A00;
            obj2 = obj4;
            Throwable thA00 = C0AW.A00(objA0u);
            obj = obj2;
            if (thA00 != null) {
                if (th != null) {
                    AbstractC22810u3.A01(th, thA00);
                    obj = obj2;
                } else {
                    th = thA00;
                    obj = obj2;
                }
            }
            if (it.hasNext()) {
                Function2 function2 = (Function2) it.next();
                c22613AoX.A01 = obj;
                c22613AoX.A02 = it;
                c22613AoX.A03 = th;
                c22613AoX.A00 = 1;
                Object objInvoke = function2.invoke(obj, c22613AoX);
                obj4 = obj;
                if (objInvoke == c0ay) {
                    return c0ay;
                }
                objA0u = C0Es.A00;
                obj2 = obj4;
                Throwable thA002 = C0AW.A00(objA0u);
                obj = obj2;
                if (thA002 != null) {
                }
                if (it.hasNext()) {
                    return th;
                }
            }
        }
    }

    public static final Object A01(InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        C23223AzH c23223AzH = new C23223AzH();
        c23223AzH.A00 = function2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23223AzH.A00(interfaceC09350Kg, C29062DmX.A00);
    }
}
