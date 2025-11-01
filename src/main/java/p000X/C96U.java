package p000X;

import com.facebook.litho.ComponentsSystrace;

/* renamed from: X.96U, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C96U {
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C96O A00(C96J c96j, C178458aD c178458aD, EnumC179498c9 enumC179498c9) {
        boolean z;
        try {
            ComponentsSystrace.A01("getOutline");
            boolean z2 = c178458aD.A0B;
            boolean z3 = c178458aD.A03;
            Integer num = c178458aD.A02;
            boolean zA00 = C8ZE.A00(num);
            boolean zA01 = C8ZE.A01(num);
            if (!z3 || c178458aD.A0G) {
                z = zA00;
            }
            EnumC179518cB enumC179518cBA00 = AbstractC179508cA.A00(zA01, z);
            C24750yX.A0G(enumC179518cBA00, 1);
            return c96j.A00(enumC179518cBA00, enumC179498c9, z2, true, true, true, true);
        } finally {
            ComponentsSystrace.A00();
        }
    }
}
