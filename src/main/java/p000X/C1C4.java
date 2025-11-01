package p000X;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1C4 */
/* loaded from: classes2.dex */
public abstract class C1C4 {
    public static int A00(int oldCapacity, int minCapacity) {
        if (minCapacity < 0) {
            throw AnonymousClass001.A0L("cannot store more than Integer.MAX_VALUE elements");
        }
        if (minCapacity <= oldCapacity) {
            return oldCapacity;
        }
        int i = oldCapacity + (oldCapacity >> 1) + 1;
        if (i >= minCapacity) {
            return i;
        }
        int iHighestOneBit = Integer.highestOneBit(minCapacity - 1) << 1;
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public static ImmutableList A01(ImmutableList.Builder builder) {
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public static ImmutableList A02(ImmutableList.Builder builder, Iterable iterable) {
        builder.addAll(iterable);
        return builder.build();
    }

    @NeverInline
    public static void A03(ImmutableList.Builder builder, int i) {
        builder.add((Object) Integer.valueOf(i));
    }

    public abstract C1C4 add(Object element);

    public C1C4 add(Object... elements) {
        for (Object obj : elements) {
            add(obj);
        }
        return this;
    }

    public abstract ImmutableCollection build();
}
