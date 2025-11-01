package p000X;

/* renamed from: X.ALy, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21418ALy implements C68G {
    public static final C21418ALy A00 = new C21418ALy();
    public static final InterfaceC21907AcR A01 = C142596li.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        String strA00 = AbstractC134236Rx.A00(c6dj != 0 ? ((ECS) c6dj).mResultSet.getNullableInteger(0, 153) : null);
        if (C24750yX.areEqual(strA00, "DXMA_LIVE") || C24750yX.areEqual(strA00, "DXMA_LIVE_ENDED")) {
            return new C186248pg(C24750yX.areEqual(strA00, "DXMA_LIVE"), 1);
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
