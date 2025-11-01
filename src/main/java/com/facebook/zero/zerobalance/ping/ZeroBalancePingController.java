package com.facebook.zero.zerobalance.ping;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC272018e;
import p000X.AbstractC41861sQ;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC90794Lp;
import p000X.C02P;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C36881iW;
import p000X.C40330J9z;
import p000X.C40691qE;
import p000X.C41597JkD;
import p000X.C43315Kd7;
import p000X.C45K;
import p000X.C48c;
import p000X.C4A5;
import p000X.C4LV;
import p000X.C57412hj;
import p000X.C57422hk;
import p000X.C5F2;
import p000X.C62112rg;
import p000X.EnumC57432hl;
import p000X.EnumC680438g;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC76283et;
import p000X.InterfaceC76493fQ;
import p000X.InterfaceC879347t;
import p000X.InterfaceC90234Iy;
import p000X.THF;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class ZeroBalancePingController {
    public C4LV A00;
    public EnumC57432hl A01;
    public EnumC57432hl A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public InterfaceC879347t A07;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C4A5 A0I;
    public final C57422hk A0J;
    public final C36881iW A0K;
    public final C57412hj A0L;
    public final Runnable A0M;
    public final ConcurrentHashMap A0N;
    public final InterfaceC12750aj A0O;
    public final C02P A0P;
    public final C0M4 A0Q;
    public final C0M4 A0R;
    public final C0M4 A0S;
    public final C0M4 A0T;
    public final C0M4 A0U;
    public final Set A0W;
    public final C40691qE A0V = (C40691qE) C272118f.A01(16691);
    public final InterfaceC12750aj A0X = new C271918d(114732);
    public final AbstractC90794Lp A08 = (AbstractC90794Lp) C272118f.A01(98397);
    public final C0M4 A0D = new C271818c(16494);

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.2hr.<init>(com.facebook.auth.usersession.FbUserSession, com.facebook.zero.zerobalance.ping.ZeroBalancePingController):void, class status: GENERATED_AND_UNLOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    public ZeroBalancePingController() {
        /*
            Method dump skipped, instructions count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.zero.zerobalance.ping.ZeroBalancePingController.<init>():void");
    }

    public static THF A00(ZeroBalancePingController zeroBalancePingController) {
        String strA01 = A01(zeroBalancePingController);
        return (THF) ((strA01.hashCode() == 203206891 && strA01.equals("smart_timeout")) ? zeroBalancePingController.A0U : zeroBalancePingController.A0T).get();
    }

    public static String A01(ZeroBalancePingController zeroBalancePingController) {
        return ((InterfaceC76493fQ) zeroBalancePingController.A0S.get()).D7e() ? "smart_timeout" : zeroBalancePingController.A0V.A05("enable_redirect_detection") ? "zero_balance_redirect" : XplatRemoteAsset.UNKNOWN;
    }

    public static void A02(EnumC57432hl enumC57432hl, ZeroBalancePingController zeroBalancePingController, String str) {
        zeroBalancePingController.A01 = enumC57432hl;
        Iterator it = zeroBalancePingController.A0W.iterator();
        while (it.hasNext()) {
            ((C45K) it.next()).onDetectionFinished(enumC57432hl, str, FbInjector.A00());
        }
        if (C18N.A1X(zeroBalancePingController.A0I, 72341998183194751L) && zeroBalancePingController.A0P == C02P.A0D && enumC57432hl == EnumC57432hl.FULL_BALANCE) {
            C48c c48cA0V = C18P.A0V(zeroBalancePingController.A0Q);
            c48cA0V.Co4(C18N.A0T(C18O.A0N().A0A));
            c48cA0V.commit();
        }
        zeroBalancePingController.A06 = false;
    }

    public static void A03(ZeroBalancePingController zeroBalancePingController, String str, boolean z) {
        int i;
        if (!"wifi".equals(((C57422hk) AbstractC272018e.A08(FbInjector.A00(), null, 16826)).A02()) || zeroBalancePingController.A04(str)) {
            try {
                C36881iW c36881iW = zeroBalancePingController.A0K;
                i = !c36881iW.A09(C36881iW.A02()).isEmpty() ? Integer.parseInt(c36881iW.A09(C36881iW.A02())) : -1;
            } catch (NumberFormatException e) {
                C18960nH.A05(ZeroBalancePingController.class, "Failed translating carrier string to carrier ID (int)", e);
                i = -2;
            }
            String strA0C = zeroBalancePingController.A0K.A0C(AbstractC41861sQ.A01((String) zeroBalancePingController.A0O.get()));
            if (strA0C == null) {
                strA0C = "";
            }
            C40330J9z c40330J9z = new C40330J9z();
            c40330J9z.A00 = i;
            c40330J9z.A02 = "";
            c40330J9z.A01 = strA0C;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C41597JkD c41597JkD = (C41597JkD) C272118f.A01(115621);
            if (z) {
                AbstractC42681u7.A02(null, null, new C43315Kd7(c41597JkD, str, null, EnumC680438g.A04, c40330J9z, i, 0), AbstractC43031uk.A06(C0RG.A0N), 3);
            } else {
                String strA01 = A01(zeroBalancePingController);
                AbstractC42681u7.A02(null, null, new C43315Kd7(c41597JkD, str, null, (203206891 == strA01.hashCode() && strA01.equals("smart_timeout")) ? EnumC680438g.A04 : EnumC680438g.A02, c40330J9z, i, 1), AbstractC43031uk.A06(C0RG.A0N), 3);
            }
        }
    }

    private boolean A04(String str) {
        if (str.equals("upsell_flow_start") || str.equals("upsell_flow_end")) {
            return true;
        }
        C0M4 c0m4 = this.A0B;
        return C18N.A1X(C18N.A0N(c0m4), 36310632785576958L) ? C18N.A1X(C18N.A0N(c0m4), 36314240545530032L) : C18N.A1W(C18N.A0Q(this.A0Q), C18N.A0T(C18O.A0N().A02));
    }

    public EnumC57432hl A05() {
        if (this.A03 && !this.A04) {
            C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) this.A0R.get(), "zero_balance_detection_ground_truth_comparison");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("zb_value", this.A01.toString());
                c62112rgA0A.A7f("ground_truth_zb_value", this.A02.toString());
                c62112rgA0A.Beo();
            }
        }
        return this.A01;
    }

    public void A06(C45K c45k) {
        if (c45k != null) {
            this.A0W.add(c45k);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x003d A[Catch: all -> 0x0165, TryCatch #0 {, blocks: (B:66:0x0001, B:68:0x0005, B:69:0x0009, B:71:0x0027, B:73:0x0032, B:74:0x003a, B:75:0x003d, B:77:0x0045, B:79:0x0050, B:80:0x0055, B:83:0x0077, B:85:0x00b3, B:87:0x00b9, B:88:0x00c8, B:90:0x00d7, B:91:0x00df, B:93:0x00e3, B:95:0x00e7, B:97:0x00ef, B:98:0x00f2, B:100:0x00ff, B:102:0x0107, B:103:0x0109, B:104:0x0114, B:105:0x0117, B:116:0x0158, B:108:0x0120, B:110:0x0128, B:111:0x0138, B:113:0x0140, B:114:0x0150, B:72:0x002f), top: B:125:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0045 A[Catch: all -> 0x0165, TryCatch #0 {, blocks: (B:66:0x0001, B:68:0x0005, B:69:0x0009, B:71:0x0027, B:73:0x0032, B:74:0x003a, B:75:0x003d, B:77:0x0045, B:79:0x0050, B:80:0x0055, B:83:0x0077, B:85:0x00b3, B:87:0x00b9, B:88:0x00c8, B:90:0x00d7, B:91:0x00df, B:93:0x00e3, B:95:0x00e7, B:97:0x00ef, B:98:0x00f2, B:100:0x00ff, B:102:0x0107, B:103:0x0109, B:104:0x0114, B:105:0x0117, B:116:0x0158, B:108:0x0120, B:110:0x0128, B:111:0x0138, B:113:0x0140, B:114:0x0150, B:72:0x002f), top: B:125:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0055 A[Catch: all -> 0x0165, TryCatch #0 {, blocks: (B:66:0x0001, B:68:0x0005, B:69:0x0009, B:71:0x0027, B:73:0x0032, B:74:0x003a, B:75:0x003d, B:77:0x0045, B:79:0x0050, B:80:0x0055, B:83:0x0077, B:85:0x00b3, B:87:0x00b9, B:88:0x00c8, B:90:0x00d7, B:91:0x00df, B:93:0x00e3, B:95:0x00e7, B:97:0x00ef, B:98:0x00f2, B:100:0x00ff, B:102:0x0107, B:103:0x0109, B:104:0x0114, B:105:0x0117, B:116:0x0158, B:108:0x0120, B:110:0x0128, B:111:0x0138, B:113:0x0140, B:114:0x0150, B:72:0x002f), top: B:125:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00c8 A[Catch: all -> 0x0165, TryCatch #0 {, blocks: (B:66:0x0001, B:68:0x0005, B:69:0x0009, B:71:0x0027, B:73:0x0032, B:74:0x003a, B:75:0x003d, B:77:0x0045, B:79:0x0050, B:80:0x0055, B:83:0x0077, B:85:0x00b3, B:87:0x00b9, B:88:0x00c8, B:90:0x00d7, B:91:0x00df, B:93:0x00e3, B:95:0x00e7, B:97:0x00ef, B:98:0x00f2, B:100:0x00ff, B:102:0x0107, B:103:0x0109, B:104:0x0114, B:105:0x0117, B:116:0x0158, B:108:0x0120, B:110:0x0128, B:111:0x0138, B:113:0x0140, B:114:0x0150, B:72:0x002f), top: B:125:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00d7 A[Catch: all -> 0x0165, TryCatch #0 {, blocks: (B:66:0x0001, B:68:0x0005, B:69:0x0009, B:71:0x0027, B:73:0x0032, B:74:0x003a, B:75:0x003d, B:77:0x0045, B:79:0x0050, B:80:0x0055, B:83:0x0077, B:85:0x00b3, B:87:0x00b9, B:88:0x00c8, B:90:0x00d7, B:91:0x00df, B:93:0x00e3, B:95:0x00e7, B:97:0x00ef, B:98:0x00f2, B:100:0x00ff, B:102:0x0107, B:103:0x0109, B:104:0x0114, B:105:0x0117, B:116:0x0158, B:108:0x0120, B:110:0x0128, B:111:0x0138, B:113:0x0140, B:114:0x0150, B:72:0x002f), top: B:125:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00f2 A[Catch: all -> 0x0165, TryCatch #0 {, blocks: (B:66:0x0001, B:68:0x0005, B:69:0x0009, B:71:0x0027, B:73:0x0032, B:74:0x003a, B:75:0x003d, B:77:0x0045, B:79:0x0050, B:80:0x0055, B:83:0x0077, B:85:0x00b3, B:87:0x00b9, B:88:0x00c8, B:90:0x00d7, B:91:0x00df, B:93:0x00e3, B:95:0x00e7, B:97:0x00ef, B:98:0x00f2, B:100:0x00ff, B:102:0x0107, B:103:0x0109, B:104:0x0114, B:105:0x0117, B:116:0x0158, B:108:0x0120, B:110:0x0128, B:111:0x0138, B:113:0x0140, B:114:0x0150, B:72:0x002f), top: B:125:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A07(String str) {
        boolean zA1X;
        String strA0C;
        C0M4 c0m4;
        Integer numChD;
        C57422hk c57422hk = (C57422hk) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 16826);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        if (A08(C1BN.A06(interfaceC90234Iy))) {
            switch (str.hashCode()) {
                case -2098345483:
                    if (str.equals("newsfeed_pulldown")) {
                        if (!C18P.A1Y(this.A0X)) {
                            break;
                        }
                    }
                    C4A5 c4a5A03 = C1CO.A03();
                    if (!this.A05 && C18N.A1X(c4a5A03, 72343200774039241L)) {
                        A03(this, str, false);
                        break;
                    } else {
                        C36881iW c36881iW = this.A0K;
                        String strA09 = c36881iW.A09(C36881iW.A02());
                        String strA01 = A01(this);
                        strA0C = c36881iW.A0C(AbstractC41861sQ.A01((String) this.A0O.get()));
                        if (strA0C == null) {
                            strA0C = "";
                        }
                        C0M4 c0m42 = this.A0E;
                        C5F2 c5f2 = (C5F2) c0m42.get();
                        C57422hk c57422hk2 = this.A0J;
                        String strA02 = c57422hk2.A02();
                        String strA012 = c57422hk2.A01();
                        c0m4 = this.A0B;
                        long jA01 = c5f2.A01(strA09, strA01, strA0C, str, strA02, strA012, C18N.A1X(C18N.A0N(c0m4), 36311277023529957L));
                        ((C5F2) c0m42.get()).A02(jA01, "zbd_init_attempt");
                        if (!"wifi".equals(c57422hk.A02()) && !A04(str)) {
                            ((C5F2) c0m42.get()).A04(jA01, "zbd_disabled_on_wifi", "no zbd ping on wifi");
                            break;
                        } else {
                            if (C18N.A1X(C18N.A0O(c0m4), 36311277022284763L)) {
                                String strA013 = A01(this);
                                numChD = ((InterfaceC76283et) ((strA013.hashCode() == 203206891 && strA013.equals("smart_timeout")) ? this.A0H : this.A0G).get()).ChD(str, jA01);
                            } else {
                                numChD = A00(this).A00(str);
                            }
                            if ((numChD != C0RG.A0Y || numChD == C0RG.A0C) && !"periodic".equals(str)) {
                                this.A06 = true;
                                break;
                            }
                        }
                    }
                    break;
                case -1624587368:
                    if (str.equals("inbox_pull_to_refresh")) {
                        zA1X = C18N.A1X(C18N.A0O(this.A0B), 36311277023267809L);
                        if (zA1X) {
                        }
                    }
                    C4A5 c4a5A032 = C1CO.A03();
                    if (!this.A05) {
                        C36881iW c36881iW2 = this.A0K;
                        String strA092 = c36881iW2.A09(C36881iW.A02());
                        String strA014 = A01(this);
                        strA0C = c36881iW2.A0C(AbstractC41861sQ.A01((String) this.A0O.get()));
                        if (strA0C == null) {
                        }
                        C0M4 c0m422 = this.A0E;
                        C5F2 c5f22 = (C5F2) c0m422.get();
                        C57422hk c57422hk22 = this.A0J;
                        String strA022 = c57422hk22.A02();
                        String strA0122 = c57422hk22.A01();
                        c0m4 = this.A0B;
                        long jA012 = c5f22.A01(strA092, strA014, strA0C, str, strA022, strA0122, C18N.A1X(C18N.A0N(c0m4), 36311277023529957L));
                        ((C5F2) c0m422.get()).A02(jA012, "zbd_init_attempt");
                        if (!"wifi".equals(c57422hk.A02())) {
                            if (C18N.A1X(C18N.A0O(c0m4), 36311277022284763L)) {
                            }
                            if (numChD != C0RG.A0Y) {
                                this.A06 = true;
                                break;
                            } else {
                                this.A06 = true;
                            }
                            break;
                        }
                        break;
                    }
                    break;
                case -959146321:
                    if (str.equals("chatd_disconnect")) {
                        zA1X = C18N.A1X(C18N.A0O(this.A0B), 36311277023202272L);
                        if (zA1X) {
                        }
                    }
                    C4A5 c4a5A0322 = C1CO.A03();
                    if (!this.A05) {
                    }
                    break;
                case 971174440:
                    if (str.equals("fetch_batch_feed")) {
                        if (!C18P.A1Y(this.A0X)) {
                            C4A5 c4a5A03222 = C1CO.A03();
                            if (!this.A05) {
                            }
                        }
                    }
                    break;
            }
        } else {
            EnumC57432hl enumC57432hl = EnumC57432hl.DISABLED;
            this.A01 = enumC57432hl;
            this.A02 = enumC57432hl;
        }
    }

    public boolean A08(FbUserSession fbUserSession) {
        return ((InterfaceC76493fQ) this.A0S.get()).D7g(fbUserSession);
    }
}
