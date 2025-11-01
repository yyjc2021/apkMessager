package p000X;

import androidx.compose.p002ui.unit.Constraints;

/* renamed from: X.S5w, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56424S5w extends AbstractC58722TbZ implements UCY {
    public float A00;

    public static final boolean A00(long j, int i, int i2) {
        int iA03 = Constraints.A03(j);
        if (i > Constraints.A01(j) || iA03 > i) {
            return false;
        }
        return i2 <= Constraints.A00(j) && Constraints.A02(j) <= i2;
    }

    @Override // p000X.UCY
    public int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return i != Integer.MAX_VALUE ? AbstractC50863Ofy.A03(i, this.A00) : interfaceC60139UAf.Biw(i);
    }

    @Override // p000X.UCY
    public int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return i != Integer.MAX_VALUE ? AbstractC36435HSq.A0A(i, this.A00) : interfaceC60139UAf.Biz(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c2 A[PHI: r13
      0x00c2: PHI (r13v2 long) = (r13v1 long), (r13v3 long), (r13v4 long), (r13v5 long), (r13v6 long), (r13v7 long), (r13v8 long), (r13v9 long) binds: [B:10:0x0022, B:46:0x00a9, B:43:0x009f, B:40:0x0095, B:35:0x0084, B:30:0x0073, B:24:0x005a, B:18:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.UCY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        int iA0A;
        int iA03;
        int iA0A2;
        int iA032;
        long jA06 = j;
        int iA01 = Constraints.A01(jA06);
        long jA0J = (iA01 == Integer.MAX_VALUE || (iA032 = AbstractC50863Ofy.A03((float) iA01, this.A00)) <= 0 || !A00(jA06, iA01, iA032)) ? 0L : AbstractC56224RyX.A0J(iA01, iA032);
        if (jA0J == 0) {
            int iA00 = Constraints.A00(jA06);
            if (iA00 == Integer.MAX_VALUE || (iA0A2 = AbstractC36435HSq.A0A(iA00, this.A00)) <= 0 || !A00(jA06, iA0A2, iA00)) {
                int iA033 = Constraints.A03(jA06);
                float f = this.A00;
                int iA034 = AbstractC50863Ofy.A03(iA033, f);
                if (iA034 <= 0 || !A00(jA06, iA033, iA034)) {
                    int iA02 = Constraints.A02(jA06);
                    int iA0A3 = AbstractC36435HSq.A0A(iA02, f);
                    if (iA0A3 > 0 && A00(jA06, iA0A3, iA02)) {
                        jA0J = AbstractC56224RyX.A0J(iA0A3, iA02);
                        if (jA0J == 0) {
                        }
                    } else if (iA01 != Integer.MAX_VALUE && (iA03 = AbstractC50863Ofy.A03(iA01, f)) > 0) {
                        jA0J = AbstractC56224RyX.A0J(iA01, iA03);
                        if (jA0J == 0) {
                        }
                    } else if (iA00 != Integer.MAX_VALUE && (iA0A = AbstractC36435HSq.A0A(iA00, f)) > 0) {
                        jA0J = AbstractC56224RyX.A0J(iA0A, iA00);
                        if (jA0J == 0) {
                        }
                    } else if (iA034 > 0) {
                        jA0J = AbstractC56224RyX.A0J(iA033, iA034);
                        if (jA0J == 0) {
                            if (iA0A3 > 0) {
                                jA0J = AbstractC56224RyX.A0J(iA0A3, iA02);
                                if (jA0J != 0) {
                                }
                            }
                        }
                    }
                } else {
                    jA0J = AbstractC56224RyX.A0J(iA033, iA034);
                    if (jA0J == 0) {
                    }
                }
            } else {
                jA0J = AbstractC56224RyX.A0J(iA0A2, iA00);
                if (jA0J == 0) {
                }
            }
        } else if (jA0J != 0) {
            int iA0A4 = AbstractC56224RyX.A0A(jA0J);
            int iA07 = AbstractC36437HSs.A07(jA0J);
            boolean zA1S = C18O.A1S(iA0A4);
            if (iA07 < 0 || (!zA1S || !true)) {
                throw AnonymousClass001.A0L("width and height must be >= 0");
            }
            jA06 = TVn.A06(iA0A4, iA0A4, iA07, iA07);
        }
        TUX tuxBju = uci.Bju(jA06);
        return UCG.A00(ucg, C59831TyN.A00(tuxBju, 8), tuxBju.A01, tuxBju.A00);
    }

    @Override // p000X.UCY
    public int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return i != Integer.MAX_VALUE ? AbstractC50863Ofy.A03(i, this.A00) : interfaceC60139UAf.BkH(i);
    }

    @Override // p000X.UCY
    public int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return i != Integer.MAX_VALUE ? AbstractC36435HSq.A0A(i, this.A00) : interfaceC60139UAf.BkK(i);
    }
}
