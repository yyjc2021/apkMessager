package p000X;

import android.content.Context;
import com.facebook.common.perftest.base.PerfTestConfigBase;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.litho.LithoView;
import java.util.List;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jsc */
/* loaded from: classes8.dex */
public final class C41967Jsc {
    public static L6A A00(L02 l02, int i) {
        Object objBLy = l02.BLy(i);
        if (objBLy instanceof L0Z) {
            return ((L0Z) objBLy).Asa();
        }
        if (objBLy instanceof BaseModelWithTree) {
            objBLy = AbstractC41082Jbr.A00((Tree) objBLy, C119085j7.class, 537206042);
        } else if (!(objBLy instanceof L6A)) {
            return null;
        }
        return (L6A) objBLy;
    }

    public static boolean A01(int i) {
        switch (i) {
            case 62:
            case 69:
            case 80:
            case 49856:
            case 49894:
            case 49909:
            case 49914:
            case 50033:
            case 50272:
            case 50314:
            case 50616:
                return true;
            default:
                return false;
        }
    }

    public static String[] A02() {
        return new String[]{"bloksContext", "fbUserSession", "template"};
    }

    public JYS A03(Context context, int i) {
        C24750yX.A0G(context, 1);
        switch (i) {
            case 50540:
                return (JYS) AbstractC272018e.A05(115281);
            case 50694:
                return C38909IcF.A00;
            case 50764:
                return C38913IcJ.A00;
            case 50896:
                return C38910IcG.A00;
            case 50912:
                return C38914IcK.A00;
            case 51037:
                return C38912IcI.A00;
            case 51056:
                return C38911IcH.A00;
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C37247Hlo A04(Context context, JO5 jo5, C41575Jjr c41575Jjr, L02 l02, C118825ig c118825ig) {
        boolean z;
        C41681s6 c41681s6;
        C1GB c1gbA00;
        C37548Hsh c37548Hsh;
        IXK ixk;
        String strBGC;
        int iHashCode;
        C1GB c1gbA002;
        C24750yX.A0G(context, 1);
        if (l02.BGX() != 50147) {
            return null;
        }
        C37247Hlo c37247Hlo = new C37247Hlo(context);
        c37247Hlo.A0T = false;
        c37247Hlo.A0N = false;
        c37247Hlo.A0S = false;
        c37247Hlo.A0M = false;
        c37247Hlo.A0R = false;
        c37247Hlo.A0L = false;
        c37247Hlo.A0P = false;
        c37247Hlo.A0O = false;
        c37247Hlo.A0V = true;
        c37247Hlo.A0Q = false;
        c37247Hlo.A03 = 0;
        c37247Hlo.A05 = -1;
        c37247Hlo.A01 = -1.0f;
        c37247Hlo.A02 = -1;
        c37247Hlo.A00 = -1.0f;
        c37247Hlo.A0U = false;
        c37247Hlo.A06 = AbstractC36435HSq.A0Y();
        c37247Hlo.A04 = 0;
        c37247Hlo.A07 = C271918d.A00(115287);
        c37247Hlo.A08 = C271918d.A00(431);
        C07550Bi c07550BiA00 = AnonymousClass051.A00(AnonymousClass050.defaultInstance);
        AbstractC272018e.A0F(AbstractC36435HSq.A0t(c37247Hlo.A08));
        try {
            AbstractC272018e.A0F((C61612qq) C273418w.A0D(C273318u.A00(16922)));
            try {
                C272118f.A01(16474);
                Random random = (Random) AbstractC272018e.A05(131137);
                boolean zA1U = AnonymousClass001.A1U(C272118f.A01(131145));
                AbstractC272018e.A0D();
                AbstractC77993jo abstractC77993jo = (AbstractC77993jo) c37247Hlo.A07.get();
                C24750yX.A0G(abstractC77993jo, 0);
                C24750yX.A0G(C1BN.A02(), 0);
                if (!AbstractC28351Dx.A01 ? !(zA1U || C18N.A1X(C1CO.A08(), 36320206255177801L) || random.nextInt(5000) == 0) : !PerfTestConfigBase.A01) {
                    abstractC77993jo = null;
                }
                c07550BiA00.A02 = abstractC77993jo;
                c07550BiA00.A06 = "NTListScreenView";
                C41681s6 c41681s62 = new C41681s6(context, AbstractC41741sC.A00(context, null, c07550BiA00.A00()), null);
                c37247Hlo.A09 = c41681s62;
                c37247Hlo.A0D = new C44101wk(c41681s62);
                c37247Hlo.A0G = c41575Jjr;
                LithoView lithoView = new LithoView(c41681s62);
                c37247Hlo.A0C = lithoView;
                LithoView lithoView2 = new LithoView(c41681s62);
                c37247Hlo.A0B = lithoView2;
                LithoView lithoView3 = new LithoView(c41681s62);
                c37247Hlo.A0A = lithoView3;
                c37247Hlo.addView(lithoView);
                c37247Hlo.addView(lithoView2);
                c37247Hlo.addView(lithoView3);
                c37247Hlo.A0K = AnonymousClass001.A0t();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C42033JuD.A05();
                ((C4QR) c37247Hlo.A07.get()).A00 = null;
                c37247Hlo.A0G = c41575Jjr;
                if (l02 instanceof HTZ) {
                    z = true;
                    c37247Hlo.A0J = c118825ig;
                } else {
                    C36600HaB.A01(c118825ig);
                    z = false;
                    c37247Hlo.A0J = AbstractC40439JEi.A00(AbstractC40439JEi.A00(c41575Jjr.A00, "customBottomsheet2"), "NTListScreenView");
                }
                c37247Hlo.A0V = false;
                c37247Hlo.A0Q = AnonymousClass001.A1N(jo5.A00 ? 1 : 0);
                c37247Hlo.A0F = jo5;
                L02 l02B0l = l02.B0l(38);
                if (l02B0l == null || (iHashCode = (strBGC = l02B0l.BGC(41, "VISIBLE")).hashCode()) == 2402104 || iHashCode != 1184726098 || !strBGC.equals("VISIBLE")) {
                    LithoView lithoView4 = c37247Hlo.A0C;
                    c41681s6 = c37247Hlo.A09;
                    C37247Hlo.A02(AbstractC474926y.A01(c41681s6, null).A00, c41681s6, lithoView4);
                    c37247Hlo.A0T = c37247Hlo.A0N;
                    c37247Hlo.A05 = -1;
                    c37247Hlo.A01 = -1.0f;
                    c37247Hlo.A0N = false;
                } else {
                    c37247Hlo.A0N = true;
                    c37247Hlo.A0T = true;
                    c37247Hlo.A05 = L02.A00(l02B0l, -1.0f, 36);
                    c37247Hlo.A01 = l02B0l.Ap7(38, -1.0f);
                    if (z) {
                        c1gbA002 = C37247Hlo.A01(c37247Hlo, c37247Hlo.A0J, l02B0l.AeZ(35));
                    } else {
                        C118825ig c118825igA00 = AbstractC40439JEi.A00(AbstractC40439JEi.A00(c41575Jjr.A00, "customBottomsheet2"), "NTListScreenView_Top");
                        c1gbA002 = C37247Hlo.A00(JU1.A00(l02B0l, c118825igA00, 35), c37247Hlo, c118825igA00);
                    }
                    LithoView lithoView5 = c37247Hlo.A0C;
                    c41681s6 = c37247Hlo.A09;
                    C37247Hlo.A02(c1gbA002, c41681s6, lithoView5);
                }
                C118825ig c118825igA002 = z ? c37247Hlo.A0J : AbstractC40439JEi.A00(AbstractC40439JEi.A00(c41575Jjr.A00, "customBottomsheet2"), "NTListScreenView_Items");
                if (l02.BLy(35) != null) {
                    c37247Hlo.A0S = true;
                    c37247Hlo.A0M = true;
                    LithoView lithoView6 = c37247Hlo.A0B;
                    AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c37247Hlo.A0J, 42);
                    AbstractC41993JtO abstractC41993JtOA052 = C36597Ha8.A05(l02, c37247Hlo.A0J, 41);
                    if (abstractC41993JtOA05 == null && abstractC41993JtOA052 == null) {
                        c37548Hsh = null;
                    } else {
                        c37548Hsh = new C37548Hsh();
                        c37548Hsh.A03 = false;
                        c37548Hsh.A02 = false;
                        c37548Hsh.A04 = false;
                        c37548Hsh.A01 = abstractC41993JtOA05;
                        c37548Hsh.A00 = abstractC41993JtOA052;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    if (z) {
                        List listAeZ = l02.AeZ(35);
                        IXS ixs = new IXS();
                        ixs.A02 = listAeZ;
                        ixs.A01 = c118825igA002;
                        ixk = ixs;
                    } else {
                        JU1 ju1A00 = JU1.A00(l02, c118825igA002, 35);
                        IXK ixk2 = new IXK();
                        ixk2.A00 = new C40771JRq(ju1A00, c37247Hlo, c118825igA002);
                        ixk = ixk2;
                    }
                    c37247Hlo.A0E = new C52082Sn();
                    C2Sd c2SdA05 = C2SV.A05(c37247Hlo.A09);
                    c2SdA05.A2W(ixk);
                    c2SdA05.A2X(c37247Hlo.A0E);
                    c2SdA05.A2P(null);
                    c2SdA05.A2a(true);
                    c2SdA05.A0q(100.0f);
                    if (c37247Hlo.A0Q) {
                        C2SX c2sx = new C2SX();
                        C44261x0 c44261x0A00 = AbstractC1287864x.A00();
                        c44261x0A00.A08 = true;
                        C2SY c2syA0P = AbstractC36440HSv.A0P(c2sx, c44261x0A00);
                        C2SW c2sw = new C2SW();
                        c2sw.A02 = Integer.MIN_VALUE;
                        AbstractC22358AkJ.A1L(c2sw, c2syA0P, c2SdA05);
                    } else {
                        c2SdA05.A0b(100.0f);
                    }
                    if (c37548Hsh != null) {
                        c2SdA05.A2R(c37548Hsh);
                    }
                    C37247Hlo.A02(c2SdA05.A2N(), c41681s6, lithoView6);
                } else {
                    C37247Hlo.A02(AbstractC474926y.A01(c41681s6, null).A00, c41681s6, c37247Hlo.A0B);
                    c37247Hlo.A0S = c37247Hlo.A0M;
                    c37247Hlo.A0M = false;
                }
                L02 l02B0l2 = l02.B0l(36);
                if (l02B0l2 == null || !l02B0l2.BGC(41, "VISIBLE").equals("VISIBLE")) {
                    C37247Hlo.A02(AbstractC474926y.A01(c41681s6, null).A00, c41681s6, c37247Hlo.A0A);
                    c37247Hlo.A0R = c37247Hlo.A0L;
                    c37247Hlo.A0L = false;
                } else {
                    c37247Hlo.A0R = true;
                    c37247Hlo.A0L = true;
                    boolean z2 = l02B0l2.getBoolean(42, false);
                    c37247Hlo.A0O = z2;
                    if (z2 && c37247Hlo.A0I == null) {
                        HU6 hu6 = new HU6(c37247Hlo.getRootView(), false);
                        c37247Hlo.A0I = hu6;
                        DW7 dw7 = new DW7(c37247Hlo, 9);
                        c37247Hlo.A0H = dw7;
                        hu6.A04(dw7);
                    }
                    c37247Hlo.A02 = L02.A00(l02B0l2, -1.0f, 36);
                    c37247Hlo.A00 = l02B0l2.Ap7(38, -1.0f);
                    if (z) {
                        c1gbA00 = C37247Hlo.A01(c37247Hlo, c37247Hlo.A0J, l02B0l2.AeZ(35));
                    } else {
                        C118825ig c118825igA003 = AbstractC40439JEi.A00(AbstractC40439JEi.A00(c41575Jjr.A00, "customBottomsheet2"), "NTListScreenView_Bottom");
                        c1gbA00 = C37247Hlo.A00(JU1.A00(l02B0l2, c118825igA003, 35), c37247Hlo, c118825igA003);
                    }
                    C37247Hlo.A02(c1gbA00, c41681s6, c37247Hlo.A0A);
                }
                for (int i = 0; i < c37247Hlo.A0K.size(); i++) {
                    C41956JsR c41956JsR = (C41956JsR) c37247Hlo.A0K.get(i);
                    c41956JsR.A07.removeView(c41956JsR.A00);
                }
                c37247Hlo.A0K = AnonymousClass001.A0t();
                List listAeZ2 = l02.AeZ(40);
                for (int i2 = 0; i2 < listAeZ2.size(); i2++) {
                    c37247Hlo.A0K.add(new C41956JsR(c37247Hlo, (L02) listAeZ2.get(i2), z ? c37247Hlo.A0J : AbstractC40439JEi.A00(AbstractC40439JEi.A00(c41575Jjr.A00, "customBottomsheet2"), "NTListScreenView_AbsoluteItem"), z));
                }
                int iAf3 = l02.Af3(c37247Hlo.A0J, 45, 49, 0);
                if (iAf3 == 0) {
                    return c37247Hlo;
                }
                AbstractC36440HSv.A0x(c37247Hlo, iAf3);
                return c37247Hlo;
            } finally {
                AbstractC272018e.A0D();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
