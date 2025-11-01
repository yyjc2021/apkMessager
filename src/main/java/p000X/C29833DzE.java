package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.DzE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29833DzE extends C0RQ implements Function1 {
    public static final C29833DzE A00 = new C29833DzE();

    public C29833DzE() {
        super(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[PHI: r4
      0x0021: PHI (r4v2 boolean) = (r4v0 boolean), (r4v3 boolean) binds: [B:9:0x0016, B:7:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        long j;
        Boolean nullableBoolean;
        ECS ecs = (ECS) obj;
        if (ecs == null || (nullableBoolean = ecs.mResultSet.getNullableBoolean(0, 4)) == null) {
            z = true;
            j = ecs == null ? 0L : ecs.mResultSet.getLong(0, 3);
        } else {
            z = false;
            if (nullableBoolean.booleanValue()) {
            }
        }
        return new BR2(j, 0, z);
    }
}
