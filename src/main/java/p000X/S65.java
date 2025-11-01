package p000X;

import androidx.compose.p002ui.unit.Constraints;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class S65 extends AbstractC58722TbZ implements UCY, InterfaceC50573Oao, UCW {
    public int A00;
    public int A01;
    public int A02;
    public C57314SlD A03;
    public U7d A04;
    public TNE A05;
    public U6H A06;
    public String A07;
    public Function1 A08;
    public boolean A09;
    public TUU A0A;
    public Map A0B;

    private final TUU A00() {
        TUU tuu;
        C57314SlD c57314SlD = this.A03;
        return (c57314SlD == null || !c57314SlD.A03 || (tuu = c57314SlD.A00) == null) ? A01(this) : tuu;
    }

    public static final TUU A01(S65 s65) {
        TUU tuu = s65.A0A;
        if (tuu != null) {
            return tuu;
        }
        String str = s65.A07;
        TUU tuu2 = new TUU(s65.A05, s65.A06, str, s65.A02, s65.A00, s65.A01, s65.A09);
        s65.A0A = tuu2;
        return tuu2;
    }

    @Override // p000X.InterfaceC50573Oao
    public void A9D(InterfaceC60094U7o interfaceC60094U7o) {
        Function1 function1A00 = this.A08;
        if (function1A00 == null) {
            function1A00 = C59831TyN.A00(this, 29);
            this.A08 = function1A00;
        }
        String str = this.A07;
        C17700kr c17700kr = C17700kr.A00;
        interfaceC60094U7o.Cvk(T9h.A0X, C24750yX.A07(new C59557TsM(str, c17700kr)));
        C57314SlD c57314SlD = this.A03;
        if (c57314SlD != null) {
            interfaceC60094U7o.Cvk(T9h.A0J, Boolean.valueOf(c57314SlD.A03));
            interfaceC60094U7o.Cvk(T9h.A0Z, new C59557TsM(c57314SlD.A02, c17700kr));
        }
        AbstractC58722TbZ.A06(AbstractC58316T9g.A0P, interfaceC60094U7o, C59831TyN.A00(this, 30));
        AbstractC58722TbZ.A06(AbstractC58316T9g.A0Q, interfaceC60094U7o, C59831TyN.A00(this, 31));
        AbstractC58722TbZ.A06(AbstractC58316T9g.A00, interfaceC60094U7o, C59819TyB.A00(this, 26));
        AbstractC58722TbZ.A06(AbstractC58316T9g.A08, interfaceC60094U7o, function1A00);
    }

    @Override // p000X.UCW
    public void APU(UCD ucd) {
        if (!super.A09) {
            return;
        }
        TUU tuuA00 = A00();
        InterfaceC60095U7p interfaceC60095U7p = tuuA00.A07;
        if (interfaceC60095U7p == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=");
            sbA0k.append(this.A0A);
            sbA0k.append(", textSubstitution=");
            throw AnonymousClass001.A0L(AnonymousClass001.A0a(this.A03, sbA0k));
        }
        UB7 ub7A00 = C58450TGl.A00(ucd);
        boolean z = tuuA00.A0E;
        if (z) {
            long j = tuuA00.A04;
            float fA0A = AbstractC56224RyX.A0A(j);
            float fA07 = AbstractC36437HSs.A07(j);
            ub7A00.CtZ();
            ub7A00.AGA(0.0f, 0.0f, fA0A, fA07);
        }
        try {
            C58741Tbs c58741Tbs = this.A05.A02;
            TGU tgu = c58741Tbs.A0B;
            if (tgu == null) {
                tgu = TGU.A02;
            }
            C58449TGk c58449TGk = c58741Tbs.A03;
            if (c58449TGk == null) {
                c58449TGk = C58449TGk.A03;
            }
            SZ6 sz6 = c58741Tbs.A04;
            if (sz6 == null) {
                sz6 = C56430S6d.A00;
            }
            U7d u7d = this.A04;
            long jBUp = u7d != null ? u7d.BUp() : TVs.A05;
            if (jBUp == 16) {
                UBX ubx = this.A05.A02.A0C;
                jBUp = ubx.Af4() != 16 ? ubx.Af4() : TVs.A01;
            }
            C58743Tbu c58743Tbu = (C58743Tbu) interfaceC60095U7p;
            S37 s37 = c58743Tbu.A02.A05;
            int i = s37.A00;
            s37.A02(jBUp);
            s37.A03(c58449TGk);
            s37.A05(tgu);
            s37.A04(sz6);
            s37.A01(3);
            C58743Tbu.A02(ub7A00, c58743Tbu);
            s37.A01(i);
            if (z) {
                ub7A00.CsS();
            }
        } finally {
        }
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDp() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDv() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BYF() {
        return true;
    }

    @Override // p000X.UCY
    public int Biy(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        TUU tuuA00 = A00();
        tuuA00.A05(interfaceC60176UCg);
        return tuuA00.A04(interfaceC60176UCg.Avp(), i);
    }

    @Override // p000X.UCY
    public int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        TUU tuuA00 = A00();
        tuuA00.A05(interfaceC60176UCg);
        return AbstractC56225RyY.A03(TUU.A01(tuuA00, interfaceC60176UCg.Avp()).Ay1());
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x007f  */
    @Override // p000X.UCY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        boolean z;
        boolean z2;
        UA9 ua9;
        long jA00 = j;
        C0T6.A01("TextStringSimpleNode::measure", -756982627);
        try {
            TUU tuuA00 = A00();
            tuuA00.A05(ucg);
            EnumC56738STv enumC56738STvAvp = ucg.Avp();
            tuuA00.A03 = 3 | (tuuA00.A03 << 2);
            boolean z3 = true;
            if (tuuA00.A01 > 1) {
                TNE tne = tuuA00.A09;
                C57267Sk0 c57267Sk0 = tuuA00.A06;
                InterfaceC60178UCi interfaceC60178UCi = tuuA00.A0B;
                C24750yX.A0F(interfaceC60178UCi);
                C57267Sk0 c57267Sk0A00 = AbstractC57370SmA.A00(c57267Sk0, tne, tuuA00.A0A, interfaceC60178UCi, enumC56738STvAvp);
                tuuA00.A06 = c57267Sk0A00;
                jA00 = c57267Sk0A00.A00(jA00, tuuA00.A01);
            }
            InterfaceC60095U7p interfaceC60095U7p = tuuA00.A07;
            if (interfaceC60095U7p == null || (ua9 = tuuA00.A08) == null || ua9.ArB() || enumC56738STvAvp != tuuA00.A0C) {
                z = true;
            } else {
                long j2 = tuuA00.A05;
                if (jA00 == j2 || (Constraints.A01(jA00) == Constraints.A01(j2) && Constraints.A03(jA00) == Constraints.A03(j2) && Constraints.A00(jA00) >= interfaceC60095U7p.ArN() && !((C58743Tbu) interfaceC60095U7p).A01.A0C)) {
                    z = false;
                }
            }
            boolean z4 = false;
            if (z) {
                C58743Tbu c58743TbuA00 = TUU.A00(tuuA00, enumC56738STvAvp, jA00);
                tuuA00.A05 = jA00;
                float fA01 = Constraints.A01(c58743TbuA00.A00);
                tuuA00.A04 = TVn.A08(jA00, AbstractC56225RyY.A0P(AbstractC56225RyY.A03(fA01), AbstractC56225RyY.A03(c58743TbuA00.ArN())));
                if (tuuA00.A02 != 3 && (((int) (r2 >> 32)) < fA01 || ((int) (r2 & KeyPairVersion.UINT32MAX)) < c58743TbuA00.ArN())) {
                    z4 = true;
                }
                tuuA00.A0E = z4;
                tuuA00.A07 = c58743TbuA00;
                z2 = true;
            } else {
                if (jA00 != tuuA00.A05) {
                    InterfaceC60095U7p interfaceC60095U7p2 = tuuA00.A07;
                    C24750yX.A0F(interfaceC60095U7p2);
                    C58743Tbu c58743Tbu = (C58743Tbu) interfaceC60095U7p2;
                    float fA012 = c58743Tbu.A02.A03.A01();
                    float fA013 = Constraints.A01(c58743Tbu.A00);
                    tuuA00.A04 = TVn.A08(jA00, AbstractC56225RyY.A0P(AbstractC56225RyY.A03(Math.min(fA012, fA013)), AbstractC56225RyY.A03(interfaceC60095U7p2.ArN())));
                    if (tuuA00.A02 == 3 || (((int) (r2 >> 32)) >= fA013 && ((int) (KeyPairVersion.UINT32MAX & r2)) >= interfaceC60095U7p2.ArN())) {
                        z3 = false;
                    }
                    tuuA00.A0E = z3;
                    tuuA00.A05 = jA00;
                }
                z2 = false;
            }
            UA9 ua92 = tuuA00.A08;
            if (ua92 != null) {
                ua92.ArB();
            }
            InterfaceC60095U7p interfaceC60095U7p3 = tuuA00.A07;
            C24750yX.A0F(interfaceC60095U7p3);
            long j3 = tuuA00.A04;
            if (z2) {
                TVU.A03(this).A0l();
                Map map = this.A0B;
                if (map == null) {
                    map = new HashMap(2);
                    this.A0B = map;
                }
                C56438S6n c56438S6n = T8V.A00;
                TSM tsm = ((C58743Tbu) interfaceC60095U7p3).A01;
                C18N.A1N(c56438S6n, map, Math.round(tsm.A03(0)));
                C18N.A1N(T8V.A01, map, Math.round(tsm.A03(tsm.A04 - 1)));
            }
            int i = (int) (j3 >> 32);
            int i2 = (int) (j3 & KeyPairVersion.UINT32MAX);
            TUX tuxBju = uci.Bju(THp.A01(i, i, i2, i2));
            Map map2 = this.A0B;
            C24750yX.A0F(map2);
            InterfaceC60141UAh interfaceC60141UAhBdY = ucg.BdY(map2, C59831TyN.A00(tuxBju, 32), i, i2);
            C0T6.A00(535699951);
            return interfaceC60141UAhBdY;
        } catch (Throwable th) {
            C0T6.A00(1836290500);
            throw th;
        }
    }

    @Override // p000X.UCY
    public int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        TUU tuuA00 = A00();
        tuuA00.A05(interfaceC60176UCg);
        return tuuA00.A04(interfaceC60176UCg.Avp(), i);
    }

    @Override // p000X.UCY
    public int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        TUU tuuA00 = A00();
        tuuA00.A05(interfaceC60176UCg);
        return AbstractC56225RyY.A03(TUU.A01(tuuA00, interfaceC60176UCg.Avp()).B0U());
    }

    @Override // p000X.UCW
    public /* synthetic */ void CDs() {
    }
}
