package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.D2m */
/* loaded from: classes6.dex */
public final class C27751D2m {
    public final ExecutorService A00 = (ExecutorService) C272118f.A01(16421);

    /* JADX WARN: Removed duplicated region for block: B:159:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00da A[PHI: r10
      0x00da: PHI (r10v1 int) = (r10v0 int), (r10v5 int), (r10v5 int), (r10v5 int) binds: [B:252:0x0264, B:168:0x00c6, B:170:0x00d2, B:172:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x026d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C23906BQj A00(Context context, C58462jc c58462jc) {
        C23941BRs c23941BRs;
        C23906BQj c23906BQj;
        HT4 ht4;
        int iA01;
        int iA012;
        HashMap mapA0w;
        HT4 ht4A0J;
        String strA0l;
        C58462jc c58462jcA0K;
        HT4 ht4A0J2;
        C58462jc c58462jcA0K2;
        C1CQ c1cq;
        ImmutableList immutableListA1K;
        HT4 ht4A0G;
        HT4 ht4A0N;
        HT4 ht4A0J3;
        String strA0l2;
        ImmutableList immutableListA1K2;
        HT4 ht4A0N2;
        HT4 ht4A0J4;
        C58462jc c58462jcA0K3;
        HT4 ht4A0J5;
        String strA0i;
        C58462jc c58462jcA0K4;
        HT4 ht4A0J6;
        C58462jc c58462jcA0K5;
        TreeJNI treeJNIA0L;
        HT4 ht4A0J7;
        C58462jc c58462jcA0K6;
        TreeJNI treeJNIA0L2;
        if (c58462jc == null || (ht4 = (HT4) c58462jc.A0V(C58462jc.class, -1210869866)) == null) {
            c23941BRs = null;
            c23906BQj = new C23906BQj();
            c23906BQj.A07 = null;
            c23906BQj.A05 = null;
            c23906BQj.A03 = null;
            c23906BQj.A06 = null;
            c23906BQj.A08 = null;
            c23906BQj.A04 = null;
            c23906BQj.A02 = null;
            c23906BQj.A00 = null;
        } else {
            String strA0m = ht4.A0m();
            String strA0l3 = ht4.A0l();
            EnumC121675o9 enumC121675o9 = (EnumC121675o9) ht4.A0h(EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -617021961);
            HT4 ht42 = (HT4) ht4.A0P(C58462jc.class, -1227432989);
            String strA0i2 = null;
            String strA0n = ht42 != null ? ht42.A0n() : null;
            TreeJNI treeJNIA0L3 = c58462jc.A0L(48314632, C58462jc.class, -21949344);
            if (treeJNIA0L3 != null) {
                boolean z = treeJNIA0L3.getBooleanValue(-1638622174) && enumC121675o9 != EnumC121675o9.ARE_FRIENDS;
                C58462jc c58462jcA0K7 = C18N.A0K(c58462jc, -578835181, 1300323656);
                if (c58462jcA0K7 == null || (c58462jcA0K6 = C18N.A0K(c58462jcA0K7, -842362209, -448729289)) == null || (treeJNIA0L2 = c58462jcA0K6.A0L(445974727, C58462jc.class, 947974536)) == null) {
                    iA01 = 0;
                    if (c58462jcA0K7 != null) {
                    }
                    String str = "";
                    if (strA0i2 == null) {
                        strA0i2 = "";
                    }
                    C23941BRs c23941BRs2 = new C23941BRs(iA01, strA0i2, 2);
                    if (c58462jcA0K7 != null || (c58462jcA0K5 = C18N.A0K(c58462jcA0K7, -842362209, -448729289)) == null || (treeJNIA0L = c58462jcA0K5.A0L(1563798003, C58462jc.class, -1270889078)) == null) {
                        iA012 = 0;
                        if (c58462jcA0K7 == null) {
                            String strA0i3 = "";
                            c23941BRs = new C23941BRs(iA012, strA0i3, 2);
                            if (c58462jcA0K7 != null && (c58462jcA0K3 = C18N.A0K(c58462jcA0K7, -842362209, -448729289)) != null) {
                                TreeJNI treeJNIA0L4 = c58462jcA0K3.A0L(1003689066, C58462jc.class, 45572982);
                                iA01 = treeJNIA0L4 != null ? AbstractC22354AkF.A01(treeJNIA0L4) : 0;
                                ht4A0J5 = C18N.A0J(c58462jcA0K3, C58462jc.class, 1003689066, 45572982);
                                if (ht4A0J5 != null && (strA0i = ht4A0J5.A0i()) != null) {
                                    str = strA0i;
                                }
                            }
                            C23941BRs c23941BRs3 = new C23941BRs(iA01, str, 2);
                            mapA0w = AnonymousClass001.A0w();
                            ht4A0J = C18N.A0J(ht4, C58462jc.class, -485238799, -1038892061);
                            strA0l = null;
                            if ((ht4A0J != null ? ht4A0J.A0l() : null) != null) {
                                mapA0w.put("IMMERSIVE_PROFILE_HOMETOWN", AbstractC22359AkK.A11(context.getResources(), String.valueOf(ht4A0J != null ? ht4A0J.A0l() : null), 2132023760));
                            }
                            c58462jcA0K = C18N.A0K(ht4, 1397352475, -1037892887);
                            if (c58462jcA0K != null && (immutableListA1K2 = c58462jcA0K.A1K(96356950, 708123309)) != null && AbstractC165607oQ.A1b(immutableListA1K2)) {
                                Resources resources = context.getResources();
                                HT4 ht4A0G2 = AbstractC165607oQ.A0G(immutableListA1K2, 0);
                                mapA0w.put("IMMERSIVE_PROFILE_WORK_EXPERIENCES", AbstractC22359AkK.A11(resources, String.valueOf((ht4A0G2 != null || (ht4A0N2 = AbstractC22353AkE.A0N(ht4A0G2, C58462jc.class, -502424837)) == null || (ht4A0J4 = C18N.A0J(ht4A0N2, C58462jc.class, 1193469627, 227783514)) == null) ? null : ht4A0J4.A0l()), 2132023761));
                            }
                            ht4A0J2 = C18N.A0J(ht4, C58462jc.class, 1468405873, -2048052836);
                            if (ht4A0J2 != null && (strA0l2 = ht4A0J2.A0l()) != null) {
                                mapA0w.put("IMMERSIVE_PROFILE_CURRENT_CITY", AbstractC22359AkK.A11(context.getResources(), String.valueOf(strA0l2), 2132023758));
                            }
                            c58462jcA0K2 = C18N.A0K(ht4, -1063887310, -995529512);
                            if (c58462jcA0K2 != null && (immutableListA1K = c58462jcA0K2.A1K(96356950, 1462221604)) != null && AbstractC165607oQ.A1b(immutableListA1K)) {
                                Resources resources2 = context.getResources();
                                ht4A0G = AbstractC165607oQ.A0G(immutableListA1K, 0);
                                if (ht4A0G != null && (ht4A0N = AbstractC22353AkE.A0N(ht4A0G, C58462jc.class, -1639949100)) != null && (ht4A0J3 = C18N.A0J(ht4A0N, C58462jc.class, -907977868, -980294791)) != null) {
                                    strA0l = ht4A0J3.A0l();
                                }
                                mapA0w.put("IMMERSIVE_PROFILE_EDUCATIONAL_EXPERIENCES", AbstractC22359AkK.A11(resources2, String.valueOf(strA0l), 2132023759));
                            }
                            if (enumC121675o9 == null) {
                                c1cq = null;
                            } else {
                                int iOrdinal = enumC121675o9.ordinal();
                                c1cq = iOrdinal != 1 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 2 ? C1CQ.UNKNOWN : C1CQ.CANNOT_REQUEST : C1CQ.OUTGOING_REQUEST : C1CQ.INCOMING_REQUEST : C1CQ.CAN_REQUEST : C1CQ.ARE_FRIENDS;
                            }
                            Boolean boolValueOf = Boolean.valueOf(z);
                            c23906BQj = new C23906BQj();
                            c23906BQj.A07 = strA0m;
                            c23906BQj.A05 = strA0l3;
                            c23906BQj.A03 = c1cq;
                            c23906BQj.A06 = strA0n;
                            c23906BQj.A08 = mapA0w;
                            c23906BQj.A04 = boolValueOf;
                            c23906BQj.A02 = c23941BRs3;
                            c23906BQj.A00 = c23941BRs2;
                        }
                    } else {
                        iA012 = AbstractC22354AkF.A01(treeJNIA0L);
                    }
                    c58462jcA0K4 = C18N.A0K(c58462jcA0K7, -842362209, -448729289);
                    if (c58462jcA0K4 != null || (ht4A0J6 = C18N.A0J(c58462jcA0K4, C58462jc.class, 1563798003, -1270889078)) == null || (strA0i3 = ht4A0J6.A0i()) == null) {
                    }
                    c23941BRs = new C23941BRs(iA012, strA0i3, 2);
                    if (c58462jcA0K7 != null) {
                        TreeJNI treeJNIA0L42 = c58462jcA0K3.A0L(1003689066, C58462jc.class, 45572982);
                        if (treeJNIA0L42 != null) {
                        }
                        ht4A0J5 = C18N.A0J(c58462jcA0K3, C58462jc.class, 1003689066, 45572982);
                        if (ht4A0J5 != null) {
                            str = strA0i;
                        }
                    }
                    C23941BRs c23941BRs32 = new C23941BRs(iA01, str, 2);
                    mapA0w = AnonymousClass001.A0w();
                    ht4A0J = C18N.A0J(ht4, C58462jc.class, -485238799, -1038892061);
                    strA0l = null;
                    if ((ht4A0J != null ? ht4A0J.A0l() : null) != null) {
                    }
                    c58462jcA0K = C18N.A0K(ht4, 1397352475, -1037892887);
                    if (c58462jcA0K != null) {
                        Resources resources3 = context.getResources();
                        HT4 ht4A0G22 = AbstractC165607oQ.A0G(immutableListA1K2, 0);
                        if (ht4A0G22 != null) {
                            mapA0w.put("IMMERSIVE_PROFILE_WORK_EXPERIENCES", AbstractC22359AkK.A11(resources3, String.valueOf((ht4A0G22 != null || (ht4A0N2 = AbstractC22353AkE.A0N(ht4A0G22, C58462jc.class, -502424837)) == null || (ht4A0J4 = C18N.A0J(ht4A0N2, C58462jc.class, 1193469627, 227783514)) == null) ? null : ht4A0J4.A0l()), 2132023761));
                        }
                    }
                    ht4A0J2 = C18N.A0J(ht4, C58462jc.class, 1468405873, -2048052836);
                    if (ht4A0J2 != null) {
                        mapA0w.put("IMMERSIVE_PROFILE_CURRENT_CITY", AbstractC22359AkK.A11(context.getResources(), String.valueOf(strA0l2), 2132023758));
                    }
                    c58462jcA0K2 = C18N.A0K(ht4, -1063887310, -995529512);
                    if (c58462jcA0K2 != null) {
                        Resources resources22 = context.getResources();
                        ht4A0G = AbstractC165607oQ.A0G(immutableListA1K, 0);
                        if (ht4A0G != null) {
                            strA0l = ht4A0J3.A0l();
                        }
                        mapA0w.put("IMMERSIVE_PROFILE_EDUCATIONAL_EXPERIENCES", AbstractC22359AkK.A11(resources22, String.valueOf(strA0l), 2132023759));
                    }
                    if (enumC121675o9 == null) {
                    }
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    c23906BQj = new C23906BQj();
                    c23906BQj.A07 = strA0m;
                    c23906BQj.A05 = strA0l3;
                    c23906BQj.A03 = c1cq;
                    c23906BQj.A06 = strA0n;
                    c23906BQj.A08 = mapA0w;
                    c23906BQj.A04 = boolValueOf2;
                    c23906BQj.A02 = c23941BRs32;
                    c23906BQj.A00 = c23941BRs2;
                } else {
                    iA01 = AbstractC22354AkF.A01(treeJNIA0L2);
                }
                C58462jc c58462jcA0K8 = C18N.A0K(c58462jcA0K7, -842362209, -448729289);
                if (c58462jcA0K8 != null && (ht4A0J7 = C18N.A0J(c58462jcA0K8, C58462jc.class, 445974727, 947974536)) != null) {
                    strA0i2 = ht4A0J7.A0i();
                }
                String str2 = "";
                if (strA0i2 == null) {
                }
                C23941BRs c23941BRs22 = new C23941BRs(iA01, strA0i2, 2);
                if (c58462jcA0K7 != null) {
                    iA012 = 0;
                    if (c58462jcA0K7 == null) {
                        c58462jcA0K4 = C18N.A0K(c58462jcA0K7, -842362209, -448729289);
                        if (c58462jcA0K4 != null) {
                            String strA0i32 = "";
                            c23941BRs = new C23941BRs(iA012, strA0i32, 2);
                            if (c58462jcA0K7 != null) {
                            }
                            C23941BRs c23941BRs322 = new C23941BRs(iA01, str2, 2);
                            mapA0w = AnonymousClass001.A0w();
                            ht4A0J = C18N.A0J(ht4, C58462jc.class, -485238799, -1038892061);
                            strA0l = null;
                            if ((ht4A0J != null ? ht4A0J.A0l() : null) != null) {
                            }
                            c58462jcA0K = C18N.A0K(ht4, 1397352475, -1037892887);
                            if (c58462jcA0K != null) {
                            }
                            ht4A0J2 = C18N.A0J(ht4, C58462jc.class, 1468405873, -2048052836);
                            if (ht4A0J2 != null) {
                            }
                            c58462jcA0K2 = C18N.A0K(ht4, -1063887310, -995529512);
                            if (c58462jcA0K2 != null) {
                            }
                            if (enumC121675o9 == null) {
                            }
                            Boolean boolValueOf22 = Boolean.valueOf(z);
                            c23906BQj = new C23906BQj();
                            c23906BQj.A07 = strA0m;
                            c23906BQj.A05 = strA0l3;
                            c23906BQj.A03 = c1cq;
                            c23906BQj.A06 = strA0n;
                            c23906BQj.A08 = mapA0w;
                            c23906BQj.A04 = boolValueOf22;
                            c23906BQj.A02 = c23941BRs322;
                            c23906BQj.A00 = c23941BRs22;
                        }
                    }
                }
            }
        }
        c23906BQj.A01 = c23941BRs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23906BQj;
    }
}
