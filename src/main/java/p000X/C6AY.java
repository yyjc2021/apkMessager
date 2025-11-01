package p000X;

/* renamed from: X.6AY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6AY implements C68G {
    public static final C6AY A00 = new C6AY();
    public static final InterfaceC21907AcR A01 = C6AZ.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        Integer nullableInteger;
        C24750yX.A0G(interfaceC21890AcA, 3);
        ECS ecs = (ECS) interfaceC21890AcA;
        boolean z = false;
        if (ecs.mResultSet.getCount() == 2) {
            int count = ecs.mResultSet.getCount();
            boolean z2 = false;
            for (int i2 = 0; i2 < count; i2++) {
                if (!ecs.mResultSet.getBoolean(i2, 27) && (nullableInteger = ecs.mResultSet.getNullableInteger(i2, 24)) != null && nullableInteger.intValue() == 4) {
                    z2 = true;
                }
            }
            z = z2;
        }
        return new C130746Dc(z);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
