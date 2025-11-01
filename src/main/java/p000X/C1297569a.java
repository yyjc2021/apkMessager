package p000X;

import com.facebook.msys.mci.CQLResultSet;

/* renamed from: X.69a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1297569a implements C68G {
    public final C69Q A01;
    public final InterfaceC21907AcR A00 = C1297669b.A00;
    public final Integer A02 = 42;

    public C1297569a(C69Q c69q) {
        this.A01 = c69q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C130816Dl A00(InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, int i) {
        CQLResultSet cQLResultSet;
        int i2;
        Integer numBA9;
        Integer numBAA;
        Integer numBA92;
        Integer numBAA2;
        boolean z;
        Integer numBAB;
        C24750yX.A0G(interfaceC165077nI, 1);
        C24750yX.A0G(interfaceC21890AcA, 3);
        C24750yX.A0G(interfaceC161537hH, 4);
        int iBAE = interfaceC165077nI.BAE(i);
        Integer num = iBAE != 0 ? (iBAE == 1 || iBAE == 2) ? C0RG.A01 : iBAE != 3 ? iBAE != 4 ? C0RG.A0Y : C0RG.A00 : C0RG.A0C : C0RG.A0N;
        C69Q c69q = this.A01;
        String strValueOf = String.valueOf(interfaceC165077nI.BCz(i));
        boolean z2 = false;
        C0M4 c0m4 = c69q.A00.A00;
        c0m4.get();
        int iA01 = C6D5.A01(interfaceC21890AcA, strValueOf);
        if (iA01 == -1) {
            c0m4.get();
            iA01 = C6D5.A00(interfaceC161537hH, strValueOf);
            if (iA01 != -1) {
                cQLResultSet = ((ECS) interfaceC161537hH).mResultSet;
                i2 = 4;
            }
            String strAzS = interfaceC165077nI.AzS(i);
            C24750yX.A0C(strAzS);
            numBA9 = interfaceC165077nI.BA9(i);
            if ((numBA9 == null && numBA9.intValue() == 7) || (((numBAA = interfaceC165077nI.BAA(i)) != null && numBAA.intValue() == 7) || (((numBA92 = interfaceC165077nI.BA9(i)) != null && numBA92.intValue() == 28) || ((numBAA2 = interfaceC165077nI.BAA(i)) != null && numBAA2.intValue() == 28)))) {
                String strBA4 = interfaceC165077nI.BA4(i);
                z = true;
                if (strBA4 != null && strBA4.length() != 0 && (numBAB = interfaceC165077nI.BAB(i)) != null && numBAB.intValue() == 1) {
                }
            }
            return new C130816Dl(num, strAzS, z2, z);
        }
        cQLResultSet = ((ECS) interfaceC21890AcA).mResultSet;
        i2 = 27;
        z2 = cQLResultSet.getBoolean(iA01, i2);
        String strAzS2 = interfaceC165077nI.AzS(i);
        C24750yX.A0C(strAzS2);
        numBA9 = interfaceC165077nI.BA9(i);
        z = numBA9 == null ? false : false;
        return new C130816Dl(num, strAzS2, z2, z);
    }

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return this.A00;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        return A00(interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, i);
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return this.A02;
    }
}
