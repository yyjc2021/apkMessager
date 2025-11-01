package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.DzF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29834DzF extends C0RQ implements Function1 {
    public static final C29834DzF A00 = new C29834DzF();

    public C29834DzF() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        long jA06;
        ECS ecs = (ECS) obj;
        if (ecs != null) {
            z = ecs.mResultSet.getBoolean(0, 2);
            jA06 = AbstractC22353AkE.A06(ecs);
        } else {
            z = false;
            jA06 = 0;
        }
        return new BR2(jA06, 0, z);
    }
}
