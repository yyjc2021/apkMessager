package p000X;

/* renamed from: X.6Qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133956Qu implements C68G {
    public static final C133956Qu A00 = new C133956Qu();
    public static final InterfaceC21907AcR A01 = C133966Qv.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        Long nullableLong;
        if (c6dj == 0) {
            return null;
        }
        ECS ecs = (ECS) c6dj;
        if (ecs.mResultSet.getCount() == 0 || c6dj.AZp(0) != 7 || (nullableLong = ecs.mResultSet.getNullableLong(0, 214)) == null) {
            return null;
        }
        return new BWP(nullableLong.longValue(), ecs.mResultSet.getNullableLong(0, 216));
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
