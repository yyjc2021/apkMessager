package p000X;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: X.0wB */
/* loaded from: classes.dex */
public abstract class AbstractC23840wB {
    public static final C0w5 A00;

    static {
        C0w5 c0w5 = null;
        try {
            c0w5 = (C0w5) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c0w5 == null) {
            c0w5 = new C0w5();
        }
        A00 = c0w5;
    }

    public static C23500vC A00(Class cls) {
        return C0w5.A01(Collections.emptyList(), new C08O(cls));
    }

    public static C23500vC A01(C21190rF c21190rF) {
        return C0w5.A01(Collections.singletonList(c21190rF), new C08O(List.class));
    }

    public static C23500vC A02(C21190rF c21190rF, C21190rF c21190rF2) {
        return C0w5.A01(Arrays.asList(c21190rF, c21190rF2), new C08O(Map.class));
    }
}
