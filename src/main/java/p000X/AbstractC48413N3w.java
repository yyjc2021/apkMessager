package p000X;

import com.fbpay.w3c.CardDetails;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.N3w, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48413N3w {
    public MTP A00;
    public boolean A01;

    public static String A02(MTP mtp) {
        return AbstractC47068Mbm.A00(mtp.A01.A03());
    }

    public Integer A03() {
        return this instanceof C45163LUf ? C0RG.A00 : this instanceof C45166LUi ? C0RG.A05 : this instanceof C45165LUh ? C0RG.A1G : this instanceof C45164LUg ? C0RG.A0C : this instanceof C45168LUk ? ((C45168LUk) this).A08.A07.A0A.A0B ? C0RG.A0u : C0RG.A0j : this instanceof C45162LUe ? C0RG.A0Y : this instanceof C45161LUd ? C0RG.A01 : this instanceof C45167LUj ? C0RG.A04 : C0RG.A03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if (r0 != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer A04() {
        boolean z;
        if (!(this instanceof C45163LUf)) {
            if (!(this instanceof C45166LUi) && !(this instanceof C45165LUh)) {
                if (this instanceof C45164LUg) {
                    z = ((C45164LUg) this).A06;
                } else {
                    if (this instanceof C45168LUk) {
                        C45168LUk c45168LUk = (C45168LUk) this;
                        if (!c45168LUk.A0F) {
                            C48213Mw2 c48213Mw2 = c45168LUk.A08.A07;
                            if (!c48213Mw2.A0A.A0B && c48213Mw2.A05.A04 == MHL.A02) {
                                return C0RG.A0C;
                            }
                        }
                        return C0RG.A00;
                    }
                    if (this instanceof C45162LUe) {
                        z = ((C45162LUe) this).A04;
                    } else if (this instanceof C45161LUd) {
                        z = ((C45161LUd) this).A04;
                    } else if (!(this instanceof C45167LUj)) {
                        return C0RG.A0j;
                    }
                }
            }
            return C0RG.A01;
        }
        C45163LUf c45163LUf = (C45163LUf) this;
        NG9 ng9 = c45163LUf.A02;
        C24750yX.A0G(ng9, 0);
        C99424kh c99424kh = ng9.A0D;
        c99424kh.A00.Ac6(AbstractC47622MlR.A02);
        z = c45163LUf.A05;
    }

    @NeverInline
    public final void A05() {
        this.A01 = true;
        MTP mtp = this.A00;
        if (mtp == null) {
            C24750yX.A0O("bottomsheetContainer");
            throw C0RU.createAndThrow();
        }
        mtp.A02.A02();
    }

    public final void A06() {
        MTP mtp = this.A00;
        if (mtp == null) {
            C24750yX.A0O("bottomsheetContainer");
            throw C0RU.createAndThrow();
        }
        AbstractC48413N3w abstractC48413N3w = (AbstractC48413N3w) mtp.A03.A0U();
        if (abstractC48413N3w == null) {
            mtp.A02.A02();
        } else {
            C41892JrD.A01(mtp.A02, AbstractC47067Mbl.A00(mtp.A00, abstractC48413N3w));
            mtp.A01 = abstractC48413N3w;
        }
    }

    public final void A07(AbstractC48413N3w abstractC48413N3w) {
        MTP mtp = this.A00;
        if (mtp == null) {
            C24750yX.A0O("bottomsheetContainer");
            throw C0RU.createAndThrow();
        }
        abstractC48413N3w.A00 = mtp;
        mtp.A03.addLast(mtp.A01);
        C41892JrD.A01(mtp.A02, AbstractC47067Mbl.A00(mtp.A00, abstractC48413N3w));
        mtp.A01 = abstractC48413N3w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public void A08(Integer num) {
        ?? r6;
        NG9 ng9;
        C45160LUc c45160LUc;
        NG9 ng92;
        CardDetails cardDetails;
        Integer num2;
        BTK btk;
        C45160LUc c45160LUc2;
        C45160LUc c45160LUc3;
        String str;
        if (!(this instanceof C45163LUf)) {
            if (this instanceof C45166LUi) {
                C45166LUi c45166LUi = (C45166LUi) this;
                C24750yX.A0G(num, 0);
                NG9 ng93 = c45166LUi.A00;
                NHF.A02(ng93, ng93.A07.A0A.A01, num);
                Integer num3 = C0RG.A00;
                N4U.A01(ng93, new BTK(EnumC99524kr.A06, num3, num3), num, c45166LUi.A02);
                c45160LUc2 = c45166LUi;
            } else if (this instanceof C45165LUh) {
                C45165LUh c45165LUh = (C45165LUh) this;
                C24750yX.A0G(num, 0);
                NG9 ng94 = c45165LUh.A04;
                C24750yX.A0G(ng94, 0);
                C48213Mw2 c48213Mw2 = ng94.A07;
                Integer num4 = C0RG.A00;
                EnumC99524kr enumC99524krA00 = NNm.A00(c48213Mw2, num4);
                NMR.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, enumC99524krA00 != null ? enumC99524krA00.value : null, AbstractC44813L6s.A0m("bottomsheet_dismiss_method", AbstractC47042MbM.A00(num), NEQ.A00.A00(ng94, null)), false), ng94, "DECLINED_CONFIRM_DETAILS_SAVE");
                Integer num5 = C0RG.A0Y;
                Integer num6 = C0RG.A15;
                Integer num7 = C0RG.A01;
                C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng94, num5, num6, num7, C0RG.A0N);
                BTP btp = ng94.A07.A09.A01;
                AbstractC47037MbH.A00(ng94, c99544ktA00, btp);
                AbstractC47039MbJ.A00(c99544ktA00, new BTK(EnumC99524kr.A06, num7, num4), false, null);
                AbstractC47038MbI.A00(c99544ktA00, btp);
                NG9.A01(ng94, c99544ktA00);
                c45160LUc2 = c45165LUh;
            } else if (this instanceof C45164LUg) {
                C45164LUg c45164LUg = (C45164LUg) this;
                C24750yX.A0G(num, 0);
                ng92 = c45164LUg.A03;
                cardDetails = c45164LUg.A05;
                num2 = C0RG.A01;
                btk = new BTK(EnumC99524kr.A04, num2, C0RG.A00, c45164LUg.A04());
                C18O.A1K(ng92, 0, cardDetails);
                C48213Mw2 c48213Mw22 = ng92.A07;
                N4d.A01(c48213Mw22, btk, C0RG.A0N);
                NHD.A00(c48213Mw22, ng92.A0D, btk, null, ng92.A0N, "onHybridSaveDeclined");
                NNj.A02(ng92, btk);
                c45160LUc3 = c45164LUg;
            } else if (this instanceof C45168LUk) {
                C45168LUk c45168LUk = (C45168LUk) this;
                C24750yX.A0G(num, 0);
                if (AbstractC22359AkK.A1Y(c45168LUk.A05.getValue())) {
                    return;
                }
                NG9 ng95 = c45168LUk.A08;
                String strA00 = C45168LUk.A00(c45168LUk);
                Integer num8 = C0RG.A00;
                BTK btk2 = c45168LUk.A09;
                AbstractC93764aE.A0k(0, ng95, num8, btk2);
                C48213Mw2 c48213Mw23 = ng95.A07;
                C46102LqD c46102LqD = c48213Mw23.A0A;
                Integer num9 = C0RG.A0N;
                C24750yX.A0G(num9, 0);
                c46102LqD.A02 = num9;
                String strA002 = AbstractC47055MbZ.A00(c48213Mw23, ng95.A0D);
                AbstractC18130li.A0Q("CANCELED_CVV_VERIFICATION");
                LinkedHashMap linkedHashMapA0m = AbstractC44813L6s.A0m("bottomsheet_dismiss_method", AbstractC47042MbM.A00(num), AbstractC44813L6s.A0m("FAILED_CVV_VERIFICATION_ERRORS", strA00, NEQ.A00.A00(ng95, null)));
                C99424kh c99424kh = ng95.A0D;
                C48213Mw2 c48213Mw24 = ng95.A07;
                LinkedHashMap linkedHashMapA05 = C05A.A05(linkedHashMapA0m, NPe.A04(c48213Mw24, c99424kh));
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA05);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    if (entryA13.getValue() != null) {
                        AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
                    }
                }
                EnumC99524kr enumC99524krA002 = NNm.A00(c48213Mw24, num8);
                NMR.A00(new C46101LqC(null, null, null, null, null, null, null, null, strA002, enumC99524krA002 != null ? enumC99524krA002.value : null, linkedHashMapA10, false), ng95, "CANCELED_CVV_VERIFICATION");
                if (!c46102LqD.A0B) {
                    N4U.A01(ng95, btk2, C0RG.A0u, num8);
                }
                Integer num10 = C0RG.A0Y;
                C99544kt c99544ktA002 = AbstractC47035MbF.A00(ng95, num10, num10, C0RG.A01, num9);
                BTP btpA00 = NG9.A00(ng95, c99544ktA002);
                AbstractC47039MbJ.A00(c99544ktA002, btk2, null, num8);
                NMT.A02(ng95, c99544ktA002, btpA00);
                NG9.A01(ng95, c99544ktA002);
                c45160LUc2 = c45168LUk;
            } else {
                if (this instanceof C45162LUe) {
                    C45162LUe c45162LUe = (C45162LUe) this;
                    r6 = 0;
                    C24750yX.A0G(num, 0);
                    ng9 = c45162LUe.A01;
                    c45160LUc = c45162LUe;
                } else if (this instanceof C45161LUd) {
                    C45161LUd c45161LUd = (C45161LUd) this;
                    C24750yX.A0G(num, 0);
                    NG9 ng96 = c45161LUd.A01;
                    C24750yX.A0G(ng96, 0);
                    MHW mhw = MHW.A03;
                    C48213Mw2 c48213Mw25 = ng96.A07;
                    LinkedHashMap linkedHashMapA052 = C05A.A05(N4V.A01(c48213Mw25), AbstractC93754aD.A0y("bottomsheet_dismiss_method", AbstractC47042MbM.A00(num), C18N.A17("presented_end_of_session", String.valueOf(c48213Mw25.A03.A07))));
                    boolean zA01 = NMV.A01(ng96);
                    String strA003 = AbstractC48725NNn.A00(c48213Mw25);
                    EnumC99524kr enumC99524kr = EnumC99524kr.A03;
                    C46101LqC c46101LqC = new C46101LqC(null, null, null, null, null, null, null, null, strA003, enumC99524kr.value, linkedHashMapA052, zA01);
                    Integer num11 = C0RG.A01;
                    Integer num12 = C0RG.A00;
                    NHE.A00(c46101LqC, mhw, ng96, new BTK(enumC99524kr, num11, num12), "DECLINED_SAVE");
                    NNj.A02(ng96, new BTK(enumC99524kr, num11, num12));
                    NMQ.A02(ng96, num11);
                    c45160LUc2 = c45161LUd;
                } else if (this instanceof C45167LUj) {
                    C45167LUj c45167LUj = (C45167LUj) this;
                    r6 = 0;
                    C24750yX.A0G(num, 0);
                    ng9 = c45167LUj.A02;
                    NHF.A02(ng9, ng9.A07.A08.A00, num);
                    c45160LUc = c45167LUj;
                } else {
                    C45160LUc c45160LUc4 = (C45160LUc) this;
                    NG9 ng97 = c45160LUc4.A01;
                    BTK btk3 = c45160LUc4.A02;
                    boolean zA0Q = C24750yX.A0Q(0, ng97, btk3);
                    C99414kg c99414kg = ng97.A0C;
                    c99414kg.A01.A04(new C45158LUa(c99414kg, 0), "INCREASE", "PAYMENT_AUTOFILL", zA0Q);
                    ng97.A07.A05.A00++;
                    AbstractC48723NNk.A02(ng97, btk3, C0RG.A00);
                    c45160LUc2 = c45160LUc4;
                }
                Integer num13 = C0RG.A00;
                EnumC99524kr enumC99524kr2 = EnumC99524kr.A03;
                BTK btk4 = new BTK(enumC99524kr2, num13, num13);
                C24750yX.A0G(ng9, r6);
                C48213Mw2 c48213Mw26 = ng9.A07;
                N4d.A01(c48213Mw26, btk4, C0RG.A0N);
                C0NX c0nx = ng9.A0N;
                C99424kh c99424kh2 = ng9.A0D;
                NHD.A00(c48213Mw26, c99424kh2, btk4, null, c0nx, "onContactUsageDeclined");
                AbstractC48723NNk.A02(ng9, btk4, null);
                MHW mhw2 = MHW.A03;
                boolean zA012 = NMV.A01(ng9);
                String str2 = enumC99524kr2.value;
                C48213Mw2 c48213Mw27 = ng9.A07;
                NHE.A00(new C46101LqC(null, null, null, null, null, null, null, null, AbstractC48725NNn.A00(c48213Mw27), str2, AbstractC44813L6s.A0m("wallet_supplemented_data_value_sources", AbstractC48722NNi.A00(c48213Mw27), C18O.A0x("bottomsheet_dismiss_method", AbstractC47042MbM.A00(num))), zA012), mhw2, ng9, new BTK(enumC99524kr2, num13, num13), "DECLINED_AUTOFILL");
                AbstractC47052MbW.A00(c48213Mw26, null, c99424kh2, r6);
                NMQ.A02(ng9, num13);
                c45160LUc2 = c45160LUc;
                if (NQJ.A0E(c48213Mw26, c99424kh2, (Integer) c48213Mw26.A08.A00.A00)) {
                    LVK lvk = ng9.A0M;
                    c45160LUc2 = c45160LUc;
                    if (lvk != null) {
                        M1G m1gA05 = lvk.A05();
                        m1gA05.postDelayed(new OEY(m1gA05, ng9, 5, 200L), 200L);
                        c45160LUc2 = c45160LUc;
                    }
                }
            }
            c45160LUc2.A05();
        }
        C45163LUf c45163LUf = (C45163LUf) this;
        C24750yX.A0G(num, 0);
        ng92 = c45163LUf.A02;
        cardDetails = c45163LUf.A04;
        num2 = C0RG.A01;
        btk = new BTK(EnumC99524kr.A06, num2, C0RG.A00, c45163LUf.A04());
        c45160LUc3 = c45163LUf;
        boolean zA0V = C24750yX.A0V(ng92, cardDetails);
        EnumC99524kr enumC99524kr3 = (EnumC99524kr) btk.A01;
        if (enumC99524kr3 != EnumC99524kr.A04) {
            C48213Mw2 c48213Mw28 = ng92.A07;
            N4d.A01(c48213Mw28, btk, C0RG.A0N);
            NHD.A00(c48213Mw28, ng92.A0D, btk, null, ng92.A0N, "onPaymentSaveDeclined");
            NNj.A02(ng92, btk);
        }
        ng92.A07.A09.A04 = zA0V;
        boolean zA07 = NQ7.A07(cardDetails);
        C24750yX.A0G(enumC99524kr3, zA0V ? 1 : 0);
        C48213Mw2 c48213Mw29 = ng92.A07;
        if (zA07) {
            C46082Lpj c46082Lpj = c48213Mw29.A05;
            MHL mhl = c46082Lpj.A04;
            str = mhl == MHL.A02 ? "DECLINED_SAVE" : (mhl == MHL.A04 && c46082Lpj.A08) ? "DECLINED_RE_OPT_IN" : "DECLINED_ADD_NEW_CARD";
        } else {
            str = c48213Mw29.A05.A04 == MHL.A02 ? "DECLINED_PARTIAL_SAVE" : "DECLINED_PARTIAL_ADD_NEW_CARD";
        }
        NMR.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, enumC99524kr3.value, AbstractC44813L6s.A0m("bottomsheet_dismiss_method", AbstractC47042MbM.A00(num), NEQ.A00.A00(ng92, null)), NMV.A01(ng92)), ng92, str);
        NMQ.A03(ng92, num2);
        c45160LUc2 = c45160LUc3;
        c45160LUc2.A05();
    }

    public boolean A09() {
        if (this instanceof C45163LUf) {
            return AnonymousClass001.A1S(((C45163LUf) this).A01);
        }
        if ((this instanceof C45166LUi) || (this instanceof C45165LUh)) {
            return false;
        }
        if (this instanceof C45164LUg) {
            return true;
        }
        if (this instanceof C45168LUk) {
            return false;
        }
        return (this instanceof C45162LUe) || (this instanceof C45161LUd) || (this instanceof C45167LUj);
    }

    public boolean A0A() {
        if ((this instanceof C45163LUf) || (this instanceof C45166LUi) || (this instanceof C45165LUh) || (this instanceof C45164LUg) || (this instanceof C45168LUk)) {
            return true;
        }
        return ((this instanceof C45162LUe) || (this instanceof C45161LUd) || (this instanceof C45167LUj)) ? false : true;
    }
}
