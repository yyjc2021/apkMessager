package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.THe, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58461THe {
    public static final C59874Tz5 A00(InterfaceC10960Sg interfaceC10960Sg, Object obj, int i) {
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Object objA0G = C11000Sk.A0G(c11000Sk);
        Object obj2 = objA0G;
        if (objA0G == C10950Sf.A00) {
            C59874Tz5 c59874Tz5 = new C59874Tz5();
            c59874Tz5.A00 = i;
            c59874Tz5.A04 = true;
            c59874Tz5.A02 = obj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C11000Sk.A0n(c11000Sk, c59874Tz5);
            obj2 = c59874Tz5;
        }
        C59874Tz5 c59874Tz52 = (C59874Tz5) obj2;
        if (!C24750yX.areEqual(c59874Tz52.A02, obj)) {
            boolean zA1T = AnonymousClass001.A1T(c59874Tz52.A02);
            c59874Tz52.A02 = obj;
            if (!zA1T && c59874Tz52.A04) {
                U60 u60 = c59874Tz52.A01;
                if (u60 != null) {
                    C58610TZj c58610TZj = (C58610TZj) u60;
                    U98 u98 = c58610TZj.A05;
                    if (u98 != null) {
                        u98.BUW(c58610TZj, null);
                    }
                    c59874Tz52.A01 = null;
                }
                List list = c59874Tz52.A03;
                if (list != null) {
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        C58610TZj c58610TZj2 = (C58610TZj) ((U60) list.get(i2));
                        U98 u982 = c58610TZj2.A05;
                        if (u982 != null) {
                            u982.BUW(c58610TZj2, null);
                        }
                    }
                    list.clear();
                }
            }
        }
        return c59874Tz52;
    }

    @NeverInline
    public static final C59874Tz5 A01(Object obj, int i, boolean z) {
        C59874Tz5 c59874Tz5 = new C59874Tz5();
        c59874Tz5.A00 = i;
        c59874Tz5.A04 = z;
        c59874Tz5.A02 = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59874Tz5;
    }
}
