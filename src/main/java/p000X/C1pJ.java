package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.1pJ */
/* loaded from: classes2.dex */
public final class C1pJ implements AnonymousClass448 {
    public static final Map A00;

    static {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put(C40241pK.class, 6);
        builder.put(C40251pL.class, 5);
        builder.put(C40261pM.class, 4);
        builder.put(C40271pN.class, 3);
        builder.put(C40281pO.class, 2);
        A00 = builder.build();
    }

    @Override // p000X.AnonymousClass448
    public int AbB(Class cls) {
        Number numberA0m = C18N.A0m(cls, A00);
        if (numberA0m == null) {
            return -1;
        }
        return numberA0m.intValue();
    }
}
