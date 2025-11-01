package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.3yE */
/* loaded from: classes3.dex */
public abstract class AbstractC85313yE {
    /* JADX WARN: Removed duplicated region for block: B:44:0x000d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(InterfaceC09350Kg interfaceC09350Kg, Function0 function0, C4KY c4ky) {
        boolean z;
        C4M9 c4m9;
        if (interfaceC09350Kg instanceof C4M9) {
            z = ((C4M9) interfaceC09350Kg).f340$t == 1;
        }
        if (z) {
            c4m9 = (C4M9) interfaceC09350Kg;
            int i = c4m9.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4m9.A00 = i - Integer.MIN_VALUE;
            } else {
                c4m9 = new C4M9(interfaceC09350Kg);
            }
        }
        Object obj = c4m9.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c4m9.A00;
        try {
            if (i2 == 0) {
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                if (c4m9.getContext().get(InterfaceC880948m.A00) != c4ky) {
                    throw AnonymousClass001.A0P("awaitClose() can only be invoked from the producer context");
                }
                c4m9.A01 = c4ky;
                c4m9.A02 = function0;
                c4m9.A00 = 1;
                String str = C42811uK.__redex_internal_original_name;
                C42811uK c42811uK = new C42811uK(1, C0AV.A02(c4m9));
                c42811uK.A0G();
                c4ky.BUt(new C22453Alt(c42811uK, 6));
                if (c42811uK.A0F() == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                function0 = (Function0) c4m9.A02;
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
            }
            function0.invoke();
            return C0Es.A00;
        } catch (Throwable th) {
            function0.invoke();
            throw th;
        }
    }

    public static final C43151uw A01(InterfaceC09530Lf interfaceC09530Lf, Function2 function2, C4D0 c4d0, int i) {
        Integer num = C0RG.A00;
        C43151uw c43151uw = new C43151uw(AbstractC42691u8.A02(interfaceC09530Lf, c4d0), AbstractC43111us.A00(num, i));
        c43151uw.A0X(num, c43151uw, function2);
        return c43151uw;
    }
}
