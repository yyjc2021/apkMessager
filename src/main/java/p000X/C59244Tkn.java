package p000X;

import android.graphics.Color;
import android.graphics.Rect;
import com.facebook.common.dextricks.Constants;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tkn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59244Tkn implements InterfaceC50485OUx {
    public static final TSn A00 = new TSn();

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
            case 7:
                return "Button";
            case 2:
                return "Check box";
            case 3:
                return "Drop down list";
            case 4:
                return "Edit Box";
            case 5:
                return "Grid";
            case 6:
                return "Image";
            case 8:
                return "List";
            case 9:
                return "Multi-page view";
            case 10:
                return "Radio button";
            case 11:
                return "Slider";
            case 12:
            case 14:
                return "Switch";
            case 13:
                return "Tab bar";
            case 15:
            case 17:
            default:
                return "";
            case 16:
                return "Webview";
            case 18:
                return "Progress bar";
        }
    }

    public static String A01(Integer num) {
        if (num == null || Color.alpha(num.intValue()) == 0) {
            return null;
        }
        String str = String.format("%08X", num);
        return AbstractC10760Rg.A0k("#", str.substring(2), str.substring(0, 2));
    }

    public static JSONArray A02(NMM nmm, boolean z) throws JSONException, NumberFormatException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = nmm.A0g().iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectA04 = A04((NMM) it.next(), z);
            if (jSONObjectA04 != null) {
                jSONArray.put(jSONObjectA04);
            }
        }
        return jSONArray;
    }

    public static JSONObject A03(Rect rect, float f) {
        if (rect == null) {
            rect = new Rect(0, 0, 0, 0);
        }
        return AnonymousClass001.A15().put("x", AbstractC50863Ofy.A03(rect.left, f)).put("y", AbstractC50863Ofy.A03(rect.top, f)).put(Property.ICON_TEXT_FIT_WIDTH, AbstractC50863Ofy.A03(rect.width(), f)).put(Property.ICON_TEXT_FIT_HEIGHT, AbstractC50863Ofy.A03(rect.height(), f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x03de, code lost:
    
        if (r15 != false) goto L109;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03f7 A[PHI: r1
      0x03f7: PHI (r1v104 java.lang.String) = (r1v103 java.lang.String), (r1v102 java.lang.String) binds: [B:117:0x03f5, B:115:0x03f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0507 A[PHI: r1
      0x0507: PHI (r1v111 java.lang.String) = (r1v104 java.lang.String), (r1v102 java.lang.String) binds: [B:121:0x03ff, B:101:0x03c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x060f  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject A04(NMM nmm, boolean z) throws JSONException, NumberFormatException {
        JSONArray jSONArray;
        boolean z2;
        JSONArray jSONArray2;
        String strA00;
        Object jSONArray3;
        int iIndexOf;
        int i;
        String str;
        Integer numValueOf;
        MZI mziA0q;
        SX7 sx7;
        MZI mziA0q2;
        SX7 sx72;
        String str2;
        String strA002;
        MZI mziA0q3;
        String strA0y;
        String strA0j;
        C57255Sjn c57255Sjn;
        int iIndexOf2;
        String str3;
        MZI mziA0d = nmm.A0d();
        SX7 sx73 = SX7.A1C;
        Object objA00 = mziA0d.A00(sx73);
        Preconditions.checkNotNull(objA00);
        float fA00 = C18N.A00(objA00);
        Rect rectA0n = nmm.A0n();
        if (!z) {
            Rect rect = (Rect) nmm.A0d().A00(SX7.A0A);
            C24750yX.A0G(rectA0n, 0);
            if (rect != null) {
                boolean z3 = Rect.intersects(rectA0n, rect);
                if (!z3) {
                    return null;
                }
            }
        }
        JSONObject jSONObjectPut = AnonymousClass001.A15().put("identifier", nmm.A0p()).put("startsIdentificationScope", nmm.A0m() ? true : null).put("excludeIdentifierFromInstanceHierarchy", nmm.A0r() ? null : true);
        String strA003 = C18M.A00(380);
        List<MU3> list = (List) nmm.A0d().A00(SX7.A0E);
        if (list == null || list.isEmpty()) {
            jSONArray = null;
        } else {
            jSONArray = new JSONArray();
            for (MU3 mu3 : list) {
                JSONObject jSONObjectPut2 = AnonymousClass001.A15().put("identifier", mu3.A02).put("name", mu3.A01).put("simpleName", mu3.A03);
                switch (mu3.A00.intValue()) {
                    case 1:
                        str3 = "Native Templates";
                        break;
                    case 2:
                        str3 = "React Native";
                        break;
                    default:
                        str3 = "Litho";
                        break;
                }
                jSONArray.put(jSONObjectPut2.put("type", str3).put("props", (Object) null));
            }
        }
        JSONObject jSONObjectPut3 = jSONObjectPut.put(strA003, jSONArray).put("frame", A03(nmm.A0W(), fA00)).put("frameOnScreen", A03(rectA0n, fA00));
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Object objA002 = nmm.A0d().A00(SX7.A01);
        Preconditions.checkNotNull(objA002);
        if (AnonymousClass001.A1U(objA002) && nmm.A0i().contains(SUN.VIEW) && TWF.A0G(nmm, true)) {
            Integer numA01 = TWF.A01(nmm.A0d());
            TSn tSn = A00;
            if (TWF.A0D(nmm) && TWF.A0G(nmm, true) && (c57255Sjn = tSn.A00) != null) {
                for (C57255Sjn c57255Sjn2 = c57255Sjn.A00; c57255Sjn2 != null; c57255Sjn2 = c57255Sjn2.A00) {
                    c57255Sjn = c57255Sjn2;
                }
                NMM nmm2 = c57255Sjn.A01;
                int i2 = 0;
                while (nmm2 != null) {
                    if (nmm2.equals(nmm)) {
                        numValueOf = Integer.valueOf(i2);
                        JSONObject jSONObjectPut4 = AnonymousClass001.A15().put("important_for_accessibility", nmm.A0d().A00(SX7.A1U));
                        mziA0q = AbstractC56225RyY.A0q(nmm);
                        sx7 = SX7.A0L;
                        if (!mziA0q.A02(sx7)) {
                        }
                        JSONObject jSONObjectPut5 = jSONObjectPut4.put("full_talkback_focus_announcement", mziA0q.A00(sx7)).put("checkable", nmm.A0d().A00(SX7.A0b)).put("checked", nmm.A0d().A00(SX7.A0c)).put("selected", nmm.A0d().A00(SX7.A0l)).put("enabled", nmm.A0d().A00(SX7.A0f)).put("screen_reader_focusable", nmm.A0d().A00(SX7.A0j)).put("focusable", nmm.A0d().A00(SX7.A0g)).put("accessibility_focusable", nmm.A0d().A00(SX7.A02)).put("accessibility_focus_order", numValueOf).put(AbstractC22351AkC.A00(133), nmm.A0d().A00(SX7.A0d)).put("state_description", nmm.A0d().A00(SX7.A0p)).put("role_description", nmm.A0d().A00(SX7.A0o)).put("tooltip_text", nmm.A0d().A00(SX7.A0r)).put("is_content_invalid", nmm.A0d().A00(SX7.A0e)).put("is_heading", nmm.A0d().A00(SX7.A0h)).put("hint", TWF.A03(nmm));
                        mziA0q2 = AbstractC56225RyY.A0q(nmm);
                        sx72 = SX7.A04;
                        if (!mziA0q2.A02(sx72)) {
                        }
                        jSONObjectA15.put("accessibility", jSONObjectPut5.put("label", mziA0q2.A00(sx72)).put("role", AbstractC41809Jo2.A02(numA01)));
                    } else {
                        i2++;
                        C57255Sjn c57255Sjn3 = (C57255Sjn) tSn.A02.get(nmm2);
                        if (c57255Sjn3 != null) {
                            List list2 = c57255Sjn3.A02;
                            if (list2.isEmpty()) {
                                do {
                                    C57255Sjn c57255Sjn4 = c57255Sjn3.A00;
                                    if (c57255Sjn4 != null && (iIndexOf2 = c57255Sjn4.A02.indexOf(c57255Sjn3)) >= 0) {
                                        int i3 = iIndexOf2 + 1;
                                        List list3 = c57255Sjn4.A02;
                                        if (i3 < list3.size() && (c57255Sjn = (C57255Sjn) list3.get(i3)) != null) {
                                            break;
                                        }
                                    }
                                    c57255Sjn3 = c57255Sjn3.A00;
                                } while (c57255Sjn3 != null);
                            } else {
                                C57255Sjn c57255Sjn5 = (C57255Sjn) C18N.A0p(list2);
                                if (c57255Sjn5 != null) {
                                    nmm2 = c57255Sjn5.A01;
                                }
                            }
                            JSONObject jSONObjectPut42 = AnonymousClass001.A15().put("important_for_accessibility", nmm.A0d().A00(SX7.A1U));
                            mziA0q = AbstractC56225RyY.A0q(nmm);
                            sx7 = SX7.A0L;
                            if (!mziA0q.A02(sx7)) {
                            }
                            JSONObject jSONObjectPut52 = jSONObjectPut42.put("full_talkback_focus_announcement", mziA0q.A00(sx7)).put("checkable", nmm.A0d().A00(SX7.A0b)).put("checked", nmm.A0d().A00(SX7.A0c)).put("selected", nmm.A0d().A00(SX7.A0l)).put("enabled", nmm.A0d().A00(SX7.A0f)).put("screen_reader_focusable", nmm.A0d().A00(SX7.A0j)).put("focusable", nmm.A0d().A00(SX7.A0g)).put("accessibility_focusable", nmm.A0d().A00(SX7.A02)).put("accessibility_focus_order", numValueOf).put(AbstractC22351AkC.A00(133), nmm.A0d().A00(SX7.A0d)).put("state_description", nmm.A0d().A00(SX7.A0p)).put("role_description", nmm.A0d().A00(SX7.A0o)).put("tooltip_text", nmm.A0d().A00(SX7.A0r)).put("is_content_invalid", nmm.A0d().A00(SX7.A0e)).put("is_heading", nmm.A0d().A00(SX7.A0h)).put("hint", TWF.A03(nmm));
                            mziA0q2 = AbstractC56225RyY.A0q(nmm);
                            sx72 = SX7.A04;
                            if (!mziA0q2.A02(sx72)) {
                            }
                            jSONObjectA15.put("accessibility", jSONObjectPut52.put("label", mziA0q2.A00(sx72)).put("role", AbstractC41809Jo2.A02(numA01)));
                        }
                        numValueOf = null;
                        JSONObject jSONObjectPut422 = AnonymousClass001.A15().put("important_for_accessibility", nmm.A0d().A00(SX7.A1U));
                        mziA0q = AbstractC56225RyY.A0q(nmm);
                        sx7 = SX7.A0L;
                        if (!mziA0q.A02(sx7)) {
                        }
                        JSONObject jSONObjectPut522 = jSONObjectPut422.put("full_talkback_focus_announcement", mziA0q.A00(sx7)).put("checkable", nmm.A0d().A00(SX7.A0b)).put("checked", nmm.A0d().A00(SX7.A0c)).put("selected", nmm.A0d().A00(SX7.A0l)).put("enabled", nmm.A0d().A00(SX7.A0f)).put("screen_reader_focusable", nmm.A0d().A00(SX7.A0j)).put("focusable", nmm.A0d().A00(SX7.A0g)).put("accessibility_focusable", nmm.A0d().A00(SX7.A02)).put("accessibility_focus_order", numValueOf).put(AbstractC22351AkC.A00(133), nmm.A0d().A00(SX7.A0d)).put("state_description", nmm.A0d().A00(SX7.A0p)).put("role_description", nmm.A0d().A00(SX7.A0o)).put("tooltip_text", nmm.A0d().A00(SX7.A0r)).put("is_content_invalid", nmm.A0d().A00(SX7.A0e)).put("is_heading", nmm.A0d().A00(SX7.A0h)).put("hint", TWF.A03(nmm));
                        mziA0q2 = AbstractC56225RyY.A0q(nmm);
                        sx72 = SX7.A04;
                        if (!mziA0q2.A02(sx72)) {
                        }
                        jSONObjectA15.put("accessibility", jSONObjectPut522.put("label", mziA0q2.A00(sx72)).put("role", AbstractC41809Jo2.A02(numA01)));
                    }
                }
                numValueOf = null;
                JSONObject jSONObjectPut4222 = AnonymousClass001.A15().put("important_for_accessibility", nmm.A0d().A00(SX7.A1U));
                mziA0q = AbstractC56225RyY.A0q(nmm);
                sx7 = SX7.A0L;
                if (!mziA0q.A02(sx7)) {
                }
                JSONObject jSONObjectPut5222 = jSONObjectPut4222.put("full_talkback_focus_announcement", mziA0q.A00(sx7)).put("checkable", nmm.A0d().A00(SX7.A0b)).put("checked", nmm.A0d().A00(SX7.A0c)).put("selected", nmm.A0d().A00(SX7.A0l)).put("enabled", nmm.A0d().A00(SX7.A0f)).put("screen_reader_focusable", nmm.A0d().A00(SX7.A0j)).put("focusable", nmm.A0d().A00(SX7.A0g)).put("accessibility_focusable", nmm.A0d().A00(SX7.A02)).put("accessibility_focus_order", numValueOf).put(AbstractC22351AkC.A00(133), nmm.A0d().A00(SX7.A0d)).put("state_description", nmm.A0d().A00(SX7.A0p)).put("role_description", nmm.A0d().A00(SX7.A0o)).put("tooltip_text", nmm.A0d().A00(SX7.A0r)).put("is_content_invalid", nmm.A0d().A00(SX7.A0e)).put("is_heading", nmm.A0d().A00(SX7.A0h)).put("hint", TWF.A03(nmm));
                mziA0q2 = AbstractC56225RyY.A0q(nmm);
                sx72 = SX7.A04;
                if (!mziA0q2.A02(sx72)) {
                }
                jSONObjectA15.put("accessibility", jSONObjectPut5222.put("label", mziA0q2.A00(sx72)).put("role", AbstractC41809Jo2.A02(numA01)));
            } else {
                numValueOf = null;
                JSONObject jSONObjectPut42222 = AnonymousClass001.A15().put("important_for_accessibility", nmm.A0d().A00(SX7.A1U));
                mziA0q = AbstractC56225RyY.A0q(nmm);
                sx7 = SX7.A0L;
                if (!mziA0q.A02(sx7)) {
                    TWF twf = TWF.A00;
                    TWF.A04(nmm);
                    if (TWF.A0G(nmm, true)) {
                        MZI mziA0q4 = AbstractC56225RyY.A0q(nmm);
                        Integer numA012 = TWF.A01(mziA0q4);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        String strA0y2 = AbstractC56225RyY.A0y(SX7.A0p, mziA0q4);
                        SX7 sx74 = SX7.A0q;
                        String strA0y3 = AbstractC56225RyY.A0y(sx74, mziA0q4);
                        boolean zA0H = TWF.A0H(SX7.A0b, mziA0q4);
                        boolean zA0H2 = TWF.A0H(SX7.A0c, mziA0q4);
                        boolean zA0H3 = TWF.A0H(SX7.A0l, mziA0q4);
                        List listA14 = AbstractC56226RyZ.A14(mziA0q4);
                        if (zA0H3) {
                            arrayListA0t.add("selected");
                        }
                        Integer numValueOf2 = Integer.valueOf(Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
                        if (!listA14.contains(numValueOf2) && !listA14.contains(numValueOf2) && !listA14.contains(C0QJ.A0H)) {
                            Integer numValueOf3 = Integer.valueOf(Constants.LOAD_RESULT_WITH_VDEX_ODEX);
                            str2 = (listA14.contains(numValueOf3) || listA14.contains(numValueOf3) || listA14.contains(C0QJ.A09)) ? "expanded" : "collapsed";
                            if (strA0y2 != null || strA0y2.length() == 0) {
                                strA002 = A00(numA012);
                                if (zA0H && !strA002.equals("Switch")) {
                                    if (numA012.equals(C0RG.A09)) {
                                        String str4 = zA0H2 ? "checked" : "not checked";
                                        arrayListA0t.add(str4);
                                    }
                                    arrayListA0t.add(str4);
                                }
                                if (strA002.equals("Switch")) {
                                    if (strA0y2 == null || strA0y2.length() == 0) {
                                        strA0y2 = strA0y3;
                                        if (strA0y3 != null) {
                                            if (strA0y2.length() != 0 && numA012 != C0RG.A06) {
                                                arrayListA0t.add(strA0y2);
                                            }
                                        }
                                        arrayListA0t.add(zA0H2 ? "on" : "off");
                                    }
                                }
                                mziA0q3 = AbstractC56225RyY.A0q(nmm);
                                SX7 sx75 = SX7.A0o;
                                strA0y = AbstractC56225RyY.A0y(sx75, mziA0q3);
                                if (strA0y != null || strA0y.length() == 0) {
                                    strA0y = A00(TWF.A01(mziA0q3));
                                    if (strA0y.length() == 0) {
                                        NMM nmmA0Z = nmm.A0Z();
                                        strA0y = (nmmA0Z != null && TWF.A0D(nmmA0Z) && TWF.A01(AbstractC56225RyY.A0q(nmmA0Z)) == C0RG.A1O) ? "Page" : null;
                                    }
                                }
                                String strA02 = TWF.A02(twf, nmm, false);
                                String strA0y4 = AbstractC56225RyY.A0y(sx75, mziA0q4);
                                boolean zA0H4 = TWF.A0H(SX7.A0f, mziA0q4);
                                boolean zA0H5 = TWF.A0H(SX7.A0h, mziA0q4);
                                if (!TWF.A0C(nmm)) {
                                    boolean z4 = zA0H4 ? false : true;
                                    String strA0y5 = AbstractC56225RyY.A0y(SX7.A0r, mziA0q4);
                                    boolean zA0H6 = TWF.A0H(SX7.A0e, mziA0q4);
                                    String strA0y6 = AbstractC56225RyY.A0y(SX7.A0Y, mziA0q4);
                                    String strA0y7 = AbstractC56225RyY.A0y(SX7.A1X, mziA0q4);
                                    String strA0y8 = AbstractC56225RyY.A0y(sx74, mziA0q4);
                                    String strA03 = TWF.A03(nmm);
                                    boolean zA1W = C18O.A1W(numA012, C0RG.A0Y);
                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                    arrayListA0t2.addAll(arrayListA0t);
                                    if (strA02 != null) {
                                        AbstractC56225RyY.A1K(strA02, arrayListA0t2);
                                    }
                                    if (strA0y != null) {
                                        AbstractC56225RyY.A1K(strA0y, arrayListA0t2);
                                    }
                                    if (z4 && !zA0H5) {
                                        arrayListA0t2.add("disabled");
                                    }
                                    if (zA0H6 && strA0y6 != null && strA0y6.length() != 0) {
                                        arrayListA0t2.add(AbstractC10760Rg.A0Z(AnonymousClass000.A00(172), strA0y6));
                                    }
                                    if (zA1W && strA0y8 != null && strA0y8.length() != 0 && strA0y7 != null) {
                                        AbstractC56225RyY.A1K(strA0y7, arrayListA0t2);
                                    }
                                    if (strA0y5 != null) {
                                        AbstractC56225RyY.A1K(strA0y5, arrayListA0t2);
                                    }
                                    if (zA0H5 && (strA0y4 == null || strA0y4.length() == 0)) {
                                        arrayListA0t2.add("Heading");
                                    }
                                    if (strA03 != null && strA03.length() != 0) {
                                        arrayListA0t2.add(AbstractC10760Rg.A0Z(". ", strA03));
                                    }
                                    strA0j = C18O.A0j(", ", arrayListA0t2, null);
                                }
                            }
                        }
                        arrayListA0t.add(str2);
                        if (strA0y2 != null) {
                            strA002 = A00(numA012);
                            if (zA0H) {
                                if (numA012.equals(C0RG.A09)) {
                                }
                                arrayListA0t.add(str4);
                            }
                            if (strA002.equals("Switch")) {
                            }
                            mziA0q3 = AbstractC56225RyY.A0q(nmm);
                            SX7 sx752 = SX7.A0o;
                            strA0y = AbstractC56225RyY.A0y(sx752, mziA0q3);
                            if (strA0y != null) {
                                strA0y = A00(TWF.A01(mziA0q3));
                                if (strA0y.length() == 0) {
                                }
                                String strA022 = TWF.A02(twf, nmm, false);
                                String strA0y42 = AbstractC56225RyY.A0y(sx752, mziA0q4);
                                boolean zA0H42 = TWF.A0H(SX7.A0f, mziA0q4);
                                boolean zA0H52 = TWF.A0H(SX7.A0h, mziA0q4);
                                if (!TWF.A0C(nmm)) {
                                }
                            }
                        }
                    } else {
                        strA0j = null;
                    }
                    mziA0q.A01(sx7, strA0j);
                }
                JSONObject jSONObjectPut52222 = jSONObjectPut42222.put("full_talkback_focus_announcement", mziA0q.A00(sx7)).put("checkable", nmm.A0d().A00(SX7.A0b)).put("checked", nmm.A0d().A00(SX7.A0c)).put("selected", nmm.A0d().A00(SX7.A0l)).put("enabled", nmm.A0d().A00(SX7.A0f)).put("screen_reader_focusable", nmm.A0d().A00(SX7.A0j)).put("focusable", nmm.A0d().A00(SX7.A0g)).put("accessibility_focusable", nmm.A0d().A00(SX7.A02)).put("accessibility_focus_order", numValueOf).put(AbstractC22351AkC.A00(133), nmm.A0d().A00(SX7.A0d)).put("state_description", nmm.A0d().A00(SX7.A0p)).put("role_description", nmm.A0d().A00(SX7.A0o)).put("tooltip_text", nmm.A0d().A00(SX7.A0r)).put("is_content_invalid", nmm.A0d().A00(SX7.A0e)).put("is_heading", nmm.A0d().A00(SX7.A0h)).put("hint", TWF.A03(nmm));
                mziA0q2 = AbstractC56225RyY.A0q(nmm);
                sx72 = SX7.A04;
                if (!mziA0q2.A02(sx72)) {
                    mziA0q2.A01(sx72, TWF.A02(TWF.A00, nmm, false));
                }
                jSONObjectA15.put("accessibility", jSONObjectPut52222.put("label", mziA0q2.A00(sx72)).put("role", AbstractC41809Jo2.A02(numA01)));
            }
        }
        TUl tUl = (TUl) nmm.A0d().A00(SX7.A0D);
        if (tUl != null) {
            TUl.A03(tUl);
            String strA01 = A01(tUl.A06);
            TUl.A03(tUl);
            String strA012 = A01(tUl.A07);
            if (strA01 != null && strA012 != null) {
                jSONObjectA15.put("contrast", AnonymousClass001.A15().put("backgroundColor", strA01).put("foregroundColor", strA012).put("fontId", "universalFontId"));
            }
        }
        Boolean bool = (Boolean) nmm.A0d().A00(SX7.A0w);
        if (bool != null && bool.booleanValue()) {
            Object objA003 = nmm.A0d().A00(SX7.A0O);
            Object objA004 = nmm.A0d().A00(SX7.A0R);
            String strA0y9 = AbstractC56225RyY.A0y(SX7.A0P, nmm.A0d());
            Integer num = (Integer) nmm.A0d().A00(SX7.A0N);
            Object objA005 = nmm.A0d().A00(SX7.A0Q);
            if (objA003 == null && strA0y9 != null && (iIndexOf = strA0y9.indexOf("fb_ic_")) != -1) {
                int iIndexOf3 = strA0y9.indexOf("_filled_");
                if (iIndexOf3 == -1) {
                    iIndexOf3 = strA0y9.indexOf("_outline_");
                    if (iIndexOf3 != -1) {
                        i = iIndexOf3 + 9;
                        str = "OUTLINE";
                    }
                } else {
                    i = iIndexOf3 + 8;
                    str = "FILLED";
                }
                try {
                    int i4 = Integer.parseInt(strA0y9.substring(i));
                    objA003 = strA0y9.substring(iIndexOf + 6, iIndexOf3).toUpperCase(Locale.ROOT);
                    objA005 = Integer.valueOf(i4);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    objA004 = str;
                } catch (NumberFormatException unused) {
                }
            }
            jSONObjectA15.put("icon", AnonymousClass001.A15().put("name", objA003).put("variant", objA004).put("resourceName", strA0y9).put("color", A01(num)).put("size", objA005));
        }
        MZI mziA0d2 = nmm.A0d();
        Rect rect2 = (Rect) mziA0d2.A00(SX7.A1H);
        Object objA006 = mziA0d2.A00(sx73);
        Preconditions.checkNotNull(objA006);
        float fA002 = C18N.A00(objA006);
        if (rect2 != null) {
            jSONObjectA15.put("tapTarget", AnonymousClass001.A15().put("frame", A03(rect2, fA002)).put("is_text_node", nmm.A0i().contains(SUN.CLICKABLE_SPAN) ? true : null));
        }
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        boolean zContains = nmm.A0i().contains(SUN.TEXT);
        boolean zContains2 = nmm.A0i().contains(SUN.TEXT_PARENT);
        String strA0y10 = AbstractC56225RyY.A0y(SX7.A1K, nmm.A0d());
        if (strA0y10 != null) {
            z2 = strA0y10.isEmpty() ? false : true;
        }
        if (zContains && (z2 || !zContains2)) {
            Object objA007 = nmm.A0d().A00(SX7.A1P);
            Object objA008 = nmm.A0d().A00(SX7.A0K);
            Object objA009 = nmm.A0d().A00(SX7.A0J);
            jSONObjectA152.put("color", A01((Integer) nmm.A0d().A00(SX7.A1J))).put("font", (objA007 == null && objA009 == null && objA008 == null) ? null : AnonymousClass001.A15().put("size", objA007).put("familyName", objA009).put("weight", objA008).put("id", "universalFontId")).put("shadowColor", A01((Integer) nmm.A0d().A00(SX7.A1O)));
        }
        boolean z5 = (strA0y10 == null || strA0y10.isEmpty() || strA0y10.length() >= 200) ? false : true;
        if (zContains2 && z5) {
            jSONObjectA152.put("content", strA0y10);
        }
        if (jSONObjectA152.length() <= 0) {
            jSONObjectA152 = null;
        }
        jSONObjectA15.put("text", jSONObjectA152);
        JSONObject jSONObjectA153 = AnonymousClass001.A15();
        jSONObjectA153.put("alpha", nmm.A0d().A00(SX7.A05));
        jSONObjectA153.put("z", nmm.A0d().A00(SX7.A1b));
        jSONObjectA153.put("isEnabled", nmm.A0d().A00(SX7.A0f));
        List list4 = (List) nmm.A0d().A00(SX7.A0F);
        if (list4 != null && !list4.isEmpty()) {
            if (list4.size() == 1 || Collections.frequency(list4, list4.get(0)) == list4.size()) {
                Number number = (Number) list4.get(0);
                if (number != null) {
                    double dFloatValue = number.floatValue();
                    Object obj = number;
                    if (dFloatValue == 0.0d) {
                        obj = null;
                    }
                    strA00 = C18M.A00(1190);
                    jSONArray3 = obj;
                }
            } else {
                strA00 = "cornerRadii";
                jSONArray3 = new JSONArray((Collection) list4);
            }
            jSONObjectA153.put(strA00, jSONArray3);
        }
        Set set = (Set) nmm.A0d().A00(SX7.A09);
        if (set == null || set.isEmpty()) {
            jSONArray2 = null;
        } else {
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                String strA013 = A01((Integer) it.next());
                if (strA013 != null) {
                    arrayListA0t3.add(strA013);
                }
            }
            Collections.sort(arrayListA0t3);
            jSONArray2 = new JSONArray((Collection) arrayListA0t3);
        }
        jSONObjectA153.put("backgroundColors", jSONArray2);
        if (jSONObjectA153.length() > 0) {
            jSONObjectA15.put("view", jSONObjectA153);
        }
        return jSONObjectPut3.put("metadata", jSONObjectA15).put("creationTrace", mziA0d.A00(SX7.A0G)).put("children", A02(nmm, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0026 A[SYNTHETIC] */
    @Override // p000X.InterfaceC50485OUx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONObject Cvh(MT2 mt2) throws JSONException {
        NMM nmmA0b;
        Integer num;
        Long l;
        NMM nmmA0b2;
        List list;
        int iIndexOf;
        C46447M1v c46447M1v = mt2.A01;
        if (c46447M1v == null) {
            return null;
        }
        MZI mziA0d = c46447M1v.A0d();
        SX7 sx7 = SX7.A11;
        Boolean bool = (Boolean) mziA0d.A00(sx7);
        TSn tSn = A00;
        tSn.A00 = TSn.A01(new TS4(), null, tSn, c46447M1v);
        Map map = tSn.A02;
        Iterator itA0u = C18O.A0u(map);
        while (itA0u.hasNext()) {
            C57255Sjn c57255Sjn = (C57255Sjn) itA0u.next();
            NMM nmm = c57255Sjn.A01;
            Boolean bool2 = (Boolean) nmm.A0d().A00(SX7.A0Z);
            if (bool2 != null && bool2.booleanValue()) {
                tSn.A01 = nmm;
            }
            Integer num2 = (Integer) nmm.A0d().A00(SX7.A1a);
            if (num2 == null || num2.intValue() == -1) {
                Long l2 = (Long) nmm.A0d().A00(SX7.A0t);
                if (l2 != null) {
                    nmmA0b = nmm.A0c().A0b(l2);
                } else {
                    num = (Integer) nmm.A0d().A00(SX7.A1Z);
                    if (num != null || num.intValue() == -1) {
                        l = (Long) nmm.A0d().A00(SX7.A0s);
                        if (l == null) {
                            nmmA0b2 = nmm.A0c().A0b(l);
                        }
                    } else {
                        nmmA0b2 = nmm.A0c().A0a(num);
                    }
                    if (nmmA0b2 != null) {
                        if (nmmA0b2.A0Z() instanceof AbstractC46446M1u) {
                            nmmA0b2 = nmmA0b2.A0Z();
                        }
                        C57255Sjn c57255Sjn2 = (C57255Sjn) map.get(nmmA0b2);
                        TIH tih = TSn.A03;
                        if (c57255Sjn2 != null && !c57255Sjn.A00(c57255Sjn2)) {
                            C57255Sjn c57255SjnA00 = TIH.A00(tih, c57255Sjn);
                            if (!c57255SjnA00.A00(c57255Sjn2)) {
                                C57255Sjn c57255Sjn3 = c57255SjnA00.A00;
                                if (c57255Sjn3 != null) {
                                    c57255Sjn3.A02.remove(c57255SjnA00);
                                }
                                c57255SjnA00.A00 = null;
                                c57255Sjn2.A02.add(c57255SjnA00);
                                c57255SjnA00.A00 = c57255Sjn2;
                            }
                        }
                    }
                }
            } else {
                nmmA0b = nmm.A0c().A0a(num2);
            }
            if (nmmA0b != null) {
                if (nmmA0b.A0Z() instanceof AbstractC46446M1u) {
                    nmmA0b = nmmA0b.A0Z();
                }
                C57255Sjn c57255Sjn4 = (C57255Sjn) map.get(nmmA0b);
                TIH tih2 = TSn.A03;
                if (c57255Sjn4 != null && !c57255Sjn.A00(c57255Sjn4)) {
                    C57255Sjn c57255SjnA002 = TIH.A00(tih2, c57255Sjn);
                    C57255Sjn c57255Sjn5 = c57255Sjn4.A00;
                    if (!c57255SjnA002.A00(c57255Sjn5)) {
                        C57255Sjn c57255Sjn6 = c57255SjnA002.A00;
                        if (c57255Sjn6 != null) {
                            c57255Sjn6.A02.remove(c57255SjnA002);
                        }
                        c57255SjnA002.A00 = null;
                        if (c57255Sjn5 != null && (iIndexOf = (list = c57255Sjn5.A02).indexOf(c57255Sjn4)) >= 0) {
                            list.set(iIndexOf, c57255SjnA002);
                        }
                        c57255SjnA002.A00 = c57255Sjn5;
                        c57255Sjn.A02.add(c57255Sjn4);
                        c57255Sjn4.A00 = c57255Sjn;
                    }
                }
            } else {
                num = (Integer) nmm.A0d().A00(SX7.A1Z);
                if (num != null) {
                    l = (Long) nmm.A0d().A00(SX7.A0s);
                    if (l == null) {
                    }
                }
            }
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        JSONObject jSONObjectPut = AnonymousClass001.A15().put("offByOneThemeEnabled", c46447M1v.A0d().A00(SX7.A18)).put("accessibilityEnabled", c46447M1v.A0d().A00(SX7.A01)).put("diffNumber", c46447M1v.A0d().A00(SX7.A0I)).put("isDarkMode", c46447M1v.A0d().A00(SX7.A0u)).put("isJestE2E", c46447M1v.A0d().A00(SX7.A0x)).put("isLocalizationDetectionEnabled", c46447M1v.A0d().A00(sx7)).put("isSapienzRun", c46447M1v.A0d().A00(SX7.A0z)).put("jestE2EFilename", c46447M1v.A0d().A00(SX7.A13)).put("jestE2EIdentifier", c46447M1v.A0d().A00(SX7.A14)).put("label", c46447M1v.A0d().A00(SX7.A12)).put("locale", c46447M1v.A0d().A00(SX7.A16)).put("sapienzRequestId", c46447M1v.A0d().A00(SX7.A1E)).put("fontMultiplier", c46447M1v.A0d().A00(SX7.A1B)).put("navigationEndpoint", c46447M1v.A0d().A00(SX7.A17)).put("pixelRatio", c46447M1v.A0d().A00(SX7.A1C)).put("previousNavigationEndpoint", c46447M1v.A0d().A00(SX7.A19)).put("sessionId", c46447M1v.A0d().A00(SX7.A10)).put("autoFileTasksForFailures", c46447M1v.A0d().A00(SX7.A06));
        String strA0y = AbstractC56225RyY.A0y(SX7.A07, c46447M1v.A0d());
        if (strA0y != null && strA0y.length() > 0) {
            jSONObjectPut.put("autoFileTasksOwnerUnixname", strA0y);
        }
        String strA0y2 = AbstractC56225RyY.A0y(SX7.A08, c46447M1v.A0d());
        if (strA0y2 != null && strA0y2.length() > 0) {
            jSONObjectPut.put("autoFileTasksTestCaseRunId", strA0y2);
        }
        JSONObject jSONObjectPut2 = jSONObjectA15.put("globalMetadata", jSONObjectPut);
        boolean z = false;
        NMM nmm2 = (NMM) c46447M1v.A0g().get(0);
        if (bool != null && bool.booleanValue()) {
            z = true;
        }
        return jSONObjectPut2.put("hierarchy", A04(nmm2, z));
    }
}
