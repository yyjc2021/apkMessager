package p000X;

/* renamed from: X.6RR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6RR implements C68G {
    public static final C6RR A00 = new C6RR();
    public static final InterfaceC21907AcR A01 = C6RS.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        Integer num;
        String strA00 = AbstractC134236Rx.A00(c6dj != 0 ? ((ECS) c6dj).mResultSet.getNullableInteger(0, 153) : null);
        if (!C24750yX.areEqual(strA00, "DXMA_LIVE") && !C24750yX.areEqual(strA00, "DXMA_LIVE_ENDED")) {
            return null;
        }
        Integer nullableInteger = c6dj != 0 ? ((ECS) c6dj).mResultSet.getNullableInteger(0, 196) : null;
        Integer[] numArrA00 = C0RG.A00(4);
        int length = numArrA00.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                num = C0RG.A00;
                break;
            }
            num = numArrA00[i2];
            int iA00 = AbstractC139906gg.A00(num);
            if (nullableInteger != null && iA00 == nullableInteger.intValue()) {
                break;
            }
            i2++;
        }
        if (AbstractC139906gg.A01(num) == EnumC142696ls.VERIFIED_FOOTER) {
            return C159707eF.A00;
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
