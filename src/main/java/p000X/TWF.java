package p000X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.common.dextricks.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class TWF {
    public static final TWF A00 = new TWF();
    public static final List A01;
    public static final List A02;
    public static final List A03;

    static {
        SX7[] sx7Arr = new SX7[28];
        SX7 sx7 = SX7.A01;
        SX7 sx72 = SX7.A02;
        SX7 sx73 = SX7.A1G;
        SX7 sx74 = SX7.A0S;
        SX7 sx75 = SX7.A0T;
        SX7 sx76 = SX7.A0U;
        SX7 sx77 = SX7.A0V;
        SX7 sx78 = SX7.A0X;
        SX7 sx79 = SX7.A0p;
        SX7 sx710 = SX7.A0o;
        SX7 sx711 = SX7.A0W;
        SX7 sx712 = SX7.A0n;
        SX7 sx713 = SX7.A0b;
        SX7 sx714 = SX7.A0c;
        SX7 sx715 = SX7.A0l;
        SX7 sx716 = SX7.A0f;
        SX7 sx717 = SX7.A0d;
        System.arraycopy(new SX7[]{SX7.A1c}, C18O.A1X(new SX7[]{sx7, sx72, sx73, sx74, sx75, sx76, sx77, sx78, sx79, sx710, sx711, sx712, sx713, sx714, sx715, sx716, sx717, SX7.A0g, SX7.A0j, SX7.A0i, SX7.A0k, SX7.A0m, SX7.A0q, SX7.A0C, SX7.A1U, SX7.A1W, SX7.A1V}, sx7Arr) ? 1 : 0, sx7Arr, 27, 1);
        A01 = AbstractC16250gj.A1H(sx7Arr);
        A02 = AbstractC16250gj.A1H(sx77, sx717, sx711);
        A03 = AbstractC16250gj.A1H(SX7.A0A, SX7.A05, SX7.A0H);
    }

    public static final int A00(SX7 sx7, MZI mzi) {
        Object objA00 = mzi.A00(sx7);
        if (objA00 != null) {
            return AnonymousClass001.A01(objA00);
        }
        throw AnonymousClass001.A0T(AnonymousClass001.A0Z(sx7, "Node data is missing for ", AnonymousClass001.A0k()));
    }

    public static final Integer A01(MZI mzi) {
        Sfd sfd;
        C24750yX.A0G(mzi, 0);
        String strA0y = AbstractC56225RyY.A0y(SX7.A0V, mzi);
        if (strA0y == null) {
            return C0RG.A00;
        }
        Integer numA00 = AbstractC41809Jo2.A00(strA0y);
        C24750yX.A0C(numA00);
        Integer num = C0RG.A15;
        return (numA00.equals(num) || numA00 == C0RG.A0u) ? A0H(SX7.A0d, mzi) ? num : C0RG.A0u : (!numA00.equals(C0RG.A00) || (sfd = (Sfd) mzi.A00(SX7.A0W)) == null) ? numA00 : (sfd.A01 <= 1 || sfd.A00 <= 1) ? C0RG.A1G : C0RG.A0j;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A02(TWF twf, NMM nmm, boolean z) {
        boolean z2;
        String strA02;
        A04(nmm);
        C24750yX.A0G(nmm, 0);
        boolean zA0G = A0G(nmm, true);
        if (!z && !zA0G) {
            return null;
        }
        MZI mziA0q = AbstractC56225RyY.A0q(nmm);
        String strA0y = AbstractC56225RyY.A0y(SX7.A0X, mziA0q);
        String strA0y2 = AbstractC56225RyY.A0y(SX7.A0q, mziA0q);
        if (strA0y2 != null) {
            z2 = strA0y2.length() == 0;
        }
        boolean z3 = strA0y == null || strA0y.length() == 0;
        if (A01(mziA0q) == C0RG.A0Y) {
            if (z2) {
                return strA0y;
            }
        } else {
            if (!z3) {
                return strA0y;
            }
            if (z2) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (NMM nmm2 : nmm.A0g()) {
                    if (A0D(nmm2)) {
                        C24750yX.A0F(nmm2);
                        A04(nmm2);
                        if (!twf.A09(nmm2) && (!twf.A0B(nmm2) || !A0F(nmm2))) {
                            if (A0F(nmm2) && (strA02 = A02(twf, nmm2, true)) != null) {
                                AbstractC56225RyY.A1K(strA02, arrayListA0t);
                            }
                        }
                    }
                }
                return C18O.A0j(", ", arrayListA0t, null);
            }
        }
        return strA0y2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:179:0x00e9, code lost:
    
        r1.add(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0136 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A03(NMM nmm) {
        String strA0Z;
        Iterator it;
        String strA0Z2;
        Iterator it2;
        String string;
        String str;
        String str2;
        MZI mziA0d = nmm.A0d();
        SX7 sx7 = SX7.A03;
        if (!mziA0d.A02(sx7)) {
            MZI mziA0d2 = nmm.A0d();
            A04(nmm);
            String strA0j = null;
            if (A0G(nmm, true)) {
                if (A0H(SX7.A0f, AbstractC56225RyY.A0q(nmm))) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Integer numA01 = A01(AbstractC56225RyY.A0q(nmm));
                    MZI mziA0d3 = nmm.A0d();
                    SX7 sx72 = SX7.A0S;
                    List list = (List) mziA0d3.A00(sx72);
                    NMM nmmA0Z = nmm.A0Z();
                    if (nmmA0Z != null && A0D(nmmA0Z)) {
                        Integer numA012 = A01(AbstractC56225RyY.A0q(nmmA0Z));
                        List list2 = (List) nmmA0Z.A0d().A00(sx72);
                        if (numA012 == C0RG.A0M && list2 != null) {
                            if (A05(4096, list2) && A05(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, list2)) {
                                arrayListA0t.add("Swipe up or swipe down to adjust");
                            } else {
                                if (!A05(4096, list2)) {
                                    str2 = A05(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, list2) ? "Swipe down to adjust" : "Swipe up to adjust";
                                }
                                arrayListA0t.add(str2);
                            }
                        }
                    }
                    if (numA01 != C0RG.A0N) {
                        if (list != null) {
                            if (numA01 == C0RG.A03 && (A05(4096, list) || A05(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, list))) {
                                arrayListA0t.add("Swipe up or swipe down to adjust");
                            } else {
                                if (numA01 == C0RG.A0Y) {
                                    strA0Z = "Double tap to edit text";
                                } else {
                                    A04(nmm);
                                    Iterator it3 = list.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = (AccessibilityNodeInfo.AccessibilityAction) ((C0QJ) it3.next()).A03;
                                            int id = accessibilityAction.getId();
                                            CharSequence label = accessibilityAction.getLabel();
                                            if (id == 16 && label != null && label.length() != 0) {
                                                strA0Z = AnonymousClass001.A0Z(label, "Double tap to ", AnonymousClass001.A0k());
                                                break;
                                            }
                                        } else {
                                            if (A0H(SX7.A0b, AbstractC56225RyY.A0q(nmm))) {
                                                strA0Z = "Double tap to toggle";
                                            } else {
                                                if (A0H(SX7.A0d, AbstractC56225RyY.A0q(nmm))) {
                                                    strA0Z = "Double tap to activate";
                                                }
                                            }
                                        }
                                    }
                                    if (strA0Z != null) {
                                    }
                                    A04(nmm);
                                    it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (A0H(SX7.A0i, AbstractC56225RyY.A0q(nmm))) {
                                                strA0Z2 = "Double tap and hold to long press";
                                            }
                                        } else {
                                            AccessibilityNodeInfo.AccessibilityAction accessibilityAction2 = (AccessibilityNodeInfo.AccessibilityAction) ((C0QJ) it.next()).A03;
                                            int id2 = accessibilityAction2.getId();
                                            CharSequence label2 = accessibilityAction2.getLabel();
                                            if (id2 == 32 && label2 != null && label2.length() != 0) {
                                                strA0Z2 = AnonymousClass001.A0Z(label2, "Double tap and hold to ", AnonymousClass001.A0k());
                                                if (strA0Z2 != null) {
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        AccessibilityNodeInfo.AccessibilityAction accessibilityAction3 = (AccessibilityNodeInfo.AccessibilityAction) ((C0QJ) it2.next()).A03;
                                        int id3 = accessibilityAction3.getId();
                                        CharSequence label3 = accessibilityAction3.getLabel();
                                        if (id3 <= 33554431) {
                                            if (id3 == 1048576) {
                                                string = "Dismiss";
                                            } else if (id3 == 262144) {
                                                string = "Expand";
                                            } else if (id3 == 524288) {
                                                string = "Collapse";
                                            }
                                            arrayListA0t2.add(string);
                                        } else if (label3 != null && label3.length() != 0) {
                                            string = label3.toString();
                                            arrayListA0t2.add(string);
                                        }
                                    }
                                    str = arrayListA0t2.isEmpty() ? "Double tap to change" : "Actions available, use Tap with 3 fingers to view";
                                }
                                arrayListA0t.add(strA0Z);
                                A04(nmm);
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                    }
                                }
                                ArrayList arrayListA0t22 = AnonymousClass001.A0t();
                                it2 = list.iterator();
                                while (it2.hasNext()) {
                                }
                                if (arrayListA0t22.isEmpty()) {
                                }
                            }
                        }
                        strA0j = C18O.A0j(", ", arrayListA0t, null);
                    }
                    arrayListA0t.add(str);
                    strA0j = C18O.A0j(", ", arrayListA0t, null);
                }
            }
            mziA0d2.A01(sx7, strA0j);
        }
        return AbstractC56225RyY.A0y(sx7, nmm.A0d());
    }

    public static final void A04(NMM nmm) {
        if (!A0D(nmm)) {
            throw AnonymousClass001.A0T("Node is not a view node.");
        }
    }

    public static final boolean A05(int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((AccessibilityNodeInfo.AccessibilityAction) ((C0QJ) it.next()).A03).getId() == i) {
                return true;
            }
        }
        return false;
    }

    private final boolean A06(NMM nmm) {
        A04(nmm);
        NMM nmmA0Z = nmm.A0Z();
        if (nmmA0Z == null || !A0D(nmmA0Z)) {
            return false;
        }
        return A0G(nmmA0Z, false) || A06(nmmA0Z);
    }

    private final boolean A07(NMM nmm) {
        MZI mziA0p = AbstractC56225RyY.A0p(nmm);
        String strA0y = AbstractC56225RyY.A0y(SX7.A0p, mziA0p);
        Object objA00 = mziA0p.A00(SX7.A0b);
        C24750yX.A0K(objA00, C18M.A00(1));
        boolean zA1U = AnonymousClass001.A1U(objA00);
        if ((strA0y != null && strA0y.length() != 0) || zA1U) {
            return true;
        }
        C57143Sgv c57143Sgv = (C57143Sgv) AbstractC56225RyY.A0p(nmm).A00(SX7.A0n);
        if (c57143Sgv == null) {
            return false;
        }
        float f = c57143Sgv.A01;
        float f2 = c57143Sgv.A02;
        float f3 = c57143Sgv.A00;
        return f - f2 > 0.0f && f3 >= f2 && f3 <= f;
    }

    private final boolean A08(NMM nmm) {
        MZI mziA0p = AbstractC56225RyY.A0p(nmm);
        Object objA00 = mziA0p.A00(SX7.A0W);
        String strA0y = AbstractC56225RyY.A0y(SX7.A0q, mziA0p);
        String strA0y2 = AbstractC56225RyY.A0y(SX7.A0X, mziA0p);
        String strA0y3 = AbstractC56225RyY.A0y(SX7.A0a, mziA0p);
        if (objA00 != null) {
            return false;
        }
        if (strA0y != null && strA0y.length() != 0) {
            return true;
        }
        if (strA0y2 == null || strA0y2.length() == 0) {
            return (strA0y3 == null || strA0y3.length() == 0) ? false : true;
        }
        return true;
    }

    private final boolean A09(NMM nmm) {
        MZI mziA0p = AbstractC56225RyY.A0p(nmm);
        boolean zA0H = A0H(SX7.A0m, mziA0p);
        boolean zA0H2 = A0H(SX7.A0j, mziA0p);
        if (zA0H) {
            return zA0H2 || A0C(nmm);
        }
        return false;
    }

    private final boolean A0A(NMM nmm) {
        List listA14 = AbstractC56226RyZ.A14(AbstractC56225RyY.A0p(nmm));
        return listA14.contains(C0QJ.A0Z) || listA14.contains(C0QJ.A0X) || listA14.contains(C0QJ.A0Y) || listA14.contains(C0QJ.A0e) || listA14.contains(C0QJ.A0c) || listA14.contains(C0QJ.A0b);
    }

    private final boolean A0B(NMM nmm) {
        NMM nmm2;
        Integer numA01;
        MZI mziA0p = AbstractC56225RyY.A0p(nmm);
        if (!A0H(SX7.A0m, mziA0p) || (nmm2 = (NMM) mziA0p.A00(SX7.A1W)) == null) {
            return false;
        }
        MZI mziA0p2 = AbstractC56225RyY.A0p(nmm2);
        if (A01(mziA0p2) != C0RG.A0N) {
            return A0A(nmm2) || (numA01 = A01(mziA0p2)) == C0RG.A1G || numA01 == C0RG.A0j || numA01 == C0RG.A0O || numA01 == C0RG.A0P;
        }
        return false;
    }

    public static final boolean A0C(NMM nmm) {
        List list;
        MZI mziA0p = AbstractC56225RyY.A0p(nmm);
        MZI mziA0p2 = AbstractC56225RyY.A0p(nmm);
        if (!(A0H(SX7.A0d, mziA0p2) || AbstractC56226RyZ.A14(mziA0p2).contains(16))) {
            MZI mziA0p3 = AbstractC56225RyY.A0p(nmm);
            boolean zA0H = A0H(SX7.A0i, mziA0p3);
            List listA14 = AbstractC56226RyZ.A14(mziA0p3);
            if (!zA0H && !listA14.contains(32) && !A0H(SX7.A0g, mziA0p) && ((list = (List) mziA0p.A00(SX7.A0S)) == null || !list.contains(1))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean A0D(NMM nmm) {
        return nmm != null && nmm.A0i().contains(SUN.VIEW);
    }

    public static final boolean A0E(NMM nmm) throws ClassNotFoundException {
        Rect rect;
        Point point;
        C24750yX.A0G(nmm, 0);
        MZI mziA0q = AbstractC56225RyY.A0q(nmm);
        Rect rectA0n = nmm.A0n();
        C24750yX.A0C(rectA0n);
        try {
            Class.forName(AbstractC44809L6o.A00(370));
            point = (Point) mziA0q.A00(SX7.A0H);
        } catch (ClassNotFoundException e) {
            AbstractC19000nL.A04("UIEvaluationsEvaluationHelpers", "Failed to check if running in accessibility test", e);
            rect = (Rect) mziA0q.A00(SX7.A0A);
        }
        if (point != null) {
            rect = new Rect(0, 0, point.x, point.y);
            Number number = (Number) mziA0q.A00(SX7.A05);
            float fFloatValue = number != null ? number.floatValue() : 1.0f;
            if (rectA0n.width() > 0 && rectA0n.height() > 0 && fFloatValue > 0.0f && rect != null && Rect.intersects(rectA0n, rect)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0F(NMM nmm) {
        Integer numA01;
        C24750yX.A0G(nmm, 0);
        TWF twf = A00;
        A04(nmm);
        MZI mziA0p = AbstractC56225RyY.A0p(nmm);
        int iA00 = A00(SX7.A1U, mziA0p);
        int iA002 = A00(SX7.A0U, mziA0p);
        if (iA00 != 2 ? iA00 != 4 : iA002 != 0) {
            if (!twf.A08(nmm) && !twf.A07(nmm)) {
                A04(nmm);
                Iterator it = nmm.A0g().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        MZI mziA0p2 = AbstractC56225RyY.A0p(nmm);
                        SX7 sx7 = SX7.A0m;
                        boolean zA0H = A0H(sx7, mziA0p2);
                        if (twf.A0A(nmm) && zA0H && ((numA01 = A01(mziA0p2)) == C0RG.A0N || numA01 == C0RG.A1G || numA01 == C0RG.A0j || numA01 == C0RG.A0O || numA01 == C0RG.A0P)) {
                            return false;
                        }
                        for (NMM nmm2 : nmm.A0g()) {
                            if (A0D(nmm2)) {
                                MZI mziA0q = AbstractC56225RyY.A0q(nmm2);
                                boolean zA0H2 = A0H(sx7, mziA0q);
                                boolean zA0H3 = A0H(SX7.A0j, mziA0q);
                                if (zA0H2 || !twf.A08(nmm2) || zA0H3 || A0C(nmm2)) {
                                }
                            }
                        }
                        return false;
                    }
                    NMM nmm3 = (NMM) it.next();
                    if (A0D(nmm3)) {
                        if (A0H(SX7.A0m, AbstractC56225RyY.A0q(nmm3)) && !twf.A09(nmm3)) {
                            if (twf.A0B(nmm3) && A0F(nmm3)) {
                                MZI mziA0p3 = AbstractC56225RyY.A0p(nmm);
                                boolean zA0H4 = A0H(SX7.A0d, mziA0p3);
                                List listA14 = AbstractC56226RyZ.A14(mziA0p3);
                                if (!zA0H4 && !listA14.contains(16)) {
                                    MZI mziA0p4 = AbstractC56225RyY.A0p(nmm);
                                    boolean zA0H5 = A0H(SX7.A0i, mziA0p4);
                                    List listA142 = AbstractC56226RyZ.A14(mziA0p4);
                                    if (zA0H5 || listA142.contains(32)) {
                                    }
                                }
                            }
                            if (A0F(nmm3)) {
                                break;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public static final boolean A0G(NMM nmm, boolean z) {
        boolean zA07;
        TWF twf = A00;
        MZI mziA0p = AbstractC56225RyY.A0p(nmm);
        SX7 sx7 = SX7.A02;
        if (!mziA0p.A02(sx7)) {
            MZI mziA0p2 = AbstractC56225RyY.A0p(nmm);
            int iA00 = A00(SX7.A0U, mziA0p2);
            boolean z2 = false;
            if (A0H(SX7.A1V, mziA0p2) && A0H(SX7.A0m, mziA0p2)) {
                MZI mziA0p3 = AbstractC56225RyY.A0p(nmm);
                Object objA00 = mziA0p3.A00(SX7.A0T);
                Object objA002 = mziA0p3.A00(SX7.A1c);
                if (objA00 == null || objA002 == null || !objA00.equals(objA002) || iA00 <= 0 || twf.A09(nmm)) {
                    A04(nmm);
                    boolean z3 = twf.A09(nmm) || (twf.A0B(nmm) && A0F(nmm));
                    if (!z) {
                        z2 = z3;
                    } else if (z3) {
                        if (iA00 != 0) {
                            zA07 = A0F(nmm);
                            if (zA07) {
                            }
                        }
                        z2 = true;
                    } else if (!twf.A06(nmm)) {
                        if (!twf.A08(nmm)) {
                            zA07 = twf.A07(nmm);
                            if (zA07) {
                            }
                        }
                        z2 = true;
                    }
                }
            }
            mziA0p.A01(sx7, Boolean.valueOf(z2));
        }
        Object objA003 = mziA0p.A00(sx7);
        C24750yX.A0K(objA003, C18M.A00(1));
        return AnonymousClass001.A1U(objA003);
    }

    public static final boolean A0H(SX7 sx7, MZI mzi) {
        Object objA00 = mzi.A00(sx7);
        if (objA00 != null) {
            return AnonymousClass001.A1U(objA00);
        }
        throw AnonymousClass001.A0T(AnonymousClass001.A0Z(sx7, "Node data is missing for ", AnonymousClass001.A0k()));
    }
}
