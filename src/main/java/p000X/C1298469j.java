package p000X;

/* renamed from: X.69j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1298469j implements C68G {
    public static final C1298469j A00 = new C1298469j();
    public static final InterfaceC21907AcR A01 = C1298569k.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        C24750yX.A0G(interfaceC165077nI, 1);
        if (c6dj == 0) {
            return null;
        }
        String strBIV = interfaceC165077nI.BIV(i);
        if (strBIV == null) {
            strBIV = "";
        }
        String string = AbstractC18130li.A0A(strBIV).toString();
        if (string.length() <= 0 || ((ECS) c6dj).mResultSet.getCount() <= 0) {
            return null;
        }
        return new C186288pk(string, 2);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
