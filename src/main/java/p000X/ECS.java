package p000X;

import com.facebook.msys.mci.CQLResultSet;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public abstract class ECS {
    public CQLResultSet mResultSet;

    public ECS(CQLResultSet cQLResultSet) {
        this.mResultSet = cQLResultSet;
    }

    public static int A00(ECS ecs, int i, int i2) {
        return ecs.mResultSet.getInteger(i, i2);
    }

    public static long A01(ECS ecs, int i) {
        return ecs.mResultSet.getLong(i, 0);
    }

    @NeverInline
    public static long A02(ECS ecs, int i) {
        return ecs.mResultSet.getLong(i, 2);
    }
}
