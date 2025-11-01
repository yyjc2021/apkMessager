package p000X;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.EnumSet;

/* loaded from: classes10.dex */
public final class RF1 implements InterfaceC55757Ro1 {

    /* renamed from: $t */
    public final int f3199$t;
    public final Object A00;

    public RF1(Object obj, int i) {
        this.f3199$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55757Ro1
    public Object AHq() {
        switch (this.f3199$t) {
            case 0:
                Type type = (Type) this.A00;
                if (!(type instanceof ParameterizedType)) {
                    throw new C51981PQq(AbstractC93744aC.A0u("Invalid EnumSet type: ", type));
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new C51981PQq(AbstractC93744aC.A0u("Invalid EnumSet type: ", type));
            case 1:
                Type type3 = (Type) this.A00;
                if (!(type3 instanceof ParameterizedType)) {
                    throw new C51981PQq(AbstractC93744aC.A0u("Invalid EnumMap type: ", type3));
                }
                Type type4 = ((ParameterizedType) type3).getActualTypeArguments()[0];
                if (type4 instanceof Class) {
                    return new EnumMap((Class) type4);
                }
                throw new C51981PQq(AbstractC93744aC.A0u("Invalid EnumMap type: ", type3));
            default:
                try {
                    return ((Constructor) this.A00).newInstance(null);
                } catch (IllegalAccessException e) {
                    PlL plL = AbstractC54006Qle.A00;
                    throw C18N.A0r("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
                } catch (InstantiationException e2) {
                    throw C18N.A0r(AbstractC10760Rg.A0k("Failed to invoke constructor '", AbstractC54006Qle.A01((Constructor) this.A00), "' with no args"), e2);
                } catch (InvocationTargetException e3) {
                    throw C18N.A0r(AbstractC10760Rg.A0k("Failed to invoke constructor '", AbstractC54006Qle.A01((Constructor) this.A00), "' with no args"), e3.getCause());
                }
        }
    }
}
