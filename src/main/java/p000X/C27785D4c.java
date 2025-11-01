package p000X;

/* renamed from: X.D4c */
/* loaded from: classes6.dex */
public final class C27785D4c {
    public C27079CoW A00;
    public D5Y A01 = new D5Y(null, null, 255, false, false, false);
    public C27636Cz3 A02;
    public D5Z A03;
    public boolean A04;
    public boolean A05;

    public static final void A00(C27785D4c c27785D4c, D5Z d5z) {
        InterfaceC30153EAn interfaceC30153EAn;
        if (d5z.equals(c27785D4c.A03)) {
            return;
        }
        c27785D4c.A03 = d5z;
        C27079CoW c27079CoW = c27785D4c.A00;
        if (c27079CoW == null || (interfaceC30153EAn = c27079CoW.A00.A00) == null) {
            return;
        }
        interfaceC30153EAn.DHs(d5z);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x002d A[PHI: r4
      0x002d: PHI (r4v5 boolean) = (r4v0 boolean), (r4v6 boolean) binds: [B:140:0x002b, B:138:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00a7 A[PHI: r11
      0x00a7: PHI (r11v1 boolean) = (r11v0 boolean), (r11v3 boolean) binds: [B:178:0x0096, B:183:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(C27636Cz3 c27636Cz3, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        C27629Cyv c27629Cyv;
        boolean z5;
        boolean z6;
        boolean z7;
        C27636Cz3 c27636Cz32;
        InterfaceC30153EAn interfaceC30153EAn;
        C27204CqZ c27204CqZ;
        InterfaceC30153EAn interfaceC30153EAn2;
        if (z || !c27636Cz3.equals(this.A02)) {
            Integer num = c27636Cz3.A07;
            C24750yX.A0G(num, 0);
            if (num == C0RG.A01 || num == C0RG.A0C || num == C0RG.A0N) {
                z2 = true;
                z3 = this.A05;
            } else {
                z2 = false;
                if (num == C0RG.A0Y) {
                }
            }
            if (this.A01.A05) {
                z4 = z2;
            }
            if (this.A04 != z4) {
                this.A04 = z4;
                C27079CoW c27079CoW = this.A00;
                if (z4) {
                    if (c27079CoW != null && (interfaceC30153EAn2 = (c27204CqZ = c27079CoW.A00).A00) != null) {
                        interfaceC30153EAn2.AAZ(new C43751KkZ(18, interfaceC30153EAn2, c27204CqZ));
                    }
                } else if (c27079CoW != null && (interfaceC30153EAn = c27079CoW.A00.A00) != null) {
                    interfaceC30153EAn.AO6();
                }
            }
            if (num == C0RG.A0C || num == C0RG.A0N || (c27629Cyv = c27636Cz3.A02) == null) {
                c27629Cyv = c27636Cz3.A00;
            }
            boolean z8 = c27629Cyv != null && ((c27636Cz32 = this.A02) == null || c27636Cz32.A00 == null);
            C27629Cyv c27629Cyv2 = c27636Cz3.A02;
            if (c27629Cyv2 == null) {
                z5 = false;
            } else {
                C27636Cz3 c27636Cz33 = this.A02;
                z5 = true;
                if (c27629Cyv2.equals(c27636Cz33 != null ? c27636Cz33.A02 : null)) {
                }
            }
            C27629Cyv c27629Cyv3 = c27636Cz3.A01;
            Integer num2 = c27636Cz3.A04;
            Integer num3 = c27636Cz3.A06;
            Integer num4 = c27636Cz3.A05;
            String str = c27636Cz3.A08;
            CKO cko = CKO.A04;
            Integer num5 = c27636Cz3.A07;
            C27629Cyv c27629Cyv4 = c27636Cz3.A02;
            boolean z9 = false;
            if (c27629Cyv4 != null) {
                z9 = true;
                C27636Cz3 c27636Cz34 = this.A02;
                z6 = c27629Cyv4.equals(c27636Cz34 != null ? c27636Cz34.A02 : null) ? false : true;
            }
            C27636Cz3 c27636Cz35 = this.A02;
            if (c27636Cz35 != null) {
                z7 = c27636Cz35.A01 != null;
            }
            CKO cko2 = c27636Cz3.A03;
            if (cko2 == null) {
                D5Z d5z = this.A03;
                if ((d5z != null ? d5z.A03 : null) == CKO.A07) {
                    cko2 = CKO.A08;
                } else {
                    int iIntValue = num5.intValue();
                    if (iIntValue == 2 || iIntValue == 3) {
                        cko2 = (!z7 || this.A01.A05) ? cko : CKO.A09;
                    } else if (iIntValue != 4) {
                        if (z3) {
                            if (!z9) {
                                cko2 = CKO.A05;
                            }
                        } else if (z9) {
                        }
                        cko2 = CKO.A02;
                    } else {
                        if (z3) {
                            if (!z6) {
                            }
                        } else if (z6) {
                        }
                        cko2 = CKO.A02;
                    }
                }
            }
            CKO cko3 = (num5 != C0RG.A0Y || z6 || z7 || !z3 || this.A01.A06) ? cko : CKO.A02;
            if (!this.A01.A03.contains(cko2)) {
                cko2 = CKO.A05;
            }
            if (!this.A01.A02.contains(cko3)) {
                cko3 = CKO.A05;
            }
            boolean z10 = z8 || z5;
            C24750yX.A0G(cko2, 3);
            A00(this, new D5Z(c27629Cyv, c27629Cyv3, cko3, cko2, num2, num3, num4, str, z3, z10));
            if (cko2 == CKO.A08) {
                A00(this, new D5Z(c27629Cyv, c27629Cyv3, cko, cko, num2, num3, num4, str, z3, z5));
            }
            this.A02 = c27636Cz3;
        }
    }
}
