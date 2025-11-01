package p000X;

/* loaded from: classes11.dex */
public class THH {
    public final C59779TxW A01 = C59779TxW.A02(new C56435S6j[16]);
    public final C56376S3v A00 = new C56376S3v(10);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public void A00() {
        if (!(this instanceof C56435S6j)) {
            C59779TxW c59779TxW = this.A01;
            Object[] objArr = c59779TxW.A01;
            int i = c59779TxW.A00;
            for (int i2 = 0; i2 < i; i2++) {
                ((THH) objArr[i2]).A00();
            }
            return;
        }
        C56435S6j c56435S6j = (C56435S6j) this;
        C59779TxW c59779TxW2 = ((THH) c56435S6j).A01;
        Object[] objArr2 = c59779TxW2.A01;
        int i3 = c59779TxW2.A00;
        for (int i4 = 0; i4 < i3; i4++) {
            ((THH) objArr2[i4]).A00();
        }
        AbstractC56408S5c abstractC56408S5cA00 = c56435S6j.A01;
        C59779TxW c59779TxWA0V = null;
        while (abstractC56408S5cA00 != 0) {
            if (abstractC56408S5cA00 instanceof InterfaceC60170UCa) {
                ((InterfaceC60170UCa) abstractC56408S5cA00).CeB();
            } else if ((abstractC56408S5cA00.A01 & 16) != 0 && (abstractC56408S5cA00 instanceof AbstractC56408S5c)) {
                AbstractC58722TbZ abstractC58722TbZ = abstractC56408S5cA00.A00;
                int i5 = 0;
                abstractC56408S5cA00 = abstractC56408S5cA00;
                while (abstractC58722TbZ != null) {
                    if ((abstractC58722TbZ.A01 & 16) != 0) {
                        i5++;
                        if (i5 == 1) {
                            abstractC56408S5cA00 = abstractC58722TbZ;
                        } else {
                            c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                            abstractC56408S5cA00 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA00);
                            c59779TxWA0V.A0E(abstractC58722TbZ);
                        }
                    }
                    abstractC58722TbZ = abstractC58722TbZ.A02;
                    abstractC56408S5cA00 = abstractC56408S5cA00;
                }
                if (i5 == 1) {
                }
            }
            abstractC56408S5cA00 = TVU.A00(c59779TxWA0V);
        }
    }

    public void A01(C56376S3v c56376S3v, long j) {
        if (!(this instanceof C56435S6j)) {
            C59779TxW c59779TxW = this.A01;
            Object[] objArr = c59779TxW.A01;
            int i = c59779TxW.A00;
            for (int i2 = 0; i2 < i; i2++) {
                ((THH) objArr[i2]).A01(c56376S3v, j);
            }
            return;
        }
        C56435S6j c56435S6j = (C56435S6j) this;
        TFZ tfz = c56435S6j.A03;
        int i3 = tfz.A00;
        int i4 = 0;
        while (true) {
            if (i4 >= i3) {
                break;
            }
            if (tfz.A01[i4] == j) {
                int i5 = 0;
                Object[] objArr2 = c56376S3v.A01;
                int i6 = c56376S3v.A00;
                while (true) {
                    if (i5 >= i6) {
                        break;
                    }
                    if (c56435S6j.equals(objArr2[i5])) {
                        if (i5 < 0) {
                            break;
                        }
                    } else {
                        i5++;
                    }
                }
                tfz.A01(j);
                c56435S6j.A00.A0B(j);
            } else {
                i4++;
            }
        }
        C59779TxW c59779TxW2 = ((THH) c56435S6j).A01;
        Object[] objArr3 = c59779TxW2.A01;
        int i7 = c59779TxW2.A00;
        for (int i8 = 0; i8 < i7; i8++) {
            ((THH) objArr3[i8]).A01(c56376S3v, j);
        }
    }

    public void A02(C57245SjX c57245SjX) {
        C59779TxW c59779TxW = this.A01;
        int i = c59779TxW.A00;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((C56435S6j) c59779TxW.A01[i]).A03.A00 == 0) {
                c59779TxW.A06(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(AnonymousClass033 anonymousClass033, C57245SjX c57245SjX, InterfaceC60153UAx interfaceC60153UAx, boolean z) {
        C59779TxW c59779TxW = this.A01;
        Object[] objArr = c59779TxW.A01;
        int i = c59779TxW.A00;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            if (!((THH) objArr[i2]).A03(anonymousClass033, c57245SjX, interfaceC60153UAx, z)) {
                boolean z3 = z2;
                z2 = false;
                if (z3) {
                    z2 = true;
                }
            }
        }
        return z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ed  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r12v6, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A04(AnonymousClass033 anonymousClass033, C57245SjX c57245SjX, InterfaceC60153UAx interfaceC60153UAx, boolean z) {
        if (!(this instanceof C56435S6j)) {
            C59779TxW c59779TxW = this.A01;
            Object[] objArr = c59779TxW.A01;
            int i = c59779TxW.A00;
            boolean z2 = false;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((THH) objArr[i2]).A04(anonymousClass033, c57245SjX, interfaceC60153UAx, z)) {
                    boolean z3 = z2;
                    z2 = false;
                    if (z3) {
                        z2 = true;
                    }
                }
            }
            return z2;
        }
        C56435S6j c56435S6j = (C56435S6j) this;
        AnonymousClass033 anonymousClass0332 = c56435S6j.A00;
        if (!AnonymousClass001.A1O(anonymousClass0332.A01())) {
            AbstractC56408S5c abstractC56408S5cA0W = c56435S6j.A01;
            if (abstractC56408S5cA0W.A09) {
                TCs tCs = c56435S6j.A02;
                C24750yX.A0F(tCs);
                InterfaceC60153UAx interfaceC60153UAx2 = c56435S6j.A04;
                C24750yX.A0F(interfaceC60153UAx2);
                long jBEH = interfaceC60153UAx2.BEH();
                AbstractC56408S5c abstractC56408S5cA00 = abstractC56408S5cA0W;
                C59779TxW c59779TxWA0V = null;
                C59779TxW c59779TxWA0V2 = null;
                while (abstractC56408S5cA00 != 0) {
                    if (abstractC56408S5cA00 instanceof InterfaceC60170UCa) {
                        ((InterfaceC60170UCa) abstractC56408S5cA00).CL7(tCs, SUB.A03, jBEH);
                    } else if ((abstractC56408S5cA00.A01 & 16) != 0 && (abstractC56408S5cA00 instanceof AbstractC56408S5c)) {
                        AbstractC58722TbZ abstractC58722TbZ = abstractC56408S5cA00.A00;
                        int i3 = 0;
                        abstractC56408S5cA00 = abstractC56408S5cA00;
                        while (abstractC58722TbZ != null) {
                            if ((abstractC58722TbZ.A01 & 16) != 0) {
                                i3++;
                                if (i3 == 1) {
                                    abstractC56408S5cA00 = abstractC58722TbZ;
                                } else {
                                    c59779TxWA0V2 = AbstractC56225RyY.A0V(c59779TxWA0V2);
                                    abstractC56408S5cA00 = AbstractC56225RyY.A0W(c59779TxWA0V2, abstractC56408S5cA00);
                                    c59779TxWA0V2.A0E(abstractC58722TbZ);
                                }
                            }
                            abstractC58722TbZ = abstractC58722TbZ.A02;
                            abstractC56408S5cA00 = abstractC56408S5cA00;
                        }
                        if (i3 == 1) {
                        }
                    }
                    abstractC56408S5cA00 = TVU.A00(c59779TxWA0V2);
                }
                if (abstractC56408S5cA0W.A09) {
                    C59779TxW c59779TxW2 = ((THH) c56435S6j).A01;
                    Object[] objArr2 = c59779TxW2.A01;
                    int i4 = c59779TxW2.A00;
                    for (int i5 = 0; i5 < i4; i5++) {
                        THH thh = (THH) objArr2[i5];
                        InterfaceC60153UAx interfaceC60153UAx3 = c56435S6j.A04;
                        C24750yX.A0F(interfaceC60153UAx3);
                        thh.A04(anonymousClass0332, c57245SjX, interfaceC60153UAx3, z);
                    }
                }
                if (!abstractC56408S5cA0W.A09) {
                    return true;
                }
                do {
                    if (abstractC56408S5cA0W instanceof InterfaceC60170UCa) {
                        ((InterfaceC60170UCa) abstractC56408S5cA0W).CL7(tCs, SUB.A04, jBEH);
                    } else if ((abstractC56408S5cA0W.A01 & 16) != 0 && (abstractC56408S5cA0W instanceof AbstractC56408S5c)) {
                        AbstractC58722TbZ abstractC58722TbZ2 = abstractC56408S5cA0W.A00;
                        int i6 = 0;
                        abstractC56408S5cA0W = abstractC56408S5cA0W;
                        while (abstractC58722TbZ2 != null) {
                            if ((abstractC58722TbZ2.A01 & 16) != 0) {
                                i6++;
                                if (i6 == 1) {
                                    abstractC56408S5cA0W = abstractC58722TbZ2;
                                } else {
                                    c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                                    abstractC56408S5cA0W = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA0W);
                                    c59779TxWA0V.A0E(abstractC58722TbZ2);
                                }
                            }
                            abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                            abstractC56408S5cA0W = abstractC56408S5cA0W;
                        }
                        if (i6 == 1) {
                        }
                    }
                    abstractC56408S5cA0W = TVU.A00(c59779TxWA0V);
                } while (abstractC56408S5cA0W != 0);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a7  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v5, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [X.TbZ] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A05(C57245SjX c57245SjX) {
        if (!(this instanceof C56435S6j)) {
            C59779TxW c59779TxW = this.A01;
            Object[] objArr = c59779TxW.A01;
            int i = c59779TxW.A00;
            boolean z = false;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((THH) objArr[i2]).A05(c57245SjX)) {
                    boolean z2 = z;
                    z = false;
                    if (z2) {
                        z = true;
                    }
                }
            }
            A02(c57245SjX);
            return z;
        }
        C56435S6j c56435S6j = (C56435S6j) this;
        boolean z3 = false;
        z3 = false;
        if (!AnonymousClass001.A1O(c56435S6j.A00.A01())) {
            AbstractC58722TbZ abstractC58722TbZ = c56435S6j.A01;
            if (abstractC58722TbZ.A09) {
                TCs tCs = c56435S6j.A02;
                C24750yX.A0F(tCs);
                InterfaceC60153UAx interfaceC60153UAx = c56435S6j.A04;
                C24750yX.A0F(interfaceC60153UAx);
                long jBEH = interfaceC60153UAx.BEH();
                AbstractC56408S5c abstractC56408S5cA00 = abstractC58722TbZ;
                C59779TxW c59779TxWA0V = null;
                while (abstractC56408S5cA00 != 0) {
                    if (abstractC56408S5cA00 instanceof InterfaceC60170UCa) {
                        ((InterfaceC60170UCa) abstractC56408S5cA00).CL7(tCs, SUB.A02, jBEH);
                    } else if ((abstractC56408S5cA00.A01 & 16) != 0 && (abstractC56408S5cA00 instanceof AbstractC56408S5c)) {
                        AbstractC58722TbZ abstractC58722TbZ2 = abstractC56408S5cA00.A00;
                        int i3 = 0;
                        abstractC56408S5cA00 = abstractC56408S5cA00;
                        while (abstractC58722TbZ2 != null) {
                            if ((abstractC58722TbZ2.A01 & 16) != 0) {
                                i3++;
                                if (i3 == 1) {
                                    abstractC56408S5cA00 = abstractC58722TbZ2;
                                } else {
                                    c59779TxWA0V = AbstractC56225RyY.A0V(c59779TxWA0V);
                                    abstractC56408S5cA00 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC56408S5cA00);
                                    c59779TxWA0V.A0E(abstractC58722TbZ2);
                                }
                            }
                            abstractC58722TbZ2 = abstractC58722TbZ2.A02;
                            abstractC56408S5cA00 = abstractC56408S5cA00;
                        }
                        if (i3 == 1) {
                        }
                    }
                    abstractC56408S5cA00 = TVU.A00(c59779TxWA0V);
                }
                if (abstractC58722TbZ.A09) {
                    C59779TxW c59779TxW2 = ((THH) c56435S6j).A01;
                    Object[] objArr2 = c59779TxW2.A01;
                    int i4 = c59779TxW2.A00;
                    for (int i5 = 0; i5 < i4; i5++) {
                        ((THH) objArr2[i5]).A05(c57245SjX);
                    }
                }
                z3 = true;
            }
        }
        c56435S6j.A02(c57245SjX);
        c56435S6j.A00.A08();
        c56435S6j.A04 = null;
        return z3;
    }
}
