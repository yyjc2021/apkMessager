package p000X;

import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.SingletonImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.5jF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C119145jF {
    public ImmutableList A00;
    public final C118915ip A01;
    public final Map A02;
    public final Function0 A03;

    public C119145jF(Function0 function0) {
        this.A03 = function0;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C24750yX.A0C(immutableListM410of);
        this.A00 = immutableListM410of;
        this.A02 = new HashMap();
        this.A01 = new C118915ip();
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0414 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x033f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C121595o1 A00(C119145jF c119145jF, C121415nj c121415nj, List list) throws NumberFormatException {
        String str;
        C124745u3 c124745u3;
        int size = list.size();
        C118915ip c118915ip = c119145jF.A01;
        Set setSingleton = null;
        int i = c118915ip.A00;
        QuickPerformanceLogger quickPerformanceLogger = c118915ip.A02;
        MarkerEditor markerEditorWithMarker = quickPerformanceLogger.withMarker(716778457, i);
        if (markerEditorWithMarker == null) {
            C24750yX.A0F(markerEditorWithMarker);
        }
        C118925iq c118925iq = c118915ip.A03;
        markerEditorWithMarker.point(C118925iq.A00(c118925iq, AbstractC10760Rg.A0V("valid_promotion_count_is_", size), false, false));
        markerEditorWithMarker.annotate("valid_promotion_count", size);
        markerEditorWithMarker.markerEditingCompleted();
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(Long.parseLong(((C119195jf) it.next()).A00._promotionId)));
        }
        Set setA0x = AbstractC12100Xa.A0x(arrayList);
        N1k n1k = c121415nj.A07;
        if (n1k != null) {
            n1k.A01(AbstractC44809L6o.A00(82), c121415nj.A0J, null, setA0x, Long.parseLong(c121415nj.A0K));
        }
        C121585o0 c121585o0 = (C121585o0) c119145jF.A03.invoke();
        C121595o1 c121595o1 = new C121595o1();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                C119195jf c119195jf = (C119195jf) it2.next();
                C24750yX.A0G(c119195jf, 0);
                C121295nX c121295nX = c121415nj.A08;
                String strDLX = null;
                try {
                    Iterator it3 = c121585o0.A01.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            c124745u3 = AbstractC124735u2.A00();
                            break;
                        }
                        InterfaceC163827l7 interfaceC163827l7 = (InterfaceC163827l7) it3.next();
                        strDLX = interfaceC163827l7.DLX();
                        if (strDLX != null) {
                            try {
                                C118915ip c118915ip2 = c121585o0.A00;
                                String str2 = c119195jf.A00._promotionId;
                                MarkerEditor markerEditorWithMarker2 = c118915ip2.A02.withMarker(716778457, c118915ip2.A00);
                                if (markerEditorWithMarker2 == null) {
                                    C24750yX.A0F(markerEditorWithMarker2);
                                }
                                C118925iq c118925iq2 = c118915ip2.A03;
                                StringBuilder sb = new StringBuilder();
                                sb.append("waterfall_");
                                sb.append(strDLX);
                                sb.append('_');
                                sb.append(str2);
                                sb.append("_start");
                                markerEditorWithMarker2.point(C118925iq.A00(c118925iq2, sb.toString(), false, false));
                                markerEditorWithMarker2.annotate("promotion_id", str2);
                                markerEditorWithMarker2.markerEditingCompleted();
                            } catch (Exception e) {
                                e = e;
                                if (strDLX != null) {
                                    String str3 = c119195jf.A00._promotionId;
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "[null]";
                                    }
                                    C24750yX.A0G(str3, 0);
                                    C56332fO c56332fO = (C56332fO) c121295nX.A01.invoke(c121295nX.A00);
                                    if (C0JZ.A00(c56332fO)) {
                                        c56332fO.A0B("promotion_id", C18O.A0c(str3));
                                        c56332fO.A0C("step", strDLX);
                                        c56332fO.A0C("eligibility_result", "Fail");
                                        ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "exception", (Object) message);
                                        C24750yX.A0C(immutableMapM424of);
                                        if (!immutableMapM424of.isEmpty()) {
                                            c56332fO.A0G(immutableMapM424of);
                                        }
                                        c56332fO.Beo();
                                    }
                                }
                                c124745u3 = new C124745u3(null, null, null, null, e.getMessage(), e, false, false, false);
                                if (c124745u3.A07) {
                                }
                            }
                        }
                        c124745u3 = interfaceC163827l7.A8t(c121415nj, c119195jf);
                        if (c124745u3.A07) {
                            if (strDLX != null) {
                                c121295nX.A01(c124745u3.A00, c119195jf.A00._promotionId, strDLX, null, true);
                            }
                            if (c124745u3.A06) {
                                break;
                            }
                            if (strDLX != null) {
                                C118915ip c118915ip3 = c121585o0.A00;
                                String str4 = c119195jf.A00._promotionId;
                                MarkerEditor markerEditorWithMarker3 = c118915ip3.A02.withMarker(716778457, c118915ip3.A00);
                                if (markerEditorWithMarker3 == null) {
                                    C24750yX.A0F(markerEditorWithMarker3);
                                }
                                C118925iq c118925iq3 = c118915ip3.A03;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("waterfall_");
                                sb2.append(strDLX);
                                sb2.append('_');
                                sb2.append(str4);
                                sb2.append("_end");
                                markerEditorWithMarker3.point(C118925iq.A00(c118925iq3, sb2.toString(), false, false));
                                markerEditorWithMarker3.annotate("promotion_id", str4);
                                markerEditorWithMarker3.markerEditingCompleted();
                            }
                        } else if (strDLX != null) {
                            QuickPromotionDefinition quickPromotionDefinition = c119195jf.A00;
                            c121295nX.A01(c124745u3.A00, quickPromotionDefinition._promotionId, strDLX, c124745u3.A04, false);
                            C118915ip c118915ip4 = c121585o0.A00;
                            String str5 = quickPromotionDefinition._promotionId;
                            MarkerEditor markerEditorWithMarker4 = c118915ip4.A02.withMarker(716778457, c118915ip4.A00);
                            if (markerEditorWithMarker4 == null) {
                                C24750yX.A0F(markerEditorWithMarker4);
                            }
                            C118925iq c118925iq4 = c118915ip4.A03;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("waterfall_");
                            sb3.append(strDLX);
                            sb3.append('_');
                            sb3.append(str5);
                            sb3.append("_fail");
                            markerEditorWithMarker4.point(C118925iq.A00(c118925iq4, sb3.toString(), false, false));
                            markerEditorWithMarker4.annotate("promotion_id", str5);
                            markerEditorWithMarker4.markerEditingCompleted();
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                if (c124745u3.A07) {
                    if (c124745u3.A05) {
                        String str6 = c119195jf.A00._promotionId;
                        int i2 = c118915ip.A00;
                        C24750yX.A0G(str6, 0);
                        MarkerEditor markerEditorWithMarker5 = quickPerformanceLogger.withMarker(716778457, i2);
                        C24750yX.A0F(markerEditorWithMarker5);
                        markerEditorWithMarker5.point(C118925iq.A00(c118925iq, AbstractC10760Rg.A0Z("waterfall_fail_", str6), false, false));
                        markerEditorWithMarker5.markerEditingCompleted();
                        arrayList4.add(c119195jf);
                    } else {
                        arrayList3.add(c119195jf);
                        String str7 = c124745u3.A04;
                        if (str7 == null) {
                            str7 = StrictModeDI.empty;
                        }
                        String str8 = c119195jf.A00._promotionId;
                        C24750yX.A0G(str8, 0);
                        String strA0Y = AbstractC18140lj.A0Y(str7, " ", "_");
                        MarkerEditor markerEditorWithMarker6 = quickPerformanceLogger.withMarker(716778457);
                        if (markerEditorWithMarker6 == null) {
                            C24750yX.A0F(markerEditorWithMarker6);
                        }
                        markerEditorWithMarker6.point(C118925iq.A00(c118925iq, AbstractC10760Rg.A0n("waterfall_fail_", str8, strA0Y, '_'), false, false));
                        markerEditorWithMarker6.markerEditingCompleted();
                    }
                } else if (c124745u3.A06) {
                    String str9 = c119195jf.A00._promotionId;
                    int i3 = c118915ip.A00;
                    C24750yX.A0G(str9, 0);
                    MarkerEditor markerEditorWithMarker7 = quickPerformanceLogger.withMarker(716778457, i3);
                    C24750yX.A0F(markerEditorWithMarker7);
                    markerEditorWithMarker7.point(C118925iq.A00(c118925iq, AbstractC10760Rg.A0Z("waterfall_force_pass_", str9), false, false));
                    markerEditorWithMarker7.markerEditingCompleted();
                    c121595o1 = new C121595o1();
                    if (c121595o1.A00 == null) {
                        c121595o1.A00 = c119195jf;
                    }
                    c121595o1.A01.add(c119195jf);
                } else {
                    C119195jf c119195jf2 = c121595o1.A00;
                    if (c119195jf2 != null) {
                        String str10 = c119195jf2.A00._promotionId;
                        C24750yX.A0G(str10, 1);
                        String str11 = c119195jf.A00._promotionId;
                        C24750yX.A0G(str11, 0);
                        C56332fO c56332fO2 = (C56332fO) c121295nX.A01.invoke(c121295nX.A00);
                        if (C0JZ.A00(c56332fO2)) {
                            c56332fO2.A0B("promotion_id", C18O.A0c(str11));
                            c56332fO2.A0C("step", "client_promotion_selected");
                            c56332fO2.A0C("eligibility_result", "Fail");
                            ImmutableMap immutableMapM424of2 = ImmutableMap.m424of((Object) "client_promotion_lost_priority_selection", (Object) str10);
                            C24750yX.A0C(immutableMapM424of2);
                            if (!immutableMapM424of2.isEmpty()) {
                                c56332fO2.A0G(immutableMapM424of2);
                            }
                            c56332fO2.Beo();
                        }
                    }
                    if (c121595o1.A00 == null) {
                        c121595o1.A00 = c119195jf;
                        c121595o1.A01.add(c119195jf);
                        QuickPromotionDefinition quickPromotionDefinition2 = c119195jf.A00;
                        String str12 = quickPromotionDefinition2._promotionId;
                        int i4 = c118915ip.A00;
                        C24750yX.A0G(str12, 0);
                        MarkerEditor markerEditorWithMarker8 = quickPerformanceLogger.withMarker(716778457, i4);
                        C24750yX.A0F(markerEditorWithMarker8);
                        markerEditorWithMarker8.point(C118925iq.A00(c118925iq, AbstractC10760Rg.A0Z("waterfall_pass_", str12), false, false));
                        markerEditorWithMarker8.markerEditingCompleted();
                        c121295nX.A01(null, quickPromotionDefinition2._promotionId, "client_promotion_selected", null, true);
                    } else {
                        c121595o1.A01.add(c119195jf);
                    }
                    arrayList2.add(c119195jf);
                }
            } else {
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    C119195jf c119195jf3 = (C119195jf) it4.next();
                    C121295nX c121295nX2 = c121415nj.A08;
                    C24750yX.A0G(c119195jf3, 0);
                    C0Ma c0Ma = (C0Ma) c121295nX2.A03.invoke(c121295nX2.A00);
                    if (C0JZ.A00(c0Ma)) {
                        c0Ma.A0B("promotion_id", C18O.A0c(c119195jf3.A00._promotionId));
                        c0Ma.Beo();
                    }
                }
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    C119195jf c119195jf4 = (C119195jf) it5.next();
                    C121295nX c121295nX3 = c121415nj.A08;
                    C24750yX.A0G(c119195jf4, 0);
                    C0Ma c0Ma2 = (C0Ma) c121295nX3.A03.invoke(c121295nX3.A00);
                    if (C0JZ.A00(c0Ma2)) {
                        c0Ma2.A0B("promotion_id", C18O.A0c(c119195jf4.A00._promotionId));
                        c0Ma2.Beo();
                    }
                }
                ArrayList arrayList5 = c121595o1.A01;
                int size2 = arrayList5.size();
                MarkerEditor markerEditorWithMarker9 = quickPerformanceLogger.withMarker(716778457, c118915ip.A00);
                if (markerEditorWithMarker9 == null) {
                    C24750yX.A0F(markerEditorWithMarker9);
                }
                markerEditorWithMarker9.point(C118925iq.A00(c118925iq, AbstractC10760Rg.A0V("eligible_promotion_count_is_", size2), false, false));
                markerEditorWithMarker9.annotate("eligible_promotion_count", size2);
                markerEditorWithMarker9.markerEditingCompleted();
                if (n1k != null) {
                    C119195jf c119195jf5 = c121595o1.A00;
                    Long lA0c = (c119195jf5 == null || (str = c119195jf5.A00._promotionId) == null) ? null : C18O.A0c(str);
                    long j = Long.parseLong(c121415nj.A0K);
                    String str13 = c121415nj.A0J;
                    if (lA0c != null) {
                        setSingleton = Collections.singleton(AbstractC93744aC.A0Y(lA0c));
                        C24750yX.A0C(setSingleton);
                    }
                    C03R c03rA17 = C18N.A17("trigger_id", c121415nj.A0I.toString());
                    ArrayList arrayListA1R = AnonymousClass177.A1R(arrayList5);
                    Iterator it6 = arrayList5.iterator();
                    while (it6.hasNext()) {
                        arrayListA1R.add(((C119195jf) it6.next()).A00._promotionId);
                    }
                    C03R c03rA172 = C18N.A17("eligible_qps", arrayListA1R.toString());
                    ArrayList arrayListA1R2 = AnonymousClass177.A1R(arrayList3);
                    Iterator it7 = arrayList3.iterator();
                    while (it7.hasNext()) {
                        arrayListA1R2.add(((C119195jf) it7.next()).A00._promotionId);
                    }
                    n1k.A01("ELIGIBILITY_CHECK", str13, C05A.A0D(c03rA17, c03rA172, C18N.A17("ineligible_qps", arrayListA1R2.toString())), setSingleton, j);
                    return c121595o1;
                }
            }
        }
        return c121595o1;
    }

    public final C119195jf A02(C121275nV c121275nV, Object obj) {
        C24750yX.A0G(c121275nV, 1);
        Integer numA00 = c121275nV.A00(new SingletonImmutableSet(obj));
        if (numA00 != null) {
            synchronized (this) {
                C69723Hb c69723Hb = (C69723Hb) this.A02.get(numA00);
                c119195jf = c69723Hb != null ? c69723Hb.A01 : null;
            }
        }
        return c119195jf;
    }

    public final void A03(Collection collection) {
        ImmutableList immutableListSortedCopyOf = ImmutableList.sortedCopyOf(new C187428rm((Function2) C119155jG.A00, 12), collection);
        synchronized (this) {
            this.A00 = immutableListSortedCopyOf;
        }
    }
}
