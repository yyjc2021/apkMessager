package p000X;

/* renamed from: X.6RJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6RJ implements C68G {
    public static final C6RJ A00 = new C6RJ();
    public static final InterfaceC21907AcR A01 = C6RK.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        if (c6dj == 0) {
            return null;
        }
        ECS ecs = (ECS) c6dj;
        if (ecs.mResultSet.getCount() == 0 || c6dj.AZp(0) != 5) {
            return null;
        }
        Long nullableLong = ecs.mResultSet.getNullableLong(0, 213);
        String string = ecs.mResultSet.getString(0, 208);
        String string2 = ecs.mResultSet.getString(0, 209);
        String string3 = ecs.mResultSet.getString(0, 210);
        String string4 = ecs.mResultSet.getString(0, 211);
        String string5 = ecs.mResultSet.getString(0, 212);
        if (string == null || string.length() == 0 || string2 == null || string2.length() == 0 || string3 == null || string3.length() == 0 || string4 == null || string4.length() == 0 || string5 == null || string5.length() == 0) {
            return null;
        }
        return new C8AL(nullableLong, string, string2, string3, string4, string5);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
