package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GRT {
    /* JADX WARN: Removed duplicated region for block: B:47:0x0037 A[PHI: r0 r6
      0x0037: PHI (r0v7 X.Ep6) = (r0v6 X.Ep6), (r0v18 X.Ep6) binds: [B:46:0x0035, B:62:0x0086] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r6v2 X.HT4) = (r6v1 X.HT4), (r6v4 X.HT4) binds: [B:46:0x0035, B:62:0x0086] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final BTR A00(String str, List list) {
        HT4 ht4;
        C31581Ep6 c31581Ep6;
        int iOrdinal;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            FGL fglA02 = null;
            if (obj instanceof C31590EpF) {
                ht4 = (HT4) obj;
                HT4 ht4A0J = C18N.A0J(ht4, C31589EpE.class, -1422950858, 1401748849);
                if (ht4A0J != null && (c31581Ep6 = (C31581Ep6) AbstractC165607oQ.A0H(ht4A0J, C31581Ep6.class, -1844812343, 1387894506)) != null) {
                    fglA02 = A02(c31581Ep6);
                }
                FMA fma = (FMA) ht4.A0h(FMA.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 109780401);
                arrayListA0t.add(new BTP(fglA02, (fma == null && (iOrdinal = fma.ordinal()) != 1 && iOrdinal == 2) ? C0RG.A01 : C0RG.A00, ht4.A0k()));
            } else if (obj instanceof C31597EpM) {
                ht4 = (HT4) obj;
                HT4 ht4A0J2 = C18N.A0J(ht4, C31596EpL.class, -1422950858, 20251797);
                if (ht4A0J2 != null && (c31581Ep6 = (C31581Ep6) AbstractC165607oQ.A0H(ht4A0J2, C31581Ep6.class, -1844812343, 1387894506)) != null) {
                }
                FMA fma2 = (FMA) ht4.A0h(FMA.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 109780401);
                if (fma2 == null) {
                    arrayListA0t.add(new BTP(fglA02, (fma2 == null && (iOrdinal = fma2.ordinal()) != 1 && iOrdinal == 2) ? C0RG.A01 : C0RG.A00, ht4.A0k()));
                }
            }
        }
        return new BTR(arrayListA0t, str, 31);
    }

    public static final BT1 A01(C31584Ep9 c31584Ep9) {
        String strA0t;
        Enum enumA0h;
        HT4 ht4A0O = AbstractC22353AkE.A0O(c31584Ep9, C31583Ep8.class, 1267683629, 1370305524, 152495257);
        HT4 ht4A0O2 = AbstractC22353AkE.A0O(c31584Ep9, C31582Ep7.class, 548767258, 1937550963, 1057969338);
        if (ht4A0O == null || ((strA0t = ht4A0O.A0t(-1308405420)) == null && ((enumA0h = ht4A0O.A0h(FMC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1508406375)) == null || (strA0t = enumA0h.toString()) == null))) {
            strA0t = ht4A0O2 != null ? ht4A0O2.A0t(-1390416064) : null;
        }
        return new BT1(strA0t, null, 24);
    }

    public static final FGL A02(C31581Ep6 c31581Ep6) {
        String strA03;
        Enum enumA0h;
        HT4 ht4A0O = AbstractC22353AkE.A0O(c31581Ep6, C31579Ep4.class, 751529240, 1897502943, -1528141891);
        String strA0t = ht4A0O != null ? ht4A0O.A0t(-1385596165) : null;
        HT4 ht4A0O2 = AbstractC22353AkE.A0O(c31581Ep6, C31580Ep5.class, -1929569125, -1202830366, -17904989);
        if (ht4A0O2 == null || (enumA0h = ht4A0O2.A0h(FMV.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1030410975)) == null || (strA03 = enumA0h.toString()) == null) {
            Enum enumA0h2 = c31581Ep6.A0h(FM9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1583758243);
            C24750yX.A0C(enumA0h2);
            strA03 = C24750yX.A03(enumA0h2);
        }
        FGL fgl = new FGL();
        fgl.A00 = strA03;
        fgl.A01 = strA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fgl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02f4  */
    /* JADX WARN: Type inference failed for: r1v25, types: [X.FGN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v31, types: [X.FGO, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List A03(C31605EpU c31605EpU, String str, String str2, long j) {
        HT4 ht4A0J;
        BTK btk;
        int iOrdinal;
        String strA0k;
        BT1 bt1A01;
        C17700kr c17700kr;
        C31584Ep9 c31584Ep9;
        HT4 ht4A0Q;
        C31584Ep9 c31584Ep92;
        FGP fgp;
        String strA0k2;
        HT4 ht4A0J2;
        String strA0k3;
        BT1 bt1A012;
        HT4 ht4A0Q2;
        C31584Ep9 c31584Ep93;
        C24750yX.A0G(str, 1);
        FGM fgm = new FGM();
        fgm.A01 = str;
        fgm.A02 = str2;
        fgm.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        HT4 ht4A0J3 = C18N.A0J(c31605EpU, C31604EpT.class, 25541362, 656489740);
        if (ht4A0J3 == null || (ht4A0J = C18N.A0J(ht4A0J3, C31603EpS.class, -2072136149, 547142130)) == null) {
            return C17700kr.A00;
        }
        ImmutableList immutableListA0c = ht4A0J.A0c(-1752333292, C31602EpR.class, -1545507263);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
        Iterator it = immutableListA0c.iterator();
        while (it.hasNext()) {
            HT4 ht4A0K = AbstractC165647oU.A0K(AbstractC93734aB.A0V(it), C31601EpQ.class, -1858494655, 1132566940);
            Enum enumA0h = ht4A0K.A0h(FMD.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -912123998);
            C24750yX.A0C(enumA0h);
            String strA03 = C24750yX.A03(enumA0h);
            TreeJNI treeJNIA0L = ht4A0K.A0L(791862681, C31585EpA.class, -1265453496);
            BTR btrA00 = null;
            boolA0n = null;
            Boolean boolA0n = null;
            btrA00 = null;
            BTR btrA002 = null;
            btrA00 = null;
            if (treeJNIA0L != null) {
                Integer numA0q = ECH.A0q(treeJNIA0L, 532641295);
                if (!treeJNIA0L.hasFieldValue(532641295)) {
                    numA0q = null;
                }
                Integer numA0q2 = ECH.A0q(treeJNIA0L, 1588509999);
                if (!treeJNIA0L.hasFieldValue(1588509999)) {
                    numA0q2 = null;
                }
                Integer numA0q3 = ECH.A0q(treeJNIA0L, -1914737511);
                if (!treeJNIA0L.hasFieldValue(-1914737511)) {
                    numA0q3 = null;
                }
                btk = new BTK(numA0q, numA0q2, numA0q3, treeJNIA0L.hasFieldValue(-1461311530) ? ECH.A0q(treeJNIA0L, -1461311530) : null, 5);
            } else {
                btk = null;
            }
            HT4 ht4A0J4 = C18N.A0J(ht4A0K, C31600EpP.class, -1399907075, 1308546204);
            if (ht4A0J4 != null) {
                Enum enumA0h2 = ht4A0J4.A0h(EnumC32491FMj.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1370341692);
                C24750yX.A0C(enumA0h2);
                EnumC32491FMj enumC32491FMj = (EnumC32491FMj) enumA0h2;
                iOrdinal = enumC32491FMj != null ? enumC32491FMj.ordinal() : -1;
            }
            if (iOrdinal == 2) {
                HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0J4, C31595EpK.class, 583685726, -530002825, -143101035);
                Integer num = C0RG.A00;
                Integer num2 = C0RG.A01;
                String strA0r = AbstractC22356AkH.A0r(ht4A0J4, -1221270899);
                HT4 ht4A0J5 = C18N.A0J(ht4A0J4, C31586EpB.class, 3029410, 1815468953);
                if (ht4A0J5 == null || (strA0k = ht4A0J5.A0k()) == null) {
                    strA0k = "";
                }
                if (ht4A0O == null || (ht4A0Q = ECF.A0Q(ht4A0O, C31592EpH.class, 626840503)) == null || (c31584Ep92 = (C31584Ep9) AbstractC165607oQ.A0H(ht4A0Q, C31584Ep9.class, 1369521480, 1462930501)) == null) {
                    bt1A01 = null;
                    if (ht4A0O == null) {
                        c17700kr = C17700kr.A00;
                    }
                    C18O.A1M(num, 2, num2);
                    FGP fgp2 = new FGP();
                    fgp2.A09 = strA03;
                    fgp2.A05 = num;
                    fgp2.A00 = btk;
                    fgp2.A04 = num2;
                    fgp2.A03 = fgm;
                    fgp2.A08 = strA0r;
                    fgp2.A07 = strA0k;
                    fgp2.A02 = bt1A01;
                    fgp2.A0A = c17700kr;
                    fgp2.A01 = btrA00;
                    fgp2.A06 = "";
                    fgp = fgp2;
                } else {
                    bt1A01 = A01(c31584Ep92);
                }
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0O, C31594EpJ.class, 1231590090, 1309564642);
                ?? A1R = AnonymousClass177.A1R(immutableListA0x);
                Iterator it2 = immutableListA0x.iterator();
                while (it2.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                    String strA0t = ht4A0V.A0t(-1221270899);
                    String strA0k4 = ht4A0V.A0k();
                    HT4 ht4A0Q3 = ECF.A0Q(ht4A0V, C31593EpI.class, -1947853406);
                    A1R.add(new BTO((ht4A0Q3 == null || (c31584Ep9 = (C31584Ep9) AbstractC165607oQ.A0H(ht4A0Q3, C31584Ep9.class, 1369521480, 1462930501)) == null) ? null : A01(c31584Ep9), strA0t, strA0k4, 15));
                }
                HT4 ht4A0J6 = C18N.A0J(ht4A0O, C31591EpG.class, 1403966503, 953331453);
                c17700kr = A1R;
                if (ht4A0J6 != null) {
                    ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4A0J6, C31590EpF.class, 241352577, 328552924);
                    Enum enumA0h3 = ht4A0J6.A0h(FMB.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -962590849);
                    btrA00 = A00(enumA0h3 != null ? enumA0h3.toString() : null, immutableListA0x2);
                    c17700kr = A1R;
                }
                C18O.A1M(num, 2, num2);
                FGP fgp22 = new FGP();
                fgp22.A09 = strA03;
                fgp22.A05 = num;
                fgp22.A00 = btk;
                fgp22.A04 = num2;
                fgp22.A03 = fgm;
                fgp22.A08 = strA0r;
                fgp22.A07 = strA0k;
                fgp22.A02 = bt1A01;
                fgp22.A0A = c17700kr;
                fgp22.A01 = btrA00;
                fgp22.A06 = "";
                fgp = fgp22;
            } else if (iOrdinal == 3) {
                HT4 ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J4, C31599EpO.class, -15331355, -823172162, -363956772);
                Integer num3 = C0RG.A01;
                String strA0r2 = AbstractC22356AkH.A0r(ht4A0J4, -1221270899);
                HT4 ht4A0J7 = C18N.A0J(ht4A0J4, C31586EpB.class, 3029410, 1815468953);
                if (ht4A0J7 == null || (strA0k2 = ht4A0J7.A0k()) == null) {
                    strA0k2 = "";
                }
                if (ht4A0O2 != null && (ht4A0J2 = C18N.A0J(ht4A0O2, C31598EpN.class, 1403966503, -961111011)) != null) {
                    ImmutableList immutableListA0x3 = AbstractC165607oQ.A0x(ht4A0J2, C31597EpM.class, 241352577, 1379960279);
                    Enum enumA0h4 = ht4A0J2.A0h(FMB.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -962590849);
                    btrA002 = A00(enumA0h4 != null ? enumA0h4.toString() : null, immutableListA0x3);
                }
                C24750yX.A0G(num3, 2);
                ?? fgn = new FGN();
                fgn.A07 = strA03;
                fgn.A04 = num3;
                fgn.A00 = btk;
                fgn.A03 = num3;
                fgn.A02 = fgm;
                fgn.A06 = strA0r2;
                fgn.A05 = strA0k2;
                fgn.A01 = btrA002;
                fgp = fgn;
            } else if (iOrdinal == 1) {
                HT4 ht4A0O3 = AbstractC22353AkE.A0O(ht4A0J4, C31588EpD.class, 1424616841, -1704904030, -2101671667);
                Integer num4 = C0RG.A0C;
                Integer num5 = C0RG.A01;
                String strA0r3 = AbstractC22356AkH.A0r(ht4A0J4, -1221270899);
                HT4 ht4A0J8 = C18N.A0J(ht4A0J4, C31586EpB.class, 3029410, 1815468953);
                if (ht4A0J8 == null || (strA0k3 = ht4A0J8.A0k()) == null) {
                    strA0k3 = "";
                }
                if (ht4A0O3 == null || (ht4A0Q2 = ECF.A0Q(ht4A0O3, C31587EpC.class, -130623100)) == null || (c31584Ep93 = (C31584Ep9) AbstractC165607oQ.A0H(ht4A0Q2, C31584Ep9.class, 1369521480, 1462930501)) == null) {
                    bt1A012 = null;
                    if (ht4A0O3 != null) {
                    }
                    C18O.A1M(num4, 2, num5);
                    ?? fgo = new FGO();
                    fgo.A08 = strA03;
                    fgo.A05 = num4;
                    fgo.A00 = btk;
                    fgo.A04 = num5;
                    fgo.A02 = fgm;
                    fgo.A07 = strA0r3;
                    fgo.A06 = strA0k3;
                    fgo.A01 = bt1A012;
                    fgo.A03 = boolA0n;
                    fgp = fgo;
                } else {
                    bt1A012 = A01(c31584Ep93);
                }
                if (ht4A0O3.hasFieldValue(1375792975)) {
                    boolA0n = AbstractC22355AkG.A0n(ht4A0O3, 1375792975);
                }
                C18O.A1M(num4, 2, num5);
                ?? fgo2 = new FGO();
                fgo2.A08 = strA03;
                fgo2.A05 = num4;
                fgo2.A00 = btk;
                fgo2.A04 = num5;
                fgo2.A02 = fgm;
                fgo2.A07 = strA0r3;
                fgo2.A06 = strA0k3;
                fgo2.A01 = bt1A012;
                fgo2.A03 = boolA0n;
                fgp = fgo2;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0y.add(fgp);
        }
        return arrayListA0y;
    }
}
