package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.7VN, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7VN {
    @NeverInline
    public static final C75p A00(Class cls) {
        C75p c75p = new C75p();
        c75p.A00 = cls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c75p;
    }
}
