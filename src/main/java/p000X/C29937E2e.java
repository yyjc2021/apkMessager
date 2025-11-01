package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.E2e, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29937E2e extends C0RQ implements Function1 {
    public static final C29937E2e A00 = new C29937E2e();

    public C29937E2e() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        if (ecsA0e == null || C18N.A04(ecsA0e) <= 0) {
            return new C46117Lql();
        }
        return new C46117Lql(Long.valueOf(ecsA0e.mResultSet.getLong(0, 3)), AbstractC22357AkI.A0o(ecsA0e, 0), 0, ecsA0e.mResultSet.getBoolean(0, 0), ecsA0e.mResultSet.getBoolean(0, 1));
    }
}
