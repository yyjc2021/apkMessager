package p000X;

/* renamed from: X.68L, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C68L implements C68G {
    public static final C68L A00 = new C68L();
    public static final InterfaceC21907AcR A01 = C68M.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        String string;
        if (c6dj == 0) {
            return null;
        }
        ECS ecs = (ECS) c6dj;
        if (ecs.mResultSet.getCount() == 0 || c6dj.AZp(0) != 7 || (string = ecs.mResultSet.getString(0, 79)) == null || AbstractC18130li.A0Q(string)) {
            return null;
        }
        return new C9IO(string, 4);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
