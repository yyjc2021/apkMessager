package p000X;

/* renamed from: X.69h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1298269h implements C68G {
    public static final C1298269h A00 = new C1298269h();
    public static final InterfaceC21907AcR A01 = C1298369i.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        String strBA6;
        String strBA8;
        C24750yX.A0G(interfaceC165077nI, 1);
        Integer numBAD = interfaceC165077nI.BAD(i);
        if (numBAD == null || numBAD.intValue() != 1 || (strBA6 = interfaceC165077nI.BA6(i)) == null || (strBA8 = interfaceC165077nI.BA8(i)) == null) {
            return null;
        }
        return new C6m0(strBA6, strBA8, !interfaceC165077nI.Baa(i));
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
