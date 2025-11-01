package p000X;

/* renamed from: X.68o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1296368o implements C68G {
    public static final C1296368o A00 = new C1296368o();
    public static final InterfaceC21907AcR A01 = C1296468p.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        C24750yX.A0G(interfaceC165077nI, 1);
        Integer numBON = interfaceC165077nI.BON(i);
        if (numBON == null) {
            return null;
        }
        int iIntValue = numBON.intValue();
        boolean zDLC = interfaceC165077nI.DLC(i);
        Integer num = C0RG.A01;
        return new C143026mR(num, (iIntValue == 0 || iIntValue != 10) ? C0RG.A00 : num, zDLC);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
