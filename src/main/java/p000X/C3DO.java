package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.3DO */
/* loaded from: classes2.dex */
public abstract class C3DO {
    @NeverInline
    public static final C3La A00(int i) {
        C18N.A1T(C18O.A1T(i));
        C3La c3La = new C3La();
        c3La.A00 = 0;
        c3La.A01 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3La;
    }
}
