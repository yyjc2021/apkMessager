package p000X;

/* renamed from: X.6A9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6A9 implements C68G {
    public static final C6A9 A00 = new C6A9();
    public static final InterfaceC21907AcR A01 = C6AA.A00;

    /* JADX WARN: Multi-variable type inference failed */
    public static C6S3 A00(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        C24750yX.A0G(c186328po, 0);
        C24750yX.A0G(interfaceC165077nI, 1);
        C24750yX.A0G(interfaceC21890AcA, 3);
        C24750yX.A0G(interfaceC161537hH, 4);
        C24750yX.A0G(interfaceC163177k1, 5);
        C24750yX.A0G(c6d4, 6);
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() != 0) {
                int iAZp = c6dj.AZp(0);
                if (iAZp != 1 && iAZp != 2 && iAZp != 3 && iAZp != 4 && iAZp != 15) {
                    switch (iAZp) {
                    }
                }
                Long l = c6d4.A0D;
                return new C6S3(Boolean.valueOf(c6d4.A0U), ecs.mResultSet.getNullableInteger(0, 198), Integer.valueOf(interfaceC165077nI.BCy(i)), Integer.valueOf(interfaceC165077nI.getCount() - i), ecs.mResultSet.getNullableInteger(0, 37), Integer.valueOf(c6dj.AZp(0)), l, Long.valueOf(ecs.mResultSet.getLong(0, 168)), ecs.mResultSet.getString(0, 170), ecs.mResultSet.getString(0, 169));
            }
        }
        return null;
    }

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        return A00(c186328po, c6dj, interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, interfaceC163177k1, c6d4, i);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
