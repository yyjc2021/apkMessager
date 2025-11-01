package p000X;

/* renamed from: X.6RT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6RT implements C68G {
    public static final C6RT A00 = new C6RT();
    public static final InterfaceC21907AcR A01 = C6RU.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        boolean z = false;
        if (c6dj != 0 && ((ECS) c6dj).mResultSet.getCount() > 0 && c6dj.AZp(0) == 7) {
            z = true;
        }
        if (!z) {
            return null;
        }
        String strA00 = AbstractC134236Rx.A00(c6dj != 0 ? ((ECS) c6dj).mResultSet.getNullableInteger(0, 153) : null);
        if (!C24750yX.areEqual(strA00, "DXMA_LIVE") && !C24750yX.areEqual(strA00, "DXMA_LIVE_ENDED")) {
            return null;
        }
        C134166Rq c134166RqA0f = AbstractC93754aD.A0f();
        if (c6dj == 0) {
            throw AnonymousClass001.A0O();
        }
        if (c134166RqA0f.A04(c6dj, 0) == null) {
            return C159717eG.A00;
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
