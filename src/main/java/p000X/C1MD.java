package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Method;

/* renamed from: X.1MD */
/* loaded from: classes2.dex */
public final class C1MD {
    public Method A00;
    public final String A01;
    public final boolean A02;
    public final Class[] A03;
    public final /* synthetic */ C1MC A04;

    public C1MD(C1MC c1mc, String str, Class[] clsArr, boolean z) {
        this.A04 = c1mc;
        this.A01 = str;
        this.A02 = z;
        this.A03 = clsArr;
    }

    @NeverInline
    public int A00(Object[] objArr, Object obj) {
        Method method = this.A00;
        Object objInvoke = null;
        if (method == null || obj == null) {
            return -1;
        }
        try {
            objInvoke = method.invoke(obj, objArr);
        } catch (Exception unused) {
        }
        if (objInvoke == null) {
            return -1;
        }
        try {
            return ((Integer) Integer.class.cast(objInvoke)).intValue();
        } catch (Exception unused2) {
            return -1;
        }
    }
}
