package p000X;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class DA8 {
    public static final C23924BRb A00(Context context, FbUserSession fbUserSession, B8F b8f) {
        C23862BOp c23862BOp;
        C23924BRb c23924BRbA01;
        HT4 ht4;
        HT4 ht4A0F;
        C18P.A1I(context, fbUserSession);
        HT4 ht4A0J = C18N.A0J(b8f, B8E.class, -678441044, 173535551);
        if (ht4A0J == null || (c23862BOp = (C23862BOp) ht4A0J.A0K(1242864218, C23862BOp.class, -459289746)) == null || (c23924BRbA01 = A01(context, fbUserSession, c23862BOp)) == null) {
            return null;
        }
        HT4 ht4A0J2 = C18N.A0J(b8f, B8E.class, -678441044, 173535551);
        if (ht4A0J2 == null || (ht4 = (HT4) ht4A0J2.A0K(2102782314, C23452B8v.class, 1405823046)) == null || (ht4A0F = AbstractC22363AkO.A0F(ht4, C23451B8u.class, -1966944833)) == null) {
            return c23924BRbA01;
        }
        String strA0t = ht4A0F.A0t(-107013055);
        String strA0t2 = ht4A0F.A0t(-1972524216);
        String strA0t3 = ht4A0F.A0t(-1426285210);
        String strA0t4 = ht4A0F.A0t(-1431802398);
        ImmutableList immutableListA0Z = ht4A0F.A0Z(-1381555172);
        String str = immutableListA0Z != null ? (String) AbstractC12100Xa.A0V(immutableListA0Z) : null;
        ImmutableList immutableListA0Z2 = ht4A0F.A0Z(-843752488);
        String str2 = immutableListA0Z2 != null ? (String) AbstractC12100Xa.A0V(immutableListA0Z2) : null;
        String strA0t5 = ht4A0F.A0t(1643038491);
        Uri uriA04 = strA0t5 != null ? C0C4.A04(strA0t5) : null;
        String strA0t6 = ht4A0F.A0t(1916060590);
        String strA0t7 = ht4A0F.A0t(1956821056);
        List listA0Z = ht4A0F.A0Z(473390171);
        if (listA0Z == null) {
            listA0Z = C17700kr.A00;
        }
        ThreadKey threadKey = c23924BRbA01.A0B;
        String str3 = c23924BRbA01.A0I;
        String str4 = c23924BRbA01.A0D;
        Uri uri = c23924BRbA01.A05;
        Uri uri2 = c23924BRbA01.A03;
        Uri uri3 = c23924BRbA01.A02;
        String str5 = c23924BRbA01.A0H;
        String str6 = c23924BRbA01.A0K;
        int i = c23924BRbA01.A01;
        boolean z = c23924BRbA01.A0d;
        boolean z2 = c23924BRbA01.A0Z;
        BTM btm = c23924BRbA01.A0A;
        String str7 = c23924BRbA01.A0L;
        EnumC25989CMj enumC25989CMj = c23924BRbA01.A08;
        String str8 = c23924BRbA01.A0E;
        String str9 = c23924BRbA01.A0J;
        boolean z3 = c23924BRbA01.A0f;
        boolean z4 = c23924BRbA01.A0e;
        int i2 = c23924BRbA01.A00;
        List list = c23924BRbA01.A0S;
        Map map = c23924BRbA01.A0U;
        EnumC25990CMk enumC25990CMk = c23924BRbA01.A09;
        EnumC25983CMd enumC25983CMd = c23924BRbA01.A07;
        boolean z5 = c23924BRbA01.A0a;
        boolean z6 = c23924BRbA01.A0b;
        Uri uri4 = c23924BRbA01.A04;
        C03R c03r = c23924BRbA01.A0W;
        C03R c03r2 = c23924BRbA01.A0V;
        Integer num = c23924BRbA01.A0C;
        boolean z7 = c23924BRbA01.A0Y;
        boolean z8 = c23924BRbA01.A0c;
        boolean z9 = c23924BRbA01.A0X;
        C24750yX.A0G(threadKey, 0);
        AbstractC22363AkO.A1W(str5, btm, listA0Z, list, map);
        return new C23924BRb(uri, uri2, uri3, uriA04, uri4, enumC25983CMd, enumC25989CMj, enumC25990CMk, btm, threadKey, num, str3, str4, str5, str6, str7, str8, str9, strA0t, strA0t6, strA0t7, str, str2, strA0t2, strA0t3, strA0t4, listA0Z, list, map, c03r, c03r2, i, i2, z, z2, z3, z4, z5, z6, z7, z8, z9);
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C23924BRb A01(Context context, FbUserSession fbUserSession, C23862BOp c23862BOp) throws NumberFormatException {
        String strA0t;
        String strA0m;
        Uri uriA04;
        Uri uriA042;
        HT4 ht4A0G;
        TreeJNI treeJNIA0L;
        boolean z;
        C03R c03rA04;
        C03R c03rA042;
        Integer numValueOf;
        boolean z2;
        TreeJNI treeJNIA0L2;
        HT4 ht4A0F;
        HT4 ht4A0J;
        HT4 ht4A0F2;
        HT4 ht4A0J2;
        String strA0t2;
        C24750yX.A0H(context, 1, fbUserSession);
        HT4 ht4A0J3 = C18N.A0J(c23862BOp, C23446B8p.class, -28707597, 925294645);
        if (ht4A0J3 != null && (strA0t = ht4A0J3.A0t(-1383249261)) != null) {
            long j = Long.parseLong(strA0t);
            HT4 ht4A0F3 = AbstractC22363AkO.A0F(c23862BOp, C23450B8t.class, -2018578324);
            if (ht4A0F3 != null) {
                EnumC25989CMj enumC25989CMj = (EnumC25989CMj) AbstractC22363AkO.A0g(ht4A0F3);
                String strA0l = ht4A0F3.A0l();
                if (strA0l != null && ((!C18N.A1X(AbstractC22353AkE.A0i(AbstractC22359AkK.A0U()), 72340211481645572L) || (strA0l = AbstractC26256CaR.A00(context, enumC25989CMj, strA0l)) != null) && (strA0m = c23862BOp.A0m()) != null)) {
                    String strA0t3 = ht4A0F3.A0t(-1182831814);
                    if (strA0t3 != null) {
                        uriA04 = C0C4.A04(strA0t3);
                        if (uriA04 != null) {
                            uriA042 = uriA04;
                        }
                        String strA0t4 = ht4A0F3.A0t(678104022);
                        Uri uriA043 = strA0t4 == null ? C0C4.A04(strA0t4) : null;
                        String strA0t5 = ht4A0F3.A0t(-1496004181);
                        Uri uriA044 = strA0t5 == null ? C0C4.A04(strA0t5) : null;
                        C23444B8n c23444B8nA0x = c23862BOp.A0x();
                        Uri uriA045 = (c23444B8nA0x != null || (strA0t2 = c23444B8nA0x.A0t(715085077)) == null) ? null : C0C4.A04(strA0t2);
                        String strA0l2 = AbstractC22363AkO.A0l(ht4A0F3);
                        B8W b8wA0w = c23862BOp.A0w();
                        int intValue = b8wA0w == null ? b8wA0w.getIntValue(-1559058670) : 0;
                        C23444B8n c23444B8nA0x2 = c23862BOp.A0x();
                        String strA0l3 = c23444B8nA0x2 == null ? c23444B8nA0x2.A0l() : null;
                        HT4 ht4A0J4 = C18N.A0J(c23862BOp, C23446B8p.class, -28707597, 925294645);
                        String strA0t6 = ht4A0J4 == null ? ht4A0J4.A0t(-1562235024) : null;
                        B8W b8wA0w2 = c23862BOp.A0w();
                        HT4 ht4A0G2 = (b8wA0w2 != null || (ht4A0F2 = AbstractC22363AkO.A0F(b8wA0w2, B8V.class, -744041025)) == null || (ht4A0J2 = C18N.A0J(ht4A0F2, B8U.class, -1228623647, -1077959004)) == null) ? null : AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(ht4A0J2, B8T.class, -1392432350, 767329652), 0);
                        B8W b8wA0w3 = c23862BOp.A0w();
                        HT4 ht4A0G3 = (b8wA0w3 != null || (ht4A0F = AbstractC22363AkO.A0F(b8wA0w3, B8V.class, -744041025)) == null || (ht4A0J = C18N.A0J(ht4A0F, B8S.class, -1836843432, -1776215328)) == null) ? null : AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(ht4A0J, B8R.class, -1392432350, -363602326), 0);
                        HT4 ht4A0J5 = C18N.A0J(ht4A0F3, C23448B8r.class, -637053022, 1193804164);
                        ht4A0G = ht4A0J5 == null ? AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(ht4A0J5, C23447B8q.class, -1392432350, -1746325470), 0) : null;
                        boolean booleanValue = ht4A0F3.getBooleanValue(2084487476);
                        boolean booleanValue2 = ht4A0F3.getBooleanValue(653556175);
                        EnumC25990CMk enumC25990CMk = (EnumC25990CMk) ht4A0F3.A0h(EnumC25990CMk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1826673693);
                        HT4 ht4A0I = AbstractC22364AkP.A0I(ht4A0F3, C23449B8s.class, -2141105154);
                        EnumC25983CMd enumC25983CMd = ht4A0I == null ? (EnumC25983CMd) ht4A0I.A0h(EnumC25983CMd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -390933201) : null;
                        treeJNIA0L = c23862BOp.A0L(-2019253621, C23445B8o.class, 1822633211);
                        if (treeJNIA0L == null && treeJNIA0L.getBooleanValue(563644676) && (treeJNIA0L2 = c23862BOp.A0L(-2019253621, C23445B8o.class, 1822633211)) != null) {
                            z = true;
                            if (!treeJNIA0L2.getBooleanValue(-958911557)) {
                            }
                        } else {
                            z = false;
                        }
                        ThreadKey threadKeyA0K = ThreadKey.A0K(j, AbstractC76803hP.A01(fbUserSession));
                        boolean booleanValue3 = c23862BOp.getBooleanValue(1565553213);
                        boolean booleanValue4 = c23862BOp.getBooleanValue(-2110720093);
                        C23444B8n c23444B8nA0x3 = c23862BOp.A0x();
                        String strA0t7 = c23444B8nA0x3 == null ? c23444B8nA0x3.A0t(-147132913) : null;
                        C23444B8n c23444B8nA0x4 = c23862BOp.A0x();
                        BTM btm = new BTM(uriA045, strA0t7, strA0l3, c23444B8nA0x4 == null ? c23444B8nA0x4.A0t(178029014) : null, 1);
                        String strA0t8 = ht4A0G3 == null ? ht4A0G3.A0t(-168253769) : null;
                        String strA0t9 = ht4A0G2 == null ? ht4A0G2.A0t(-168253769) : null;
                        C17700kr c17700kr = C17700kr.A00;
                        List listA0u = AbstractC22360AkL.A0u(j);
                        C08540Fu c08540FuA0E = C05A.A0E();
                        if (ht4A0G == null) {
                            c03rA04 = A04(AbstractC93764aE.A0R(ht4A0G, 734223682));
                            c03rA042 = A04(AbstractC93764aE.A0R(ht4A0G, -260025852));
                            String strA0t10 = ht4A0G.A0t(-1796133669);
                            if (strA0t10 != null && strA0t10.length() != 0) {
                                numValueOf = Integer.valueOf(Color.parseColor(AbstractC10760Rg.A0N(strA0t10, '#')));
                            }
                            if (c23862BOp.hasFieldValue(-198775986)) {
                                z2 = c23862BOp.getBooleanValue(-198775986);
                            }
                            return new C23924BRb(uriA042, uriA044, uriA043, null, uriA04, enumC25983CMd, enumC25989CMj, enumC25990CMk, btm, threadKeyA0K, numValueOf, strA0m, null, strA0l, strA0l2, strA0t6, strA0t8, strA0t9, null, null, null, null, null, null, null, null, c17700kr, listA0u, c08540FuA0E, c03rA04, c03rA042, intValue, 1, booleanValue3, booleanValue4, booleanValue, booleanValue2, C18O.A1W(enumC25989CMj, EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED), enumC25990CMk == EnumC25990CMk.YES, false, z2, z);
                        }
                        c03rA04 = null;
                        c03rA042 = null;
                        numValueOf = null;
                        if (c23862BOp.hasFieldValue(-198775986)) {
                        }
                        return new C23924BRb(uriA042, uriA044, uriA043, null, uriA04, enumC25983CMd, enumC25989CMj, enumC25990CMk, btm, threadKeyA0K, numValueOf, strA0m, null, strA0l, strA0l2, strA0t6, strA0t8, strA0t9, null, null, null, null, null, null, null, null, c17700kr, listA0u, c08540FuA0E, c03rA04, c03rA042, intValue, 1, booleanValue3, booleanValue4, booleanValue, booleanValue2, C18O.A1W(enumC25989CMj, EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED), enumC25990CMk == EnumC25990CMk.YES, false, z2, z);
                    }
                    uriA04 = null;
                    String strA0t11 = ht4A0F3.A0t(-174080651);
                    uriA042 = strA0t11 != null ? C0C4.A04(strA0t11) : null;
                    String strA0t42 = ht4A0F3.A0t(678104022);
                    if (strA0t42 == null) {
                    }
                    String strA0t52 = ht4A0F3.A0t(-1496004181);
                    if (strA0t52 == null) {
                    }
                    C23444B8n c23444B8nA0x5 = c23862BOp.A0x();
                    if (c23444B8nA0x5 != null) {
                    }
                    String strA0l22 = AbstractC22363AkO.A0l(ht4A0F3);
                    B8W b8wA0w4 = c23862BOp.A0w();
                    if (b8wA0w4 == null) {
                    }
                    C23444B8n c23444B8nA0x22 = c23862BOp.A0x();
                    if (c23444B8nA0x22 == null) {
                    }
                    HT4 ht4A0J42 = C18N.A0J(c23862BOp, C23446B8p.class, -28707597, 925294645);
                    if (ht4A0J42 == null) {
                    }
                    B8W b8wA0w22 = c23862BOp.A0w();
                    if (b8wA0w22 != null) {
                    }
                    B8W b8wA0w32 = c23862BOp.A0w();
                    if (b8wA0w32 != null) {
                    }
                    HT4 ht4A0J52 = C18N.A0J(ht4A0F3, C23448B8r.class, -637053022, 1193804164);
                    if (ht4A0J52 == null) {
                    }
                    boolean booleanValue5 = ht4A0F3.getBooleanValue(2084487476);
                    boolean booleanValue22 = ht4A0F3.getBooleanValue(653556175);
                    EnumC25990CMk enumC25990CMk2 = (EnumC25990CMk) ht4A0F3.A0h(EnumC25990CMk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1826673693);
                    HT4 ht4A0I2 = AbstractC22364AkP.A0I(ht4A0F3, C23449B8s.class, -2141105154);
                    if (ht4A0I2 == null) {
                    }
                    treeJNIA0L = c23862BOp.A0L(-2019253621, C23445B8o.class, 1822633211);
                    if (treeJNIA0L == null) {
                        z = false;
                    }
                    ThreadKey threadKeyA0K2 = ThreadKey.A0K(j, AbstractC76803hP.A01(fbUserSession));
                    boolean booleanValue32 = c23862BOp.getBooleanValue(1565553213);
                    boolean booleanValue42 = c23862BOp.getBooleanValue(-2110720093);
                    C23444B8n c23444B8nA0x32 = c23862BOp.A0x();
                    if (c23444B8nA0x32 == null) {
                    }
                    C23444B8n c23444B8nA0x42 = c23862BOp.A0x();
                    BTM btm2 = new BTM(uriA045, strA0t7, strA0l3, c23444B8nA0x42 == null ? c23444B8nA0x42.A0t(178029014) : null, 1);
                    if (ht4A0G3 == null) {
                    }
                    if (ht4A0G2 == null) {
                    }
                    C17700kr c17700kr2 = C17700kr.A00;
                    List listA0u2 = AbstractC22360AkL.A0u(j);
                    C08540Fu c08540FuA0E2 = C05A.A0E();
                    if (ht4A0G == null) {
                    }
                    numValueOf = null;
                    if (c23862BOp.hasFieldValue(-198775986)) {
                    }
                    return new C23924BRb(uriA042, uriA044, uriA043, null, uriA04, enumC25983CMd, enumC25989CMj, enumC25990CMk2, btm2, threadKeyA0K2, numValueOf, strA0m, null, strA0l, strA0l22, strA0t6, strA0t8, strA0t9, null, null, null, null, null, null, null, null, c17700kr2, listA0u2, c08540FuA0E2, c03rA04, c03rA042, intValue, 1, booleanValue32, booleanValue42, booleanValue5, booleanValue22, C18O.A1W(enumC25989CMj, EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED), enumC25990CMk2 == EnumC25990CMk.YES, false, z2, z);
                }
            }
        }
        return null;
    }

    public static final C23924BRb A02(FbUserSession fbUserSession, B8D b8d, ThreadKey threadKey) {
        C23924BRb c23924BRbA03;
        int iOrdinal;
        C24750yX.A0G(fbUserSession, 1);
        BO9 bo9 = (BO9) b8d.A0K(489985542, BO9.class, -1111471385);
        String strA0Y = null;
        if (bo9 == null || (c23924BRbA03 = A03(fbUserSession, bo9, threadKey)) == null) {
            return null;
        }
        HT4 ht4 = (HT4) b8d.A0K(1268757566, B8Q.class, -1065988218);
        if (ht4 == null) {
            return c23924BRbA03;
        }
        EnumC52225Pgo enumC52225Pgo = (EnumC52225Pgo) ht4.A0h(EnumC52225Pgo.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 50511102);
        if (enumC52225Pgo != null && (iOrdinal = enumC52225Pgo.ordinal()) != 10 && iOrdinal != 0) {
            String strA03 = C24750yX.A03(enumC52225Pgo);
            Locale locale = Locale.ROOT;
            String strA1B = AbstractC93734aB.A1B(locale, strA03);
            if (strA1B.length() > 0) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                String strValueOf = String.valueOf(strA1B.charAt(0));
                C24750yX.A0K(strValueOf, AbstractC36434HSp.A00(371));
                String upperCase = strValueOf.toUpperCase(locale);
                C24750yX.A0C(upperCase);
                sbA0k.append((Object) upperCase);
                strA1B = AnonymousClass001.A0e(AbstractC93734aB.A18(strA1B, 1), sbA0k);
            }
            strA0Y = AbstractC18140lj.A0Y(strA1B, "_", " ");
        }
        int intValue = ht4.getIntValue(1576596466);
        String strA0l = AbstractC22363AkO.A0l(ht4);
        String strA0t = ht4.A0t(-301961499);
        String strA0t2 = ht4.A0t(-1122891761);
        String strA0t3 = ht4.A0t(-301961499);
        ThreadKey threadKey2 = c23924BRbA03.A0B;
        String str = c23924BRbA03.A0I;
        String str2 = c23924BRbA03.A0D;
        Uri uri = c23924BRbA03.A05;
        Uri uri2 = c23924BRbA03.A03;
        Uri uri3 = c23924BRbA03.A02;
        String str3 = c23924BRbA03.A0H;
        boolean z = c23924BRbA03.A0d;
        boolean z2 = c23924BRbA03.A0Z;
        BTM btm = c23924BRbA03.A0A;
        String str4 = c23924BRbA03.A0L;
        EnumC25989CMj enumC25989CMj = c23924BRbA03.A08;
        String str5 = c23924BRbA03.A0E;
        String str6 = c23924BRbA03.A0J;
        String str7 = c23924BRbA03.A0F;
        String str8 = c23924BRbA03.A0M;
        String str9 = c23924BRbA03.A0N;
        String str10 = c23924BRbA03.A0O;
        boolean z3 = c23924BRbA03.A0f;
        boolean z4 = c23924BRbA03.A0e;
        List list = c23924BRbA03.A0T;
        int i = c23924BRbA03.A00;
        List list2 = c23924BRbA03.A0S;
        Map map = c23924BRbA03.A0U;
        EnumC25990CMk enumC25990CMk = c23924BRbA03.A09;
        EnumC25983CMd enumC25983CMd = c23924BRbA03.A07;
        boolean z5 = c23924BRbA03.A0a;
        boolean z6 = c23924BRbA03.A0b;
        Uri uri4 = c23924BRbA03.A06;
        Uri uri5 = c23924BRbA03.A04;
        C03R c03r = c23924BRbA03.A0W;
        C03R c03r2 = c23924BRbA03.A0V;
        Integer num = c23924BRbA03.A0C;
        boolean z7 = c23924BRbA03.A0Y;
        boolean z8 = c23924BRbA03.A0c;
        boolean z9 = c23924BRbA03.A0X;
        C24750yX.A0G(threadKey2, 0);
        AbstractC22363AkO.A1W(str3, btm, list, list2, map);
        return new C23924BRb(uri, uri2, uri3, uri4, uri5, enumC25983CMd, enumC25989CMj, enumC25990CMk, btm, threadKey2, num, str, str2, str3, strA0Y, str4, str5, str6, strA0l, strA0t, strA0t2, str7, strA0t3, str8, str9, str10, list, list2, map, c03r, c03r2, intValue, i, z, z2, z3, z4, z5, z6, z7, z8, z9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x00d6  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C23924BRb A03(FbUserSession fbUserSession, BO9 bo9, ThreadKey threadKey) {
        ImmutableList immutableListA0w;
        C23443B8m c23443B8mA0w;
        List listA1R;
        Map mapA06;
        HT4 ht4A0J;
        String strA0t;
        C23443B8m c23443B8mA0w2;
        String strA0l;
        C23443B8m c23443B8mA0w3;
        String strA0t2;
        C03R c03rA04;
        C03R c03rA042;
        BOB bobA0w;
        HT4 ht4A0J2;
        String strA0t3;
        C23443B8m c23443B8mA0w4;
        String strA0n;
        C24750yX.A0H(fbUserSession, 1, threadKey);
        Integer numValueOf = null;
        if (bo9.A0m() == null || bo9.A0q() == null) {
            return null;
        }
        HT4 ht4A0J3 = C18N.A0J(bo9, B8M.class, -2065811413, -1925802824);
        String strA0n2 = ht4A0J3 != null ? ht4A0J3.A0n() : null;
        HT4 ht4A0J4 = C18N.A0J(bo9, B8N.class, 172522195, -988863074);
        Uri uriA04 = (ht4A0J4 == null || (strA0n = ht4A0J4.A0n()) == null) ? null : C0C4.A04(strA0n);
        HT4 ht4A0J5 = C18N.A0J(bo9, B8P.class, 2121552826, 249319890);
        HT4 ht4A0G = ht4A0J5 != null ? AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(ht4A0J5, B8O.class, -1392432350, 27704146), 0) : null;
        String strA0m = bo9.A0m();
        Uri uriA042 = strA0n2 != null ? C0C4.A04(strA0n2) : null;
        String strA0q = bo9.A0q();
        if (strA0q == null) {
            strA0q = "";
        }
        String strA0l2 = AbstractC22363AkO.A0l(bo9);
        if (strA0l2 == null) {
            strA0l2 = "";
        }
        BTM btm = new BTM();
        HT4 ht4A0J6 = C18N.A0J(bo9, B8N.class, 172522195, -988863074);
        String strA0n3 = ht4A0J6 != null ? ht4A0J6.A0n() : null;
        ImmutableList immutableListA0w2 = bo9.A0w();
        boolean z = false;
        if (immutableListA0w2 != null) {
            if ((immutableListA0w2 instanceof Collection) && immutableListA0w2.isEmpty()) {
                z = true;
            } else {
                Iterator it = immutableListA0w2.iterator();
                while (it.hasNext()) {
                    BOB bobA0w2 = ((BO8) it.next()).A0w();
                    if (bobA0w2 == null || (c23443B8mA0w4 = bobA0w2.A0w()) == null || !c23443B8mA0w4.getBooleanValue(2084487476)) {
                        break;
                    }
                }
                z = true;
            }
        }
        C17700kr c17700kr = C17700kr.A00;
        C271818c c271818cA00 = C271818c.A00(66034);
        ImmutableList immutableListA0w3 = bo9.A0w();
        boolean z2 = false;
        if (immutableListA0w3 == null || immutableListA0w3.size() != 1) {
            ImmutableList immutableListA0w4 = bo9.A0w();
            if ((immutableListA0w4 == null || immutableListA0w4.size() <= 1 || ((C34801ek) c271818cA00.get()).A03(fbUserSession)) && (immutableListA0w = bo9.A0w()) != null) {
                if ((immutableListA0w instanceof Collection) && immutableListA0w.isEmpty()) {
                    z2 = true;
                } else {
                    Iterator it2 = immutableListA0w.iterator();
                    while (it2.hasNext()) {
                        BOB bobA0w3 = ((BO8) it2.next()).A0w();
                        if (bobA0w3 == null || (c23443B8mA0w = bobA0w3.A0w()) == null || !c23443B8mA0w.getBooleanValue(653556175)) {
                            break;
                        }
                    }
                    z2 = true;
                }
            }
        } else {
            c271818cA00.get();
            if (C34801ek.A00(fbUserSession) && C18N.A1X(C1CO.A03(), 72340211487674931L)) {
            }
        }
        int intValue = bo9.getIntValue(-592956751);
        ImmutableList immutableListA0w5 = bo9.A0w();
        if (immutableListA0w5 != null) {
            listA1R = AnonymousClass177.A1R(immutableListA0w5);
            Iterator it3 = immutableListA0w5.iterator();
            while (it3.hasNext()) {
                BO8 bo8 = (BO8) it3.next();
                C18N.A1R(listA1R, (bo8 == null || (bobA0w = bo8.A0w()) == null || (ht4A0J2 = C18N.A0J(bobA0w, C23442B8l.class, -28707597, 98880273)) == null || (strA0t3 = ht4A0J2.A0t(-1383249261)) == null) ? -1L : Long.parseLong(strA0t3));
            }
        } else {
            listA1R = c17700kr;
        }
        ImmutableList immutableListA0w6 = bo9.A0w();
        if (immutableListA0w6 == null) {
            mapA06 = C05A.A0E();
        } else {
            C0GK c0gk = new C0GK();
            Iterator it4 = immutableListA0w6.iterator();
            while (it4.hasNext()) {
                BOB bobA0w4 = ((BO8) it4.next()).A0w();
                if (bobA0w4 != null && (ht4A0J = C18N.A0J(bobA0w4, C23442B8l.class, -28707597, 98880273)) != null && (strA0t = ht4A0J.A0t(-1383249261)) != null && (c23443B8mA0w2 = bobA0w4.A0w()) != null && (strA0l = c23443B8mA0w2.A0l()) != null && (c23443B8mA0w3 = bobA0w4.A0w()) != null && (strA0t2 = c23443B8mA0w3.A0t(-174080651)) != null) {
                    c0gk.put(strA0t, new BTO(AbstractC93734aB.A0F(strA0t2), strA0t, strA0l));
                }
            }
            mapA06 = c0gk.A06();
        }
        if (ht4A0G != null) {
            c03rA04 = A04(AbstractC93764aE.A0R(ht4A0G, 734223682));
            c03rA042 = A04(AbstractC93764aE.A0R(ht4A0G, -260025852));
            String strA0t4 = ht4A0G.A0t(-1796133669);
            if (strA0t4 != null && strA0t4.length() != 0) {
                numValueOf = Integer.valueOf(Color.parseColor(AbstractC10760Rg.A0N(strA0t4, '#')));
            }
        } else {
            c03rA04 = null;
            c03rA042 = null;
        }
        return new C23924BRb(uriA042, null, null, null, uriA04, null, null, null, btm, threadKey, numValueOf, null, strA0m, strA0q, strA0l2, null, strA0n2, strA0n3, null, null, null, null, null, null, null, null, c17700kr, listA1R, mapA06, c03rA04, c03rA042, 0, intValue, false, true, z, z2, false, false, C18O.A1W(bo9.A0h(CMV.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1268779017), CMV.ONE_ON_ONE_STORYTELLING), false, false);
    }

    public static final C03R A04(List list) {
        if (list.size() != 2 || ((CharSequence) list.get(0)).length() == 0 || ((CharSequence) list.get(1)).length() == 0) {
            return null;
        }
        return C18O.A0y(Integer.valueOf(Color.parseColor(AbstractC10760Rg.A0N(C18N.A0w(list, 0), '#'))), Color.parseColor(AbstractC10760Rg.A0N(C18N.A0w(list, 1), '#')));
    }
}
