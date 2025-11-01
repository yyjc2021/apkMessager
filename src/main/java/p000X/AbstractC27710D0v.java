package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import redex.C$StoreFenceHelper;

/* renamed from: X.D0v, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27710D0v {
    /* JADX WARN: Removed duplicated region for block: B:32:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0181 A[PHI: r4
      0x0181: PHI (r4v7 int) = (r4v6 int), (r4v12 int) binds: [B:42:0x017e, B:31:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0185 A[PHI: r3 r4
      0x0185: PHI (r3v11 int) = (r3v10 int), (r3v14 int) binds: [B:45:0x0182, B:34:0x0133] A[DONT_GENERATE, DONT_INLINE]
      0x0185: PHI (r4v8 int) = (r4v7 int), (r4v11 int) binds: [B:45:0x0182, B:34:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C23923BRa A00(BKO bko) {
        HT4 ht4A0G;
        HT4 ht4A0J;
        HT4 ht4A0O;
        HT4 ht4;
        String strA0n;
        String strA0l;
        String strA0m;
        int iA01;
        int intValue;
        int iA012;
        TreeJNI treeJNIA0L;
        TreeJNI treeJNIA0L2;
        HT4 ht4A0J2;
        if (bko == null || (ht4A0G = AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(bko, BKK.class, -738997328, -2062447355), 0)) == null || (ht4A0J = C18N.A0J(ht4A0G, BKJ.class, 103772132, 2025681229)) == null || (ht4A0O = AbstractC22353AkE.A0O(ht4A0J, BKI.class, 20177218, 82650203, -486795646)) == null || (ht4 = (HT4) ht4A0O.A0K(-1647430219, BKG.class, 160564779)) == null) {
            return null;
        }
        HT4 ht4A0G2 = AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(bko, BKH.class, -1422944994, 972827787), 0);
        HT4 ht4A0K = ht4A0G2 != null ? AbstractC165647oU.A0K(ht4A0G2, BKF.class, 2087374144, -1123471744) : null;
        HT4 ht4A0J3 = C18N.A0J(bko, BKM.class, -191501435, 398162796);
        HT4 ht4A0K2 = ht4A0J3 != null ? AbstractC165647oU.A0K(ht4A0J3, BKS.class, -367267907, -843345563) : null;
        HT4 ht4A0J4 = C18N.A0J(bko, BKL.class, -2020953226, 904860929);
        String strA0m2 = ht4.A0m();
        if (strA0m2 == null) {
            throw AnonymousClass001.A0O();
        }
        String strA0t = ht4.A0t(752641086);
        String strA0t2 = ht4.A0t(-2093564771);
        String strA0t3 = ht4.A0t(-659020924);
        float fA05 = AbstractC165607oQ.A05(ht4) / AbstractC165607oQ.A04(ht4);
        long intValue2 = ht4.getIntValue(115581542);
        String strA0t4 = ht4.A0t(-384329461);
        PlayerOrigin playerOrigin = C23923BRa.A04;
        C9HK c9hk = new C9HK();
        c9hk.A05 = strA0t;
        c9hk.A06 = strA0t2;
        c9hk.A03 = strA0t3;
        c9hk.A00 = fA05;
        c9hk.A01 = intValue2;
        c9hk.A04 = strA0t4;
        c9hk.A02 = playerOrigin;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String strA0q = AbstractC22361AkM.A0q(bko, BKN.class, 954925063, 777524682);
        if (ht4A0K == null || (ht4A0J2 = C18N.A0J(ht4A0K, BKE.class, 178023924, 814450845)) == null) {
            strA0n = null;
            if (ht4A0K == null) {
                strA0l = null;
                strA0m = null;
            }
            if (ht4A0K2 != null || (treeJNIA0L2 = ht4A0K2.A0L(467831673, BKQ.class, 218410258)) == null) {
                iA01 = 0;
                if (ht4A0K2 == null) {
                    intValue = 0;
                    if (ht4A0K2 != null) {
                        TreeJNI treeJNIA0L3 = ht4A0K2.A0L(-348125081, BKR.class, -347291159);
                        iA012 = treeJNIA0L3 != null ? AbstractC22354AkF.A01(treeJNIA0L3) : 0;
                    }
                }
                C23904BQh c23904BQh = new C23904BQh();
                c23904BQh.A05 = strA0q;
                c23904BQh.A06 = strA0n;
                c23904BQh.A04 = strA0l;
                c23904BQh.A03 = strA0m;
                c23904BQh.A01 = iA01;
                c23904BQh.A00 = intValue;
                c23904BQh.A02 = iA012;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                BRZ brz = ht4A0J4 != null ? new BRZ(ht4A0J4.A0t(111948), ht4A0J4.A0t(3629208), ht4A0J4.A0t(-1201929984), 5) : null;
                C23923BRa c23923BRa = new C23923BRa();
                c23923BRa.A03 = strA0m2;
                c23923BRa.A02 = c9hk;
                c23923BRa.A01 = c23904BQh;
                c23923BRa.A00 = brz;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23923BRa;
            }
            iA01 = AbstractC22354AkF.A01(treeJNIA0L2);
            treeJNIA0L = ht4A0K2.A0L(-1120985297, BKP.class, 1175793760);
            if (treeJNIA0L == null) {
                intValue = treeJNIA0L.getIntValue(395195139);
            }
            TreeJNI treeJNIA0L32 = ht4A0K2.A0L(-348125081, BKR.class, -347291159);
            if (treeJNIA0L32 != null) {
            }
            C23904BQh c23904BQh2 = new C23904BQh();
            c23904BQh2.A05 = strA0q;
            c23904BQh2.A06 = strA0n;
            c23904BQh2.A04 = strA0l;
            c23904BQh2.A03 = strA0m;
            c23904BQh2.A01 = iA01;
            c23904BQh2.A00 = intValue;
            c23904BQh2.A02 = iA012;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (ht4A0J4 != null) {
            }
            C23923BRa c23923BRa2 = new C23923BRa();
            c23923BRa2.A03 = strA0m2;
            c23923BRa2.A02 = c9hk;
            c23923BRa2.A01 = c23904BQh2;
            c23923BRa2.A00 = brz;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23923BRa2;
        }
        strA0n = ht4A0J2.A0n();
        strA0l = ht4A0K.A0l();
        strA0m = ht4A0K.A0m();
        if (ht4A0K2 != null) {
            iA01 = 0;
            if (ht4A0K2 == null) {
                treeJNIA0L = ht4A0K2.A0L(-1120985297, BKP.class, 1175793760);
                if (treeJNIA0L == null) {
                }
                TreeJNI treeJNIA0L322 = ht4A0K2.A0L(-348125081, BKR.class, -347291159);
                if (treeJNIA0L322 != null) {
                }
            }
        }
        C23904BQh c23904BQh22 = new C23904BQh();
        c23904BQh22.A05 = strA0q;
        c23904BQh22.A06 = strA0n;
        c23904BQh22.A04 = strA0l;
        c23904BQh22.A03 = strA0m;
        c23904BQh22.A01 = iA01;
        c23904BQh22.A00 = intValue;
        c23904BQh22.A02 = iA012;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (ht4A0J4 != null) {
        }
        C23923BRa c23923BRa22 = new C23923BRa();
        c23923BRa22.A03 = strA0m2;
        c23923BRa22.A02 = c9hk;
        c23923BRa22.A01 = c23904BQh22;
        c23923BRa22.A00 = brz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23923BRa22;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0157 A[PHI: r5
      0x0157: PHI (r5v5 int) = (r5v4 int), (r5v8 int) binds: [B:39:0x0154, B:31:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C23923BRa A01(BN0 bn0) {
        HT4 ht4A0J;
        HT4 ht4A0O;
        HT4 ht4;
        String strA0n;
        String strA0l;
        int iA01;
        int intValue;
        TreeJNI treeJNIA0L;
        TreeJNI treeJNIA0L2;
        TreeJNI treeJNIA0L3;
        HT4 ht4A0J2;
        String strA0m = null;
        if (bn0 != null) {
            int iA012 = 0;
            HT4 ht4A0G = AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(bn0, C23818BMx.class, -738997328, -1259614519), 0);
            if (ht4A0G != null && (ht4A0J = C18N.A0J(ht4A0G, C23817BMw.class, 103772132, 1288812682)) != null && (ht4A0O = AbstractC22353AkE.A0O(ht4A0J, C23816BMv.class, 20177218, 82650203, -439650595)) != null && (ht4 = (HT4) ht4A0O.A0K(82081962, C23814BMt.class, 1935661413)) != null) {
                HT4 ht4A0G2 = AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(bn0, C23815BMu.class, -1422944994, 448811862), 0);
                HT4 ht4A0K = ht4A0G2 != null ? AbstractC165647oU.A0K(ht4A0G2, C23809BMo.class, 347412058, -2029983716) : null;
                HT4 ht4A0J3 = C18N.A0J(bn0, C23819BMy.class, -191501435, -1925793552);
                HT4 ht4A0K2 = ht4A0J3 != null ? AbstractC165647oU.A0K(ht4A0J3, C23813BMs.class, 340584704, -489346352) : null;
                String strA0m2 = ht4.A0m();
                if (strA0m2 == null) {
                    throw AnonymousClass001.A0O();
                }
                String strA0t = ht4.A0t(752641086);
                String strA0t2 = ht4.A0t(-2093564771);
                String strA0t3 = ht4.A0t(-659020924);
                float fA05 = AbstractC165607oQ.A05(ht4) / AbstractC165607oQ.A04(ht4);
                long intValue2 = ht4.getIntValue(115581542);
                String strA0t4 = ht4.A0t(-384329461);
                PlayerOrigin playerOrigin = C23923BRa.A04;
                C9HK c9hk = new C9HK();
                c9hk.A05 = strA0t;
                c9hk.A06 = strA0t2;
                c9hk.A03 = strA0t3;
                c9hk.A00 = fA05;
                c9hk.A01 = intValue2;
                c9hk.A04 = strA0t4;
                c9hk.A02 = playerOrigin;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String strA0q = AbstractC22361AkM.A0q(bn0, C23820BMz.class, 954925063, -824836197);
                if (ht4A0K == null || (ht4A0J2 = C18N.A0J(ht4A0K, C23808BMn.class, 178023924, -2140163227)) == null) {
                    strA0n = null;
                    if (ht4A0K == null) {
                        strA0l = null;
                    }
                    if (ht4A0K2 != null || (treeJNIA0L3 = ht4A0K2.A0L(467831673, C23811BMq.class, -761437176)) == null) {
                        iA01 = 0;
                        if (ht4A0K2 == null) {
                            intValue = 0;
                            if (ht4A0K2 != null) {
                                treeJNIA0L = ht4A0K2.A0L(-348125081, C23812BMr.class, 2100308201);
                                if (treeJNIA0L != null) {
                                    iA012 = AbstractC22354AkF.A01(treeJNIA0L);
                                }
                            }
                        }
                        C23904BQh c23904BQh = new C23904BQh();
                        c23904BQh.A05 = strA0q;
                        c23904BQh.A06 = strA0n;
                        c23904BQh.A04 = strA0l;
                        c23904BQh.A03 = strA0m;
                        c23904BQh.A01 = iA01;
                        c23904BQh.A00 = intValue;
                        c23904BQh.A02 = iA012;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C23923BRa c23923BRa = new C23923BRa();
                        c23923BRa.A03 = strA0m2;
                        c23923BRa.A02 = c9hk;
                        c23923BRa.A01 = c23904BQh;
                        c23923BRa.A00 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c23923BRa;
                    }
                    iA01 = AbstractC22354AkF.A01(treeJNIA0L3);
                    treeJNIA0L2 = ht4A0K2.A0L(-1120985297, C23810BMp.class, 1516165206);
                    if (treeJNIA0L2 == null) {
                        intValue = treeJNIA0L2.getIntValue(395195139);
                    }
                    treeJNIA0L = ht4A0K2.A0L(-348125081, C23812BMr.class, 2100308201);
                    if (treeJNIA0L != null) {
                    }
                    C23904BQh c23904BQh2 = new C23904BQh();
                    c23904BQh2.A05 = strA0q;
                    c23904BQh2.A06 = strA0n;
                    c23904BQh2.A04 = strA0l;
                    c23904BQh2.A03 = strA0m;
                    c23904BQh2.A01 = iA01;
                    c23904BQh2.A00 = intValue;
                    c23904BQh2.A02 = iA012;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C23923BRa c23923BRa2 = new C23923BRa();
                    c23923BRa2.A03 = strA0m2;
                    c23923BRa2.A02 = c9hk;
                    c23923BRa2.A01 = c23904BQh2;
                    c23923BRa2.A00 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c23923BRa2;
                }
                strA0n = ht4A0J2.A0n();
                strA0l = ht4A0K.A0l();
                strA0m = ht4A0K.A0m();
                if (ht4A0K2 != null) {
                    iA01 = 0;
                    if (ht4A0K2 == null) {
                        treeJNIA0L2 = ht4A0K2.A0L(-1120985297, C23810BMp.class, 1516165206);
                        if (treeJNIA0L2 == null) {
                        }
                        treeJNIA0L = ht4A0K2.A0L(-348125081, C23812BMr.class, 2100308201);
                        if (treeJNIA0L != null) {
                        }
                    }
                }
                C23904BQh c23904BQh22 = new C23904BQh();
                c23904BQh22.A05 = strA0q;
                c23904BQh22.A06 = strA0n;
                c23904BQh22.A04 = strA0l;
                c23904BQh22.A03 = strA0m;
                c23904BQh22.A01 = iA01;
                c23904BQh22.A00 = intValue;
                c23904BQh22.A02 = iA012;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C23923BRa c23923BRa22 = new C23923BRa();
                c23923BRa22.A03 = strA0m2;
                c23923BRa22.A02 = c9hk;
                c23923BRa22.A01 = c23904BQh22;
                c23923BRa22.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23923BRa22;
            }
        }
        return null;
    }
}
