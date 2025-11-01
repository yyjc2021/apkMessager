package p000X;

/* renamed from: X.6RN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6RN implements C68G {
    public static final C6RN A00 = new C6RN();
    public static final InterfaceC21907AcR A01 = C6RO.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c  */
    @Override // p000X.C68G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        int i2;
        C139056fG c139056fGAgD;
        C24750yX.A0G(c6d4, 6);
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 7) {
                String strAjB = c6dj.AjB();
                InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
                int iOrdinal = C6S9.A02((interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null) ? null : c139056fGAgD.A0E()).ordinal();
                int i3 = 0;
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        i3 = 1;
                    } else if (iOrdinal == 3) {
                        i3 = 2;
                    } else if (iOrdinal == 4) {
                        i3 = 3;
                    } else if (iOrdinal == 2) {
                        i3 = 4;
                    }
                }
                Integer numA02 = C6SC.A00.A02(ecs.mResultSet.getNullableInteger(0, 153), ecs.mResultSet.getNullableInteger(0, 37), strAjB, i3);
                C1BN.A0A();
                long jA0B = C18N.A0B(C1CO.A03(), 72624177533683275L);
                if (numA02 == C0RG.A0C || numA02 == C0RG.A0N || numA02 == C0RG.A0Y || numA02 == C0RG.A0j) {
                    if (jA0B == 1) {
                        i2 = 20;
                    } else {
                        i2 = 0;
                        if (jA0B != 2) {
                            i2 = 16;
                        }
                    }
                    String str = c6d4.A0P;
                    if (str != null && str.length() != 0) {
                        return new C186228pe(i2, 1);
                    }
                }
            }
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
