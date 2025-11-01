package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.6Wc */
/* loaded from: classes4.dex */
public final class C135326Wc implements AnonymousClass448 {
    public static final Map A00;

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put(AbstractC135336Wd.class, 15);
        builder.put(C135236Vt.class, 13);
        builder.put(C135346We.class, 12);
        builder.put(C6WZ.class, 8);
        builder.put(C135356Wf.class, 4);
        builder.put(AbstractC135366Wg.class, 2);
        builder.put(C40261pM.class, 1);
        A00 = builder.build();
    }

    @Override // p000X.AnonymousClass448
    public int AbB(Class cls) {
        while (true) {
            AnonymousClass066.A00(cls);
            for (Class<?> cls2 : cls.getInterfaces()) {
                if (AnonymousClass482.class.equals(cls2)) {
                    throw AnonymousClass001.A0P("No priority for banner class");
                }
            }
            Map map = A00;
            if (map.containsKey(cls)) {
                Object obj = map.get(cls);
                AnonymousClass066.A00(obj);
                return AnonymousClass001.A01(obj);
            }
            cls = cls.getSuperclass();
        }
    }
}
