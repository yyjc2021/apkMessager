package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.4cG */
/* loaded from: classes4.dex */
public abstract class AbstractC94814cG {
    public static C7TJ A00(Object obj) {
        C7TJ c7tj = new C7TJ();
        c7tj.A00 = obj;
        c7tj.A01 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7tj;
    }

    @NeverInline
    public static boolean A01(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }
}
