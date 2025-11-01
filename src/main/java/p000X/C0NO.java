package p000X;

import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.0NO */
/* loaded from: classes.dex */
public abstract class C0NO {
    public static final Map A0I(Map map, Function1 function1) {
        C24750yX.A0G(map, 0);
        if (map instanceof C10570Qk) {
            return A0I(((C10570Qk) map).A00, function1);
        }
        C10570Qk c10570Qk = new C10570Qk();
        c10570Qk.A00 = map;
        c10570Qk.A01 = function1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c10570Qk;
    }

    public static final Object A0H(Object obj, Map map) {
        if (map instanceof C10570Qk) {
            C10570Qk c10570Qk = (C10570Qk) map;
            Map map2 = c10570Qk.A00;
            Object obj2 = map2.get(obj);
            return (obj2 != null || map2.containsKey(obj)) ? obj2 : c10570Qk.A01.invoke(obj);
        }
        Object obj3 = map.get(obj);
        if (obj3 != null || map.containsKey(obj)) {
            return obj3;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Key ");
        sbA0k.append(obj);
        throw new NoSuchElementException(AnonymousClass001.A0e(" is missing in the map.", sbA0k));
    }
}
