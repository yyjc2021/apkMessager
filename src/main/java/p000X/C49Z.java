package p000X;

import java.util.Set;

/* renamed from: X.49Z, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C49Z {
    public Object A02(Class cls) {
        C4LU c4luA04 = A04(cls);
        if (c4luA04 == null) {
            return null;
        }
        return c4luA04.get();
    }

    public Set A03(Class cls) {
        return (Set) A05(cls).get();
    }

    public abstract C4LU A04(Class cls);

    public abstract C4LU A05(Class cls);
}
