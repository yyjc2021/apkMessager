package p000X;

import androidx.compose.p002ui.Alignment;
import androidx.compose.p002ui.unit.Constraints;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* loaded from: classes11.dex */
public final class S60 extends AbstractC58722TbZ implements UCY, UCW {
    public float A00;
    public Alignment A01;
    public AbstractC57097Sdo A02;
    public THC A03;
    public UBR A04;
    public boolean A05;

    /* JADX WARN: Removed duplicated region for block: B:57:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final long A00(long j) {
        boolean z;
        int iA02;
        int iA01;
        if (Constraints.A06(j)) {
            z = Constraints.A05(j);
        }
        boolean z2 = Constraints.A08(j) && Constraints.A07(j);
        if ((A01() || !z) && !z2) {
            long jA01 = this.A03.A01();
            long jA0S = AbstractC56226RyZ.A0S(TVn.A02(j, A03(jA01) ? Math.round(AbstractC36439HSu.A01(jA01)) : Constraints.A03(j)), TVn.A01(j, A02(jA01) ? Math.round(AbstractC56224RyX.A04(jA01, KeyPairVersion.UINT32MAX)) : Constraints.A02(j)));
            if (A01()) {
                long jA0S2 = AbstractC56226RyZ.A0S(Float.intBitsToFloat((int) (!A03(this.A03.A01()) ? jA0S >> 32 : this.A03.A01() >> 32)), Float.intBitsToFloat((int) (!A02(this.A03.A01()) ? jA0S & KeyPairVersion.UINT32MAX : this.A03.A01() & KeyPairVersion.UINT32MAX)));
                if (AbstractC36439HSu.A01(jA0S) == 0.0f || AbstractC56224RyX.A04(KeyPairVersion.UINT32MAX, jA0S) == 0.0f) {
                    jA0S = 0;
                } else {
                    long jAHN = this.A04.AHN(jA0S2, jA0S);
                    jA0S = AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(jA0S2) * AbstractC36439HSu.A01(jAHN), AbstractC56224RyX.A04(jA0S2, KeyPairVersion.UINT32MAX) * AbstractC56224RyX.A04(jAHN, KeyPairVersion.UINT32MAX));
                }
            }
            iA02 = TVn.A02(j, Math.round(AbstractC36439HSu.A01(jA0S)));
            iA01 = TVn.A01(j, Math.round(AbstractC56224RyX.A04(jA0S, KeyPairVersion.UINT32MAX)));
        } else {
            iA02 = Constraints.A01(j);
            iA01 = Constraints.A00(j);
        }
        int iA012 = Constraints.A01(j);
        int iA00 = Constraints.A00(j);
        if (iA012 < iA02 || iA00 < iA01 || iA02 < 0 || iA01 < 0) {
            throw AnonymousClass001.A0L("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return TVn.A06(iA02, iA012, iA01, iA00);
    }

    private final boolean A01() {
        return this.A05 && this.A03.A01() != 9205357640488583168L;
    }

    public static final boolean A02(long j) {
        return j != 9205357640488583168L && (Float.floatToRawIntBits(AbstractC56224RyX.A03(j)) & Integer.MAX_VALUE) < 2139095040;
    }

    public static final boolean A03(long j) {
        return j != 9205357640488583168L && (Float.floatToRawIntBits(AbstractC36440HSv.A00(j)) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // p000X.UCW
    public void APU(UCD ucd) {
        long jA0S;
        boolean z;
        boolean z2;
        long jA01 = this.A03.A01();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (A03(jA01) ? jA01 >> 32 : ucd.BEG() >> 32));
        if (!A02(jA01)) {
            jA01 = ucd.BEG();
        }
        long jA0T = AbstractC56226RyZ.A0T(fIntBitsToFloat, AbstractC56224RyX.A04(jA01, KeyPairVersion.UINT32MAX));
        long jBEG = ucd.BEG();
        if (AbstractC36439HSu.A01(jBEG) == 0.0f || AbstractC56224RyX.A04(jBEG, KeyPairVersion.UINT32MAX) == 0.0f) {
            jA0S = 0;
        } else {
            long jAHN = this.A04.AHN(jA0T, jBEG);
            jA0S = AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(jA0T) * AbstractC36439HSu.A01(jAHN), AbstractC56224RyX.A04(jA0T, KeyPairVersion.UINT32MAX) * AbstractC56224RyX.A04(jAHN, KeyPairVersion.UINT32MAX));
        }
        Alignment alignment = this.A01;
        float fA01 = AbstractC36439HSu.A01(jA0S);
        int iRound = Math.round(fA01);
        float fA04 = AbstractC56224RyX.A04(jA0S, KeyPairVersion.UINT32MAX);
        long jA88 = alignment.A88(ucd.Avp(), AbstractC56225RyY.A0Q(iRound, Math.round(fA04)), (Math.round(r12) << 32) | (KeyPairVersion.UINT32MAX & Math.round(AbstractC56224RyX.A04(jBEG, KeyPairVersion.UINT32MAX))));
        float f = (int) (jA88 >> 32);
        float f2 = (int) (jA88 & KeyPairVersion.UINT32MAX);
        U9D u9d = ((C58666Tad) ucd.AkY()).A01;
        u9d.DFr(f, f2);
        try {
            THC thc = this.A03;
            float f3 = this.A00;
            AbstractC57097Sdo abstractC57097Sdo = this.A02;
            if (thc.A00 != f3) {
                if (!thc.A04(f3)) {
                    U9C c58656TaT = thc.A02;
                    if (f3 == 1.0f) {
                        if (c58656TaT != null) {
                            c58656TaT.Cw7(f3);
                        }
                        z2 = false;
                    } else {
                        if (c58656TaT == null) {
                            c58656TaT = new C58656TaT();
                            thc.A02 = c58656TaT;
                        }
                        c58656TaT.Cw7(f3);
                        z2 = true;
                    }
                    thc.A04 = z2;
                }
                thc.A00 = f3;
            }
            if (!C24750yX.areEqual(thc.A01, abstractC57097Sdo)) {
                if (!thc.A05(abstractC57097Sdo)) {
                    if (abstractC57097Sdo == null) {
                        U9C u9c = thc.A02;
                        if (u9c != null) {
                            C58656TaT c58656TaT2 = (C58656TaT) u9c;
                            c58656TaT2.A02 = null;
                            c58656TaT2.A01.setColorFilter(null);
                        }
                        z = false;
                    } else {
                        U9C c58656TaT3 = thc.A02;
                        if (c58656TaT3 == null) {
                            c58656TaT3 = new C58656TaT();
                            thc.A02 = c58656TaT3;
                        }
                        C58656TaT c58656TaT4 = (C58656TaT) c58656TaT3;
                        c58656TaT4.A02 = abstractC57097Sdo;
                        c58656TaT4.A01.setColorFilter(abstractC57097Sdo.A00);
                        z = true;
                    }
                    thc.A04 = z;
                }
                thc.A01 = abstractC57097Sdo;
            }
            EnumC56738STv enumC56738STvAvp = ucd.Avp();
            if (thc.A03 != enumC56738STvAvp) {
                thc.A03(enumC56738STvAvp);
                thc.A03 = enumC56738STvAvp;
            }
            long jBEG2 = ucd.BEG();
            float fA012 = AbstractC36439HSu.A01(jBEG2) - fA01;
            float fA042 = AbstractC56224RyX.A04(jBEG2, KeyPairVersion.UINT32MAX) - fA04;
            C58666Tad c58666Tad = (C58666Tad) ucd.AkY();
            U9D u9d2 = c58666Tad.A01;
            u9d2.BUL(0.0f, 0.0f, fA012, fA042);
            if (f3 > 0.0f && fA01 > 0.0f && fA04 > 0.0f) {
                try {
                    if (thc.A04) {
                        TNO tnoA00 = AbstractC57389SmT.A00(0L, AbstractC56226RyZ.A0S(fA01, fA04));
                        UB7 ub7 = c58666Tad.A02.A02.A01;
                        U9C c58656TaT5 = thc.A02;
                        if (c58656TaT5 == null) {
                            c58656TaT5 = new C58656TaT();
                            thc.A02 = c58656TaT5;
                        }
                        try {
                            ub7.Ctj(tnoA00, c58656TaT5);
                            thc.A02(ucd);
                            ub7.CsS();
                        } catch (Throwable th) {
                            ub7.CsS();
                            throw th;
                        }
                    } else {
                        thc.A02(ucd);
                    }
                } finally {
                    float f4 = -0.0f;
                    u9d2.BUL(f4, f4, -fA012, -fA042);
                }
            }
            u9d.DFr(-f, -f2);
            ucd.APe();
        } catch (Throwable th2) {
            u9d.DFr(-f, -f2);
            throw th2;
        }
    }

    @Override // p000X.UCY
    public int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        if (!A01()) {
            return interfaceC60139UAf.Biw(i);
        }
        long jA00 = A00(TVn.A04(i));
        return Math.max(Constraints.A02(jA00), interfaceC60139UAf.Biw(i));
    }

    @Override // p000X.UCY
    public int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        if (!A01()) {
            return interfaceC60139UAf.Biz(i);
        }
        long jA00 = A00(TVn.A03(i));
        return Math.max(Constraints.A03(jA00), interfaceC60139UAf.Biz(i));
    }

    @Override // p000X.UCY
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        TUX tuxBju = uci.Bju(A00(j));
        return UCG.A00(ucg, U3P.A00(tuxBju, 7), tuxBju.A01, tuxBju.A00);
    }

    @Override // p000X.UCY
    public int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        if (!A01()) {
            return interfaceC60139UAf.BkH(i);
        }
        long jA00 = A00(TVn.A04(i));
        return Math.max(Constraints.A02(jA00), interfaceC60139UAf.BkH(i));
    }

    @Override // p000X.UCY
    public int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        if (!A01()) {
            return interfaceC60139UAf.BkK(i);
        }
        long jA00 = A00(TVn.A03(i));
        return Math.max(Constraints.A03(jA00), interfaceC60139UAf.BkK(i));
    }

    @Override // p000X.UCW
    public /* synthetic */ void CDs() {
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PainterModifier(painter=");
        sbA0k.append(this.A03);
        sbA0k.append(", sizeToIntrinsics=");
        sbA0k.append(this.A05);
        sbA0k.append(", alignment=");
        sbA0k.append(this.A01);
        sbA0k.append(", alpha=");
        sbA0k.append(this.A00);
        sbA0k.append(", colorFilter=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
