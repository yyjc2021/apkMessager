package p000X;

import androidx.compose.p002ui.unit.Constraints;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S66 extends AbstractC58722TbZ implements UCY, InterfaceC50573Oao, UCW {
    public int A00;
    public int A01;
    public int A02;
    public C57313SlC A03;
    public U7d A04;
    public C59557TsM A05;
    public TNE A06;
    public U6H A07;
    public List A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public boolean A0D;
    public TNI A0E;
    public Map A0F;

    public static final TNI A00(S66 s66) {
        TNI tni = s66.A0E;
        if (tni != null) {
            return tni;
        }
        C59557TsM c59557TsM = s66.A05;
        TNE tne = s66.A06;
        U6H u6h = s66.A07;
        int i = s66.A02;
        boolean z = s66.A0D;
        int i2 = s66.A00;
        int i3 = s66.A01;
        List list = s66.A08;
        TNI tni2 = new TNI();
        tni2.A08 = c59557TsM;
        tni2.A0C = u6h;
        tni2.A04 = i;
        tni2.A0F = z;
        tni2.A02 = i2;
        tni2.A03 = i3;
        tni2.A0E = list;
        tni2.A06 = AbstractC57747SuV.A00;
        tni2.A0B = tne;
        tni2.A01 = -1;
        tni2.A00 = -1;
        s66.A0E = tni2;
        return tni2;
    }

    private final TNI A01(InterfaceC60178UCi interfaceC60178UCi) {
        TNI tniA00;
        C57313SlC c57313SlC = this.A03;
        if (c57313SlC == null || !c57313SlC.A03 || (tniA00 = c57313SlC.A00) == null) {
            tniA00 = A00(this);
        }
        tniA00.A04(interfaceC60178UCi);
        return tniA00;
    }

    @Override // p000X.InterfaceC50573Oao
    public void A9D(InterfaceC60094U7o interfaceC60094U7o) {
        Function1 function1A00 = this.A0C;
        if (function1A00 == null) {
            function1A00 = C59831TyN.A00(this, 26);
            this.A0C = function1A00;
        }
        interfaceC60094U7o.Cvk(T9h.A0X, C24750yX.A07(this.A05));
        C57313SlC c57313SlC = this.A03;
        if (c57313SlC != null) {
            interfaceC60094U7o.Cvk(T9h.A0Z, c57313SlC.A02);
            interfaceC60094U7o.Cvk(T9h.A0J, Boolean.valueOf(c57313SlC.A03));
        }
        AbstractC58722TbZ.A06(AbstractC58316T9g.A0P, interfaceC60094U7o, C59831TyN.A00(this, 27));
        AbstractC58722TbZ.A06(AbstractC58316T9g.A0Q, interfaceC60094U7o, C59831TyN.A00(this, 28));
        AbstractC58722TbZ.A06(AbstractC58316T9g.A00, interfaceC60094U7o, C59819TyB.A00(this, 25));
        AbstractC58722TbZ.A06(AbstractC58316T9g.A08, interfaceC60094U7o, function1A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0036  */
    @Override // p000X.UCW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void APU(UCD ucd) {
        boolean z;
        boolean z2;
        List list;
        if (!super.A09) {
            return;
        }
        UB7 ub7A00 = C58450TGl.A00(ucd);
        TNI tniA01 = A01(ucd);
        TNS tns = tniA01.A0A;
        if (tns == null) {
            throw C18P.A0d(tniA01, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: ", AnonymousClass001.A0k());
        }
        TMJ tmj = tns.A03;
        float f = (int) (tns.A02 >> 32);
        if (f < tmj.A01 || tmj.A06) {
            z = true;
        } else {
            z = false;
            if (AbstractC36437HSs.A07(r1) < tmj.A00) {
            }
        }
        if (!z || this.A02 == 3) {
            z2 = false;
        } else {
            z2 = true;
            TNO tnoA00 = AbstractC57389SmT.A00(0L, (AbstractC56224RyX.A0H(f) << 32) | (KeyPairVersion.UINT32MAX & AbstractC56224RyX.A0H((int) (r1 & KeyPairVersion.UINT32MAX))));
            ub7A00.CtZ();
            ub7A00.AGA(tnoA00.A01, tnoA00.A03, tnoA00.A02, tnoA00.A00);
        }
        try {
            C58741Tbs c58741Tbs = this.A06.A02;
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
                UBX ubx = this.A06.A02.A0C;
                jBUp = ubx.Af4() != 16 ? ubx.Af4() : TVs.A01;
            }
            ub7A00.CtZ();
            List list2 = tmj.A04;
            int size = list2.size();
            for (int i = 0; i < size; i++) {
                InterfaceC60095U7p interfaceC60095U7p = ((C57323SlM) list2.get(i)).A06;
                C58743Tbu c58743Tbu = (C58743Tbu) interfaceC60095U7p;
                S37 s37 = c58743Tbu.A02.A05;
                int i2 = s37.A00;
                s37.A02(jBUp);
                s37.A03(c58449TGk);
                s37.A05(tgu);
                s37.A04(sz6);
                s37.A01(3);
                C58743Tbu.A02(ub7A00, c58743Tbu);
                s37.A01(i2);
                ub7A00.DFr(0.0f, interfaceC60095U7p.ArN());
            }
            ub7A00.CsS();
            if (z2) {
                ub7A00.CsS();
            }
            C57313SlC c57313SlC = this.A03;
            if (((c57313SlC == null || !c57313SlC.A03) && AbstractC57371SmB.A00(this.A05)) || !((list = this.A08) == null || list.isEmpty())) {
                ucd.APe();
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
        return A01(interfaceC60176UCg).A02(interfaceC60176UCg.Avp(), i);
    }

    @Override // p000X.UCY
    public int Bj1(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return AbstractC56225RyY.A03(TNI.A01(A01(interfaceC60176UCg), interfaceC60176UCg.Avp()).Ay1());
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x007c A[Catch: all -> 0x0170, TryCatch #0 {all -> 0x0170, blocks: (B:60:0x000a, B:62:0x0028, B:63:0x003f, B:65:0x0043, B:67:0x004d, B:69:0x0053, B:71:0x0059, B:73:0x0063, B:75:0x006d, B:77:0x0078, B:84:0x00bd, B:91:0x00f2, B:93:0x00f6, B:95:0x00ff, B:97:0x010a, B:98:0x010d, B:100:0x0111, B:101:0x0118, B:102:0x0130, B:104:0x0134, B:105:0x0139, B:108:0x0165, B:109:0x016f, B:87:0x00cb, B:80:0x0080, B:82:0x0094, B:83:0x0096, B:90:0x00d9, B:79:0x007c), top: B:113:0x000a }] */
    @Override // p000X.UCY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC60141UAh Bjt(UCI uci, UCG ucg, long j) {
        TMJ tmjA00;
        long jA00 = j;
        C0T6.A01("TextAnnotatedStringNode:measure", 1891236841);
        try {
            TNI tniA01 = A01(ucg);
            EnumC56738STv enumC56738STvAvp = ucg.Avp();
            tniA01.A05 = 3 | (tniA01.A05 << 2);
            boolean z = true;
            if (tniA01.A03 > 1) {
                C57267Sk0 c57267Sk0 = tniA01.A07;
                TNE tne = tniA01.A0B;
                InterfaceC60178UCi interfaceC60178UCi = tniA01.A0D;
                C24750yX.A0F(interfaceC60178UCi);
                C57267Sk0 c57267Sk0A00 = AbstractC57370SmA.A00(c57267Sk0, tne, tniA01.A0C, interfaceC60178UCi, enumC56738STvAvp);
                tniA01.A07 = c57267Sk0A00;
                jA00 = c57267Sk0A00.A00(jA00, tniA01.A03);
            }
            TNS tns = tniA01.A0A;
            if (tns != null) {
                TMJ tmj = tns.A03;
                if (!tmj.A03.ArB()) {
                    C57327SlQ c57327SlQ = tns.A04;
                    if (enumC56738STvAvp == c57327SlQ.A07) {
                        long j2 = c57327SlQ.A02;
                        if (jA00 == j2 || (Constraints.A01(jA00) == Constraints.A01(j2) && Constraints.A03(jA00) == Constraints.A03(j2) && Constraints.A00(jA00) >= tmj.A00 && !tmj.A06)) {
                            TNS tns2 = tniA01.A0A;
                            C24750yX.A0F(tns2);
                            if (jA00 == tns2.A04.A02) {
                                z = false;
                            } else {
                                TNS tns3 = tniA01.A0A;
                                C24750yX.A0F(tns3);
                                tmjA00 = tns3.A03;
                            }
                        } else {
                            tmjA00 = TNI.A00(tniA01, enumC56738STvAvp, jA00);
                        }
                        float fMin = Math.min(tmjA00.A03.Ay1(), tmjA00.A01);
                        C59557TsM c59557TsM = tniA01.A08;
                        TNE tne2 = tniA01.A0B;
                        List list = tniA01.A0E;
                        if (list == null) {
                            list = C17700kr.A00;
                        }
                        int i = tniA01.A02;
                        boolean z2 = tniA01.A0F;
                        int i2 = tniA01.A04;
                        InterfaceC60178UCi interfaceC60178UCi2 = tniA01.A0D;
                        C24750yX.A0F(interfaceC60178UCi2);
                        U6H u6h = tniA01.A0C;
                        C57327SlQ c57327SlQ2 = new C57327SlQ();
                        c57327SlQ2.A03 = c59557TsM;
                        c57327SlQ2.A04 = tne2;
                        c57327SlQ2.A08 = list;
                        c57327SlQ2.A00 = i;
                        c57327SlQ2.A09 = z2;
                        c57327SlQ2.A01 = i2;
                        c57327SlQ2.A06 = interfaceC60178UCi2;
                        c57327SlQ2.A07 = enumC56738STvAvp;
                        c57327SlQ2.A05 = u6h;
                        c57327SlQ2.A02 = jA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        tniA01.A0A = new TNS(tmjA00, c57327SlQ2, TVn.A08(jA00, AbstractC56224RyX.A0K(AbstractC56225RyY.A03(fMin), AbstractC56225RyY.A03(tmjA00.A00))));
                    }
                }
            }
            TNS tns4 = tniA01.A0A;
            if (tns4 == null) {
                throw C18P.A0d(tniA01, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: ", AnonymousClass001.A0k());
            }
            tns4.A03.A03.ArB();
            if (z) {
                TVU.A03(this).A0l();
                Function1 function1 = this.A0B;
                if (function1 != null) {
                    function1.invoke(tns4);
                }
                Map linkedHashMap = this.A0F;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap(2);
                }
                C18N.A1N(T8V.A00, linkedHashMap, Math.round(tns4.A00));
                C18N.A1N(T8V.A01, linkedHashMap, Math.round(tns4.A01));
                this.A0F = linkedHashMap;
            }
            Function1 function12 = this.A09;
            if (function12 != null) {
                function12.invoke(tns4.A05);
            }
            long j3 = tns4.A02;
            int iA0A = AbstractC56224RyX.A0A(j3);
            int iA07 = AbstractC36437HSs.A07(j3);
            TUX tuxBju = uci.Bju(THp.A01(iA0A, iA0A, iA07, iA07));
            Map map = this.A0F;
            C24750yX.A0F(map);
            InterfaceC60141UAh interfaceC60141UAhBdY = ucg.BdY(map, C59831TyN.A00(tuxBju, 25), iA0A, iA07);
            C0T6.A00(-732632993);
            return interfaceC60141UAhBdY;
        } catch (Throwable th) {
            C0T6.A00(1820171427);
            throw th;
        }
    }

    @Override // p000X.UCY
    public int BkJ(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return A01(interfaceC60176UCg).A02(interfaceC60176UCg.Avp(), i);
    }

    @Override // p000X.UCY
    public int BkM(InterfaceC60139UAf interfaceC60139UAf, InterfaceC60176UCg interfaceC60176UCg, int i) {
        return AbstractC56225RyY.A03(TNI.A01(A01(interfaceC60176UCg), interfaceC60176UCg.Avp()).B0U());
    }

    @Override // p000X.UCW
    public /* synthetic */ void CDs() {
    }
}
