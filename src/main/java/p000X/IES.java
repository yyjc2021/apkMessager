package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class IES extends AbstractC878046y {
    @NeverInline
    public static final C48261MyD A00(Object obj) {
        Context contextA0C = AbstractC165647oU.A0C(obj);
        C48261MyD c48261MyD = new C48261MyD();
        c48261MyD.A00 = contextA0C;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c48261MyD;
    }
}
