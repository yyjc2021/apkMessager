package p000X;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import redex.C$StoreFenceHelper;

/* renamed from: X.MwH */
/* loaded from: classes9.dex */
public final class C48221MwH {
    public final void A00(MOK mok) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objNewProxyInstance;
        if (C18P.A1Z(AbstractC47623MlS.A04)) {
            if (mok != null) {
                C0K4 c0k4 = AbstractC47623MlS.A02;
                ClassLoader classLoader = ((Class) c0k4.getValue()).getClassLoader();
                Class[] clsArr = {(Class) c0k4.getValue()};
                OGQ ogq = new OGQ();
                ogq.A00 = mok;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objNewProxyInstance = Proxy.newProxyInstance(classLoader, clsArr, ogq);
            } else {
                objNewProxyInstance = null;
            }
            try {
                ((Method) AbstractC47623MlS.A03.getValue()).invoke(null, objNewProxyInstance);
            } catch (Exception unused) {
            }
        }
    }
}
