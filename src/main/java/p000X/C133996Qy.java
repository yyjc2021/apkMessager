package p000X;

/* renamed from: X.6Qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133996Qy implements C68G {
    public static final C133996Qy A00 = new C133996Qy();
    public static final InterfaceC21907AcR A01 = C134006Qz.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        Integer nullableInteger;
        C24750yX.A0G(c186328po, 0);
        C24750yX.A0G(interfaceC165077nI, 1);
        C24750yX.A0G(interfaceC21890AcA, 3);
        C24750yX.A0G(interfaceC161537hH, 4);
        C24750yX.A0G(interfaceC163177k1, 5);
        C24750yX.A0G(c6d4, 6);
        if (c6dj == 0) {
            return null;
        }
        ECS ecs = (ECS) c6dj;
        if (ecs.mResultSet.getCount() == 0 || c6dj.AZp(0) != 7 || (nullableInteger = ecs.mResultSet.getNullableInteger(0, 38)) == null || nullableInteger.intValue() != 10) {
            return null;
        }
        Long nullableLong = ecs.mResultSet.getNullableLong(0, 146);
        Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(0, 155);
        Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(0, 147);
        String string = ecs.mResultSet.getString(0, 141);
        Long nullableLong2 = ecs.mResultSet.getNullableLong(0, 145);
        return new C9IM(nullableBoolean, nullableInteger2, nullableLong, string, AbstractC93744aC.A0o(ecs, 0), ecs.mResultSet.getString(0, 144), nullableLong2 != null ? (int) nullableLong2.longValue() : 0);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
