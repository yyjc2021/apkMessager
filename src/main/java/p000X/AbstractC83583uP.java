package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.common.dextricks.Constants;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3uP */
/* loaded from: classes3.dex */
public abstract class AbstractC83583uP {
    @NeverInline
    public static int A00(String str, int i) {
        return str.indexOf(38, i);
    }

    @NeverInline
    public static int A01(String str, int i) {
        return str.indexOf(61, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1216:0x021e, code lost:
    
        if (r8 != null) goto L1217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1221:0x0257, code lost:
    
        if (r14 != null) goto L1247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1228:0x027f, code lost:
    
        if (r14 != null) goto L1243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1235:0x02a2, code lost:
    
        if (r14 != null) goto L1243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1242:0x02c4, code lost:
    
        if (r14 != null) goto L1243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1243:0x02c6, code lost:
    
        r14.putExtra("matched_pattern", r9);
        r14.putExtra("access_scope", "SAME_APP");
        r14.putExtra("enforce_scope", true);
        r14.putExtra("access_domains", "[]");
        A0F(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1244:0x02d7, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1246:0x02de, code lost:
    
        if (r14 != null) goto L1247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1247:0x02e0, code lost:
    
        r14.putExtra("matched_pattern", r9);
        r14.putExtra("access_scope", "SAME_APP");
        r14.putExtra("enforce_scope", true);
        r14.putExtra("access_domains", "[]");
        A0F(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1248:0x02f1, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1811:0x0cef, code lost:
    
        r8.putExtra("matched_pattern", r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:1166:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:1184:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:1245:0x02d8 A[PHI: r9
      0x02d8: PHI (r9v98 java.lang.String) = (r9v97 java.lang.String), (r9v105 java.lang.String), (r9v114 java.lang.String) binds: [B:1233:0x028e, B:1240:0x02b0, B:1226:0x026b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1361:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:1397:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:1515:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:1560:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:1602:0x0938  */
    /* JADX WARN: Removed duplicated region for block: B:1658:0x0a21  */
    /* JADX WARN: Removed duplicated region for block: B:1690:0x0aa5  */
    /* JADX WARN: Removed duplicated region for block: B:1742:0x0b77  */
    /* JADX WARN: Removed duplicated region for block: B:1832:0x0d38  */
    /* JADX WARN: Removed duplicated region for block: B:1873:0x0de3  */
    /* JADX WARN: Removed duplicated region for block: B:1925:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1935:0x0e62 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1937:0x0e15 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1939:0x0e12 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1956:0x0519 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1958:0x04cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1960:0x04cd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1994:0x073b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1996:0x058d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1997:0x058a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2060:0x0832 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2075:0x08e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2084:0x09ae A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2086:0x096c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2090:0x0969 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2107:0x0cdc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2115:0x0ad5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2119:0x0b11 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2121:0x0ad2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2135:0x0cb1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2137:0x0bb9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2149:0x0bb6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2185:0x0d77 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A02(Context context, C4UO c4uo, String str) {
        int length;
        Intent intentA00;
        String str2;
        int i;
        int length2;
        String strSubstring;
        int i2;
        int length3;
        String strSubstring2;
        Bundle bundleA02;
        String str3;
        String str4;
        int i3;
        int length4;
        String str5;
        String strSubstring3;
        Bundle bundleA022;
        int i4;
        int length5;
        String strSubstring4;
        String str6;
        int i5;
        int length6;
        String str7;
        String strSubstring5;
        Bundle bundleA023;
        int i6;
        int length7;
        String strSubstring6;
        String str8;
        int i7;
        int length8;
        String strSubstring7;
        int i8;
        int i9;
        Intent intentA0C;
        String str9;
        Integer num;
        int i10;
        int i11;
        int length9;
        String strSubstring8;
        Bundle bundleA024;
        int i12;
        int length10;
        String strSubstring9;
        String str10;
        Bundle bundleA025;
        Intent intentA01;
        String str11;
        String str12;
        String str13;
        int i13;
        int length11;
        String strSubstring10;
        Bundle bundleA026;
        String strA00;
        Intent intentA012;
        Intent intentA002;
        int i14;
        int length12;
        String strSubstring11;
        int iIndexOf = str.indexOf(":");
        Bundle bundleA0E = null;
        if (iIndexOf >= 0) {
            String strSubstring12 = str.substring(0, iIndexOf);
            int i15 = 1;
            do {
                int i16 = iIndexOf + i15;
                length = str.length();
                if (i16 >= length || str.charAt(iIndexOf + i15) != '/') {
                    break;
                }
                i15++;
            } while (i15 <= 3);
            int i17 = iIndexOf + i15;
            if (i17 < length) {
                if (str.endsWith("/")) {
                    length--;
                }
                int i18 = length - i17;
                char[] cArr = new char[i18];
                str.getChars(i17, length, cArr, 0);
                if ("fb-biz-internal".equals(strSubstring12) && i18 > 0) {
                    char c = cArr[0];
                    if (c != 'i') {
                        if (c == 'r' && C83593uQ.A08("eported_outcomes_permissions_view", cArr, 1)) {
                            if (34 < i18) {
                                C83593uQ.A06(C0RG.A0C, cArr, 1101, 34);
                            } else {
                                Intent intentA0C2 = A0C(context, str);
                                if (intentA0C2 != null) {
                                    intentA0C2.putExtra("target_fragment", 1101);
                                    if (c4uo != null) {
                                        if (AbstractC066707j.A1B("com.facebook.pages.app.activity.helper.BizAppHideTitleBarComponentHelper") == null) {
                                            C4T5 c4t5 = (C4T5) c4uo.A01.get();
                                            if (c4t5 != null) {
                                                if (c4t5.A01()) {
                                                    intentA0C2 = c4t5.A00(context, intentA0C2);
                                                }
                                            }
                                        } else {
                                            intentA0C2 = intentA0C2.putExtra("component_helper_name", "com.facebook.pages.app.activity.helper.BizAppHideTitleBarComponentHelper");
                                        }
                                        if (intentA0C2 != null) {
                                        }
                                    } else if (intentA0C2 != null) {
                                        intentA0C2.putExtra("matched_pattern", "fb-biz-internal://reported_outcomes_permissions_view");
                                        intentA0C2.putExtra("access_scope", "SAME_APP");
                                        intentA0C2.putExtra("enforce_scope", true);
                                        intentA0C2.putExtra("access_domains", "[]");
                                        intentA0C2.putExtra("fragment_type", 1101);
                                        intentA0C2.putExtra("access_fbpermissions", "[]");
                                        intentA0C2.putExtra("app_set", "[]");
                                        return intentA0C2;
                                    }
                                }
                            }
                        }
                    } else if (C83593uQ.A08("nbox/universal_business_consent", cArr, 1) && 32 < i18) {
                        int i19 = 33;
                        char c2 = cArr[32];
                        if (c2 != '/') {
                            if (c2 == '?') {
                                i14 = i18 - i19;
                                String strA0J = AbstractC76803hP.A0J(cArr, i19, i14);
                                Bundle bundle = null;
                                Bundle bundle2 = null;
                                length12 = 0;
                                int i20 = 0;
                                boolean z = false;
                                while (true) {
                                    if (length12 >= i14) {
                                        int iA01 = A01(strA0J, length12);
                                        if (iA01 < 0) {
                                            break;
                                        }
                                        String strSubstring13 = strA0J.substring(length12, iA01);
                                        int iA00 = A00(strA0J, iA01);
                                        int i21 = iA01 + 1;
                                        if (iA00 > 0) {
                                            strSubstring11 = strA0J.substring(i21, iA00);
                                            length12 = iA00 + 1;
                                        } else {
                                            strSubstring11 = strA0J.substring(i21);
                                            length12 = strA0J.length();
                                        }
                                        if (strSubstring13.equals("entry_point")) {
                                            i20 = 1;
                                            if (bundle == null) {
                                                bundle = new Bundle(2);
                                            }
                                            bundle.putString("entry_point", strSubstring11);
                                        } else {
                                            Bundle bundleA027 = C83593uQ.A02(strSubstring13, strSubstring11, bundle2);
                                            if (bundleA027 != null) {
                                                bundle2 = bundleA027;
                                            } else {
                                                z = true;
                                            }
                                        }
                                    } else if (A0L(i20, 0, 1, z)) {
                                        Intent className = AbstractC76803hP.A03().setClassName(context, "com.facebook.messenger.neue.MainActivity");
                                        C24750yX.A0C(className);
                                        if (bundle != null) {
                                            className.putExtras(bundle);
                                        }
                                        Intent intentPutExtra = className.putExtra("key_uri", str).putExtra("key_sanitized_uri", new C0Ha().CtX(str));
                                        if (intentPutExtra != null) {
                                            intentPutExtra.putExtra("target_fragment", 1101);
                                            if (c4uo != null) {
                                                if (AbstractC066707j.A1B("com.facebook.pages.app.activity.helper.BizAppHideTitleBarComponentHelper") == null) {
                                                    C4T5 c4t52 = (C4T5) c4uo.A01.get();
                                                    if (c4t52 != null) {
                                                        if (c4t52.A01()) {
                                                            intentPutExtra = c4t52.A00(context, intentPutExtra);
                                                        }
                                                    }
                                                } else {
                                                    intentPutExtra = intentPutExtra.putExtra("component_helper_name", "com.facebook.pages.app.activity.helper.BizAppHideTitleBarComponentHelper");
                                                }
                                            }
                                            intentPutExtra.putExtra("matched_pattern", "fb-biz-internal://inbox/universal_business_consent?entry_point={?entry_point}");
                                            intentPutExtra.putExtra("access_scope", "SAME_APP");
                                            intentPutExtra.putExtra("enforce_scope", true);
                                            intentPutExtra.putExtra("access_domains", "[]");
                                            intentPutExtra.putExtra("fragment_type", 1101);
                                            intentPutExtra.putExtra("access_fbpermissions", "[]");
                                            intentPutExtra.putExtra("app_set", "[]");
                                            return intentPutExtra;
                                        }
                                    }
                                }
                            }
                        } else if (33 < i18 && cArr[33] == '?') {
                            i19 = 34;
                            i14 = i18 - i19;
                            String strA0J2 = AbstractC76803hP.A0J(cArr, i19, i14);
                            Bundle bundle3 = null;
                            Bundle bundle22 = null;
                            length12 = 0;
                            int i202 = 0;
                            boolean z2 = false;
                            while (true) {
                                if (length12 >= i14) {
                                }
                            }
                        }
                    }
                }
                if ("dialtone".equals(strSubstring12) && i18 > 0) {
                    char c3 = cArr[0];
                    if (c3 != 'o') {
                        if (c3 == 's' && 1 < i18) {
                            char c4 = cArr[1];
                            if (c4 != 't') {
                                if (c4 == 'w' && C83593uQ.A08("itch_to_", cArr, 2) && 10 < i18) {
                                    char c5 = cArr[10];
                                    if (c5 != 'd') {
                                        if (c5 == 'f' && C83593uQ.A08("ull_fb", cArr, 11)) {
                                            strA00 = C18M.A00(86);
                                            if (17 < i18) {
                                                Intent intentA013 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.dialtone.activity.DialtoneUriIntentHandlerActivity", str, cArr, 17);
                                                if (intentA013 != null) {
                                                    intentA013.putExtra("matched_pattern", strA00);
                                                    intentA013.putExtra("access_scope", "SAME_APP");
                                                    intentA013.putExtra("enforce_scope", true);
                                                    intentA013.putExtra("access_domains", "[]");
                                                    A0F(intentA013);
                                                    return intentA013;
                                                }
                                            } else {
                                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.dialtone.activity.DialtoneUriIntentHandlerActivity", str);
                                            }
                                        }
                                    } else if (C83593uQ.A08("ialtone", cArr, 11)) {
                                        strA00 = AbstractC36434HSp.A00(42);
                                        if (18 < i18) {
                                            intentA012 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.dialtone.activity.DialtoneUriIntentHandlerActivity", str, cArr, 18);
                                        } else {
                                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.dialtone.activity.DialtoneUriIntentHandlerActivity", str);
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("art", cArr, 2)) {
                                strA00 = "dialtone://start";
                                if (5 < i18) {
                                    intentA012 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.dialtone.activity.DialtoneUriIntentHandlerActivity", str, cArr, 5);
                                }
                            }
                        }
                    } else if (C83593uQ.A08("pen_zb_portal", cArr, 1)) {
                        strA00 = "dialtone://open_zb_portal";
                        if (14 < i18) {
                            intentA012 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.dialtone.activity.DialtoneUriIntentHandlerActivity", str, cArr, 14);
                        }
                    }
                }
                if ("fb".equals(strSubstring12) && i18 > 0) {
                    char c6 = cArr[0];
                    String str14 = "SAME_APP";
                    String str15 = "SAME_APP";
                    if (c6 != 'a') {
                        if (c6 != 'b') {
                            if (c6 == 'd') {
                                str14 = "PUBLIC";
                                if (1 < i18) {
                                    char c7 = cArr[1];
                                    if (c7 != 'd') {
                                        if (c7 != 'i') {
                                            if (c7 == 'y' && C83593uQ.A08("namic_descriptor", cArr, 2) && 18 < i18) {
                                                int i22 = 19;
                                                char c8 = cArr[18];
                                                if (c8 != '/') {
                                                    if (c8 == '?') {
                                                        i6 = i18 - i22;
                                                        String strA0J3 = AbstractC76803hP.A0J(cArr, i22, i6);
                                                        Bundle bundle4 = null;
                                                        length7 = 0;
                                                        int i23 = 0;
                                                        boolean z3 = false;
                                                        while (true) {
                                                            if (length7 < i6) {
                                                                int iA012 = A01(strA0J3, length7);
                                                                if (iA012 < 0) {
                                                                    break;
                                                                }
                                                                String strSubstring14 = strA0J3.substring(length7, iA012);
                                                                int iA002 = A00(strA0J3, iA012);
                                                                int i24 = iA012 + 1;
                                                                if (iA002 > 0) {
                                                                    strSubstring6 = strA0J3.substring(i24, iA002);
                                                                    length7 = iA002 + 1;
                                                                } else {
                                                                    strSubstring6 = strA0J3.substring(i24);
                                                                    length7 = strA0J3.length();
                                                                }
                                                                if (strSubstring14.equals("entry_point")) {
                                                                    i23 |= 2;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    str8 = "entry_point_val";
                                                                } else if (strSubstring14.equals("ad_account_id")) {
                                                                    i23 |= 1;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    str8 = "ad_account_id_val";
                                                                } else {
                                                                    Bundle bundleA028 = C83593uQ.A02(strSubstring14, strSubstring6, bundle4);
                                                                    if (bundleA028 != null) {
                                                                        bundle4 = bundleA028;
                                                                    } else {
                                                                        z3 = true;
                                                                    }
                                                                }
                                                                bundleA0E.putString(str8, strSubstring6);
                                                            } else {
                                                                Integer num2 = C0RG.A00;
                                                                if (C83593uQ.A07(num2, i23, 0, 3, z3)) {
                                                                    intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.payments.auth.dynamicdescriptor.DDExternalIntentActivity", str);
                                                                    if (intentA00 != null) {
                                                                        str5 = "fb://dynamic_descriptor/?ad_account_id={?ad_account_id_val}&entry_point={?entry_point_val}";
                                                                    }
                                                                } else if (C83593uQ.A07(num2, i23, 0, 1, z3) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.payments.auth.dynamicdescriptor.DDExternalIntentActivity", str)) != null) {
                                                                    str5 = "fb://dynamic_descriptor?ad_account_id={?ad_account_id_val}";
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (19 < i18 && cArr[19] == '?') {
                                                    i22 = 20;
                                                    i6 = i18 - i22;
                                                    String strA0J32 = AbstractC76803hP.A0J(cArr, i22, i6);
                                                    Bundle bundle42 = null;
                                                    length7 = 0;
                                                    int i232 = 0;
                                                    boolean z32 = false;
                                                    while (true) {
                                                        if (length7 < i6) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("altone_info_screen", cArr, 2)) {
                                            if (20 < i18) {
                                                int i25 = 21;
                                                char c9 = cArr[20];
                                                if (c9 != '/') {
                                                    if (c9 == '?') {
                                                        i5 = i18 - i25;
                                                        String strA0J4 = AbstractC76803hP.A0J(cArr, i25, i5);
                                                        Bundle bundle5 = null;
                                                        length6 = 0;
                                                        int i26 = 0;
                                                        boolean z4 = false;
                                                        while (true) {
                                                            if (length6 >= i5) {
                                                                int iA013 = A01(strA0J4, length6);
                                                                if (iA013 >= 0) {
                                                                    String strSubstring15 = strA0J4.substring(length6, iA013);
                                                                    int iA003 = A00(strA0J4, iA013);
                                                                    int i27 = iA013 + 1;
                                                                    if (iA003 > 0) {
                                                                        strSubstring5 = strA0J4.substring(i27, iA003);
                                                                        length6 = iA003 + 1;
                                                                    } else {
                                                                        strSubstring5 = strA0J4.substring(i27);
                                                                        length6 = strA0J4.length();
                                                                    }
                                                                    int iHashCode = strSubstring15.hashCode();
                                                                    String str16 = "promo";
                                                                    String strA002 = AbstractC36434HSp.A00(362);
                                                                    switch (iHashCode) {
                                                                        case -1502685548:
                                                                            if (strSubstring15.equals(strA002)) {
                                                                                Boolean boolA03 = C83593uQ.A03(strSubstring5);
                                                                                if (boolA03 == null) {
                                                                                    break;
                                                                                } else {
                                                                                    i26 |= 4;
                                                                                    bundleA0E = A0E(bundleA0E);
                                                                                    A0K(bundleA0E, boolA03, strA002);
                                                                                }
                                                                            } else {
                                                                                bundleA023 = C83593uQ.A02(strSubstring15, strSubstring5, bundle5);
                                                                                if (bundleA023 == null) {
                                                                                    bundle5 = bundleA023;
                                                                                } else {
                                                                                    z4 = true;
                                                                                }
                                                                            }
                                                                        case 106940687:
                                                                            if (strSubstring15.equals("promo")) {
                                                                                i26 |= 2;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                bundleA0E.putString(str16, strSubstring5);
                                                                            } else {
                                                                                bundleA023 = C83593uQ.A02(strSubstring15, strSubstring5, bundle5);
                                                                                if (bundleA023 == null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 1901043637:
                                                                            if (strSubstring15.equals("location")) {
                                                                                i26 |= 1;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                str16 = "location";
                                                                                bundleA0E.putString(str16, strSubstring5);
                                                                            } else {
                                                                                bundleA023 = C83593uQ.A02(strSubstring15, strSubstring5, bundle5);
                                                                                if (bundleA023 == null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        default:
                                                                            bundleA023 = C83593uQ.A02(strSubstring15, strSubstring5, bundle5);
                                                                            if (bundleA023 == null) {
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            } else {
                                                                Integer num3 = C0RG.A00;
                                                                if (C83593uQ.A07(num3, i26, 0, 5, z4)) {
                                                                    intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.zero.settings.FlexSettingsActivity", str);
                                                                    if (intentA00 != null) {
                                                                        str7 = "fb://dialtone_info_screen/?location={?location}&notification_acked={?!notification_acked}";
                                                                    }
                                                                } else if (C83593uQ.A07(num3, i26, 0, 3, z4)) {
                                                                    intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.zero.settings.FlexSettingsActivity", str);
                                                                    if (intentA00 != null) {
                                                                        str7 = "fb://dialtone_info_screen/?location={?location}&promo={?promo}";
                                                                    }
                                                                } else if (C83593uQ.A07(num3, i26, 0, 1, z4) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.zero.settings.FlexSettingsActivity", str)) != null) {
                                                                    str7 = "fb://dialtone_info_screen/?location={?location}";
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (21 < i18 && cArr[21] == '?') {
                                                    i25 = 22;
                                                    i5 = i18 - i25;
                                                    String strA0J42 = AbstractC76803hP.A0J(cArr, i25, i5);
                                                    Bundle bundle52 = null;
                                                    length6 = 0;
                                                    int i262 = 0;
                                                    boolean z42 = false;
                                                    while (true) {
                                                        if (length6 >= i5) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.zero.settings.FlexSettingsActivity", str);
                                                if (intentA00 != null) {
                                                    str2 = "fb://dialtone_info_screen";
                                                    intentA00.putExtra("matched_pattern", str2);
                                                    str3 = "access_scope";
                                                    str4 = str14;
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("_self_resolution", cArr, 2) && 18 < i18) {
                                        int i28 = 19;
                                        char c10 = cArr[18];
                                        if (c10 != '/') {
                                            if (c10 == '?') {
                                                i4 = i18 - i28;
                                                String strA0J5 = AbstractC76803hP.A0J(cArr, i28, i4);
                                                Bundle bundle6 = null;
                                                length5 = 0;
                                                int i29 = 0;
                                                boolean z5 = false;
                                                while (true) {
                                                    if (length5 < i4) {
                                                        int iA014 = A01(strA0J5, length5);
                                                        if (iA014 < 0) {
                                                            break;
                                                        }
                                                        String strSubstring16 = strA0J5.substring(length5, iA014);
                                                        int iA004 = A00(strA0J5, iA014);
                                                        int i30 = iA014 + 1;
                                                        if (iA004 > 0) {
                                                            strSubstring4 = strA0J5.substring(i30, iA004);
                                                            length5 = iA004 + 1;
                                                        } else {
                                                            strSubstring4 = strA0J5.substring(i30);
                                                            length5 = strA0J5.length();
                                                        }
                                                        if (strSubstring16.equals("entry_point")) {
                                                            i29 |= 2;
                                                            bundleA0E = A0E(bundleA0E);
                                                            str6 = "entry_point_val";
                                                        } else if (strSubstring16.equals("ad_account_id")) {
                                                            i29 |= 1;
                                                            bundleA0E = A0E(bundleA0E);
                                                            str6 = "ad_account_id_val";
                                                        } else {
                                                            Bundle bundleA029 = C83593uQ.A02(strSubstring16, strSubstring4, bundle6);
                                                            if (bundleA029 != null) {
                                                                bundle6 = bundleA029;
                                                            } else {
                                                                z5 = true;
                                                            }
                                                        }
                                                        bundleA0E.putString(str6, strSubstring4);
                                                    } else {
                                                        Integer num4 = C0RG.A00;
                                                        if (C83593uQ.A07(num4, i29, 0, 3, z5)) {
                                                            intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.payments.auth.dynamicdescriptor.DDExternalIntentActivity", str);
                                                            if (intentA00 != null) {
                                                                str5 = "fb://dd_self_resolution/?ad_account_id={?ad_account_id_val}&entry_point={?entry_point_val}";
                                                            }
                                                        } else if (C83593uQ.A07(num4, i29, 0, 1, z5) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.payments.auth.dynamicdescriptor.DDExternalIntentActivity", str)) != null) {
                                                            str5 = "fb://dd_self_resolution?ad_account_id={?ad_account_id_val}";
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (19 < i18 && cArr[19] == '?') {
                                            i28 = 20;
                                            i4 = i18 - i28;
                                            String strA0J52 = AbstractC76803hP.A0J(cArr, i28, i4);
                                            Bundle bundle62 = null;
                                            length5 = 0;
                                            int i292 = 0;
                                            boolean z52 = false;
                                            while (true) {
                                                if (length5 < i4) {
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (c6 != 'g') {
                                    if (c6 != 'i') {
                                        if (c6 != 'z') {
                                            switch (c6) {
                                                case 'm':
                                                    if (1 < i18) {
                                                        char c11 = cArr[1];
                                                        if (c11 != 'a') {
                                                            if (c11 == 'o' && C83593uQ.A08("bile_center", cArr, 2)) {
                                                                if (13 >= i18) {
                                                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.zero.settings.MobileCenterURLHandler", str);
                                                                    if (intentA00 != null) {
                                                                        str7 = "fb://mobile_center";
                                                                        intentA00.putExtra("matched_pattern", str7);
                                                                        str3 = "access_scope";
                                                                        str4 = "PUBLIC";
                                                                        break;
                                                                    }
                                                                } else if (cArr[13] == '_' && C83593uQ.A08("after_hping", cArr, 14)) {
                                                                    if (25 >= i18) {
                                                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.zero.settings.MobileCenterPingActivity", str);
                                                                        if (intentA00 != null) {
                                                                            str2 = "fb://mobile_center_after_hping";
                                                                            intentA00.putExtra("matched_pattern", str2);
                                                                            str3 = "access_scope";
                                                                            str4 = str14;
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        intentA01 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.zero.settings.MobileCenterPingActivity", str, cArr, 25);
                                                                        if (intentA01 != null) {
                                                                            str11 = "fb://mobile_center_after_hping";
                                                                            intentA01.putExtra("matched_pattern", str11);
                                                                            str12 = "access_scope";
                                                                            str13 = "SAME_APP";
                                                                            intentA01.putExtra(str12, str13);
                                                                            intentA01.putExtra("enforce_scope", true);
                                                                            intentA01.putExtra("access_domains", "[]");
                                                                            A0F(intentA01);
                                                                            return intentA01;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else if (C83593uQ.A08("ps", cArr, 2)) {
                                                            i8 = 4;
                                                            if (4 < i18) {
                                                                num = C0RG.A00;
                                                                i10 = 133;
                                                                C83593uQ.A06(num, cArr, i10, i8);
                                                                break;
                                                            } else {
                                                                i9 = 133;
                                                                intentA0C = A0C(context, str);
                                                                if (intentA0C != null) {
                                                                    intentA0C.putExtra("target_fragment", 133);
                                                                    if (c4uo != null) {
                                                                        if (AbstractC066707j.A1B("com.facebook.maps.GenericMapsUriMapHelper") == null) {
                                                                            C4T5 c4t53 = (C4T5) c4uo.A04.get();
                                                                            if (c4t53 != null) {
                                                                                if (c4t53.A01()) {
                                                                                    intentA0C = c4t53.A00(context, intentA0C);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            intentA0C = intentA0C.putExtra("component_helper_name", "com.facebook.maps.GenericMapsUriMapHelper");
                                                                        }
                                                                    }
                                                                    if (intentA0C != null) {
                                                                        str9 = "fb://maps";
                                                                        intentA0C.putExtra("matched_pattern", str9);
                                                                        intentA0C.putExtra("access_scope", "SAME_APP");
                                                                        intentA0C.putExtra("enforce_scope", true);
                                                                        intentA0C.putExtra("access_domains", "[]");
                                                                        intentA0C.putExtra("fragment_type", i9);
                                                                        intentA0C.putExtra("access_fbpermissions", "[]");
                                                                        intentA0C.putExtra("app_set", "[]");
                                                                        return intentA0C;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    break;
                                                case 'n':
                                                    if (C83593uQ.A08("ativesso", cArr, 1)) {
                                                        if (9 >= i18) {
                                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.account.login.annotations.LoginViaBrowserComponentHelper", str);
                                                            if (intentA00 != null) {
                                                                str7 = "fb://nativesso";
                                                                intentA00.putExtra("matched_pattern", str7);
                                                                str3 = "access_scope";
                                                                str4 = "PUBLIC";
                                                                break;
                                                            }
                                                        } else {
                                                            intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.account.login.annotations.LoginViaBrowserComponentHelper", str, cArr, 9);
                                                            if (intentA01 != null) {
                                                                intentA01.putExtra("matched_pattern", "fb://nativesso");
                                                                str12 = "access_scope";
                                                                str13 = "PUBLIC";
                                                                intentA01.putExtra(str12, str13);
                                                                intentA01.putExtra("enforce_scope", true);
                                                                intentA01.putExtra("access_domains", "[]");
                                                                A0F(intentA01);
                                                                return intentA01;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                case 'o':
                                                    if (C83593uQ.A08("auth_account_linking", cArr, 1) && 21 < i18) {
                                                        int i31 = 22;
                                                        char c12 = cArr[21];
                                                        if (c12 != '/') {
                                                            if (c12 == '?') {
                                                                i13 = i18 - i31;
                                                                String strA0J6 = AbstractC76803hP.A0J(cArr, i31, i13);
                                                                Bundle bundle7 = null;
                                                                length11 = 0;
                                                                int i32 = 0;
                                                                boolean z6 = false;
                                                                while (true) {
                                                                    if (length11 < i13) {
                                                                        Integer num5 = C0RG.A0C;
                                                                        if (!C83593uQ.A07(num5, i32, 0, 14, z6)) {
                                                                            if (!C83593uQ.A07(num5, i32, 0, 6, z6)) {
                                                                                if (C83593uQ.A07(num5, i32, 0, 1, z6) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.fboauthaccountlinking.FbOAuthAccountLinkingActivity", str)) != null) {
                                                                                    str7 = "fb://oauth_account_linking/?error={?error}";
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.fboauthaccountlinking.FbOAuthAccountLinkingActivity", str);
                                                                                if (intentA00 != null) {
                                                                                    str7 = "fb://oauth_account_linking/?state={?state}&code={?code}";
                                                                                    break;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.fboauthaccountlinking.FbOAuthAccountLinkingActivity", str);
                                                                            if (intentA00 != null) {
                                                                                str7 = "fb://oauth_account_linking/?state={?state}&code={?code}&savetocart={?savetocart}";
                                                                                break;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        int iA015 = A01(strA0J6, length11);
                                                                        if (iA015 < 0) {
                                                                            break;
                                                                        } else {
                                                                            String strSubstring17 = strA0J6.substring(length11, iA015);
                                                                            int iA005 = A00(strA0J6, iA015);
                                                                            int i33 = iA015 + 1;
                                                                            if (iA005 > 0) {
                                                                                strSubstring10 = strA0J6.substring(i33, iA005);
                                                                                length11 = iA005 + 1;
                                                                            } else {
                                                                                strSubstring10 = strA0J6.substring(i33);
                                                                                length11 = strA0J6.length();
                                                                            }
                                                                            String str17 = "code";
                                                                            switch (strSubstring17.hashCode()) {
                                                                                case 3059181:
                                                                                    if (!strSubstring17.equals("code")) {
                                                                                        bundleA026 = C83593uQ.A02(strSubstring17, strSubstring10, bundle7);
                                                                                        if (bundleA026 == null) {
                                                                                            z6 = true;
                                                                                            break;
                                                                                        } else {
                                                                                            bundle7 = bundleA026;
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        i32 |= 2;
                                                                                        bundleA0E = A0E(bundleA0E);
                                                                                        bundleA0E.putString(str17, strSubstring10);
                                                                                        break;
                                                                                    }
                                                                                case 96784904:
                                                                                    if (strSubstring17.equals("error")) {
                                                                                        i32 |= 1;
                                                                                        bundleA0E = A0E(bundleA0E);
                                                                                        bundleA0E.putString("error", strSubstring10);
                                                                                        break;
                                                                                    } else {
                                                                                        bundleA026 = C83593uQ.A02(strSubstring17, strSubstring10, bundle7);
                                                                                        if (bundleA026 == null) {
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 109757585:
                                                                                    if (strSubstring17.equals("state")) {
                                                                                        i32 |= 4;
                                                                                        bundleA0E = A0E(bundleA0E);
                                                                                        str17 = "state";
                                                                                        bundleA0E.putString(str17, strSubstring10);
                                                                                        break;
                                                                                    } else {
                                                                                        bundleA026 = C83593uQ.A02(strSubstring17, strSubstring10, bundle7);
                                                                                        if (bundleA026 == null) {
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 2009646040:
                                                                                    if (strSubstring17.equals("savetocart")) {
                                                                                        i32 |= 8;
                                                                                        bundleA0E = A0E(bundleA0E);
                                                                                        str17 = "savetocart";
                                                                                        bundleA0E.putString(str17, strSubstring10);
                                                                                        break;
                                                                                    } else {
                                                                                        bundleA026 = C83593uQ.A02(strSubstring17, strSubstring10, bundle7);
                                                                                        if (bundleA026 == null) {
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    bundleA026 = C83593uQ.A02(strSubstring17, strSubstring10, bundle7);
                                                                                    if (bundleA026 == null) {
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else if (22 < i18 && cArr[22] == '?') {
                                                            i31 = 23;
                                                            i13 = i18 - i31;
                                                            String strA0J62 = AbstractC76803hP.A0J(cArr, i31, i13);
                                                            Bundle bundle72 = null;
                                                            length11 = 0;
                                                            int i322 = 0;
                                                            boolean z62 = false;
                                                            while (true) {
                                                                if (length11 < i13) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    return A04(context, c4uo, strSubstring12, str, cArr, c6, i18);
                                            }
                                        } else if (C83593uQ.A08("ero_upsell", cArr, 1)) {
                                            if (11 < i18) {
                                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.zero.upsell.activity.ZeroUpsellBuyConfirmInterstitialActivity", str, cArr, 11);
                                                if (intentA01 != null) {
                                                    str11 = "fb://zero_upsell";
                                                    intentA01.putExtra("matched_pattern", str11);
                                                    str12 = "access_scope";
                                                    str13 = "SAME_APP";
                                                    intentA01.putExtra(str12, str13);
                                                    intentA01.putExtra("enforce_scope", true);
                                                    intentA01.putExtra("access_domains", "[]");
                                                    A0F(intentA01);
                                                    return intentA01;
                                                }
                                            } else {
                                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.zero.upsell.activity.ZeroUpsellBuyConfirmInterstitialActivity", str);
                                                if (intentA00 != null) {
                                                    str2 = "fb://zero_upsell";
                                                    intentA00.putExtra("matched_pattern", str2);
                                                    str3 = "access_scope";
                                                    str4 = str14;
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("ns", cArr, 1) && 3 < i18) {
                                        char c13 = cArr[3];
                                        if (c13 != 'p') {
                                            if (c13 == 't' && C83593uQ.A08("antgames", cArr, 4) && 12 < i18) {
                                                int i34 = 13;
                                                char c14 = cArr[12];
                                                if (c14 != '/') {
                                                    if (c14 == '?') {
                                                        i11 = i18 - i34;
                                                        String strA0J7 = AbstractC76803hP.A0J(cArr, i34, i11);
                                                        Bundle bundle8 = null;
                                                        length9 = 0;
                                                        int i35 = 0;
                                                        boolean z7 = false;
                                                        while (true) {
                                                            if (length9 >= i11) {
                                                                int iA016 = A01(strA0J7, length9);
                                                                if (iA016 >= 0) {
                                                                    String strSubstring18 = strA0J7.substring(length9, iA016);
                                                                    int iA006 = A00(strA0J7, iA016);
                                                                    int i36 = iA016 + 1;
                                                                    if (iA006 > 0) {
                                                                        strSubstring8 = strA0J7.substring(i36, iA006);
                                                                        length9 = iA006 + 1;
                                                                    } else {
                                                                        strSubstring8 = strA0J7.substring(i36);
                                                                        length9 = strA0J7.length();
                                                                    }
                                                                    int iHashCode2 = strSubstring18.hashCode();
                                                                    String strA003 = AbstractC44809L6o.A00(560);
                                                                    String str18 = "custom_update_id";
                                                                    String strA004 = AbstractC44809L6o.A00(357);
                                                                    String strA005 = AbstractC44809L6o.A00(491);
                                                                    switch (iHashCode2) {
                                                                        case -1963941673:
                                                                            if (strSubstring18.equals(strA005)) {
                                                                                Boolean boolA032 = C83593uQ.A03(strSubstring8);
                                                                                if (boolA032 == null) {
                                                                                    break;
                                                                                } else {
                                                                                    i35 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                                                                                    bundleA0E = A0E(bundleA0E);
                                                                                    A0K(bundleA0E, boolA032, strA005);
                                                                                }
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                    bundle8 = bundleA024;
                                                                                } else {
                                                                                    z7 = true;
                                                                                }
                                                                            }
                                                                        case -1920813937:
                                                                            if (strSubstring18.equals(strA004)) {
                                                                                i35 |= 16;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                bundleA0E.putString(strA004, strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case -1747027921:
                                                                            if (strSubstring18.equals("content_identifier")) {
                                                                                i35 |= 32;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                str18 = "content_identifer";
                                                                                bundleA0E.putString(str18, strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case -1690722221:
                                                                            if (strSubstring18.equals("message_id")) {
                                                                                i35 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                str18 = "invitation_id";
                                                                                bundleA0E.putString(str18, strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case -987085565:
                                                                            if (strSubstring18.equals("custom_update_id")) {
                                                                                i35 |= 64;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                bundleA0E.putString(str18, strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case -896505829:
                                                                            if (strSubstring18.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                                                                i35 |= 65536;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                bundleA0E.putString(Property.SYMBOL_Z_ORDER_SOURCE, strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case -786701938:
                                                                            if (strSubstring18.equals("payload")) {
                                                                                i35 |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                str18 = "entry_point_data";
                                                                                bundleA0E.putString(str18, strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case -352605950:
                                                                            if (strSubstring18.equals(strA003)) {
                                                                                Boolean boolA033 = C83593uQ.A03(strSubstring8);
                                                                                if (boolA033 == null) {
                                                                                    break;
                                                                                } else {
                                                                                    i35 |= 131072;
                                                                                    bundleA0E = A0E(bundleA0E);
                                                                                    A0K(bundleA0E, boolA033, strA003);
                                                                                }
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case -186784767:
                                                                            if (strSubstring18.equals("cgreferral")) {
                                                                                i35 |= 2;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                bundleA0E.putString("cgreferral", strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 93029116:
                                                                            if (strSubstring18.equals("appid")) {
                                                                                i35 |= 1;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                str18 = "app_id";
                                                                                bundleA0E.putString(str18, strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 273787307:
                                                                            if (strSubstring18.equals("context_id")) {
                                                                                i35 |= Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                str18 = "source_id";
                                                                                bundleA0E.putString(str18, strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 300958165:
                                                                            String strA006 = AbstractC44809L6o.A00(490);
                                                                            if (strSubstring18.equals(strA006)) {
                                                                                Boolean boolA034 = C83593uQ.A03(strSubstring8);
                                                                                if (boolA034 == null) {
                                                                                    break;
                                                                                } else {
                                                                                    i35 |= 4096;
                                                                                    bundleA0E = A0E(bundleA0E);
                                                                                    A0K(bundleA0E, boolA034, strA006);
                                                                                }
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 474216384:
                                                                            if (strSubstring18.equals("click_identifier")) {
                                                                                i35 |= 8;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                str18 = "click_identifer";
                                                                                bundleA0E.putString(str18, strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 1001169767:
                                                                            if (strSubstring18.equals("game_type")) {
                                                                                Long lA04 = C83593uQ.A04(strSubstring8);
                                                                                if (lA04 == null) {
                                                                                    break;
                                                                                } else {
                                                                                    i35 |= 512;
                                                                                    bundleA0E = A0E(bundleA0E);
                                                                                    bundleA0E.putLong("game_type", lA04.longValue());
                                                                                }
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 1116948426:
                                                                            if (strSubstring18.equals("context_type")) {
                                                                                i35 |= Constants.LOAD_RESULT_WITH_VDEX_ODEX;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                str18 = "source_context";
                                                                                bundleA0E.putString(str18, strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 1428012417:
                                                                            if (strSubstring18.equals("chaining")) {
                                                                                Boolean boolA035 = C83593uQ.A03(strSubstring8);
                                                                                if (boolA035 == null) {
                                                                                    break;
                                                                                } else {
                                                                                    i35 |= 4;
                                                                                    bundleA0E = A0E(bundleA0E);
                                                                                    A0K(bundleA0E, boolA035, "chaining_activity");
                                                                                }
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 1508331311:
                                                                            if (strSubstring18.equals("gd_impression_id")) {
                                                                                i35 |= 1024;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                bundleA0E.putString("gd_impression_id", strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 1813489685:
                                                                            if (strSubstring18.equals("entrypoint_feature")) {
                                                                                i35 |= 128;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                bundleA0E.putString("entrypoint_feature", strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 1825652256:
                                                                            String strA007 = AbstractC44809L6o.A00(402);
                                                                            if (strSubstring18.equals(strA007)) {
                                                                                i35 |= 256;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                bundleA0E.putString(strA007, strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 1925960934:
                                                                            if (strSubstring18.equals("play_style")) {
                                                                                i35 |= Constants.LOAD_RESULT_PGO;
                                                                                bundleA0E = A0E(bundleA0E);
                                                                                bundleA0E.putString("play_style", strSubstring8);
                                                                            } else {
                                                                                bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        default:
                                                                            bundleA024 = C83593uQ.A02(strSubstring18, strSubstring8, bundle8);
                                                                            if (bundleA024 != null) {
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            } else {
                                                                Integer num6 = C0RG.A0C;
                                                                if (C83593uQ.A07(num6, i35, 851969, 1048575, z7)) {
                                                                    intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.quicksilver.QuicksilverActivity", str);
                                                                    if (intentA00 != null) {
                                                                        str7 = "fb://instantgames?source={source}&appid={app_id}&payload={?entry_point_data}&context_type={source_context}&context_id={source_id}&chaining={?!chaining_activity}&tab_redirection={?!tab_redirection}&open_tab_on_close={?!open_tab_on_close}&open_play_pivot_tab_on_close={?!open_play_pivot_tab_on_close}&game_type={?#game_type}&cloud_binary_id={?cloud_binary_id}&message_id={?invitation_id}&entrypoint_video_id={?entrypoint_video_id}&custom_update_id={?custom_update_id}&content_identifier={?content_identifer}&click_identifier={?click_identifer}&cgreferral={?cgreferral}&entrypoint_feature={?entrypoint_feature}&gd_impression_id={?gd_impression_id}&play_style={?play_style}";
                                                                    }
                                                                } else if (C83593uQ.A07(num6, i35, 65537, 262143, z7) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.quicksilver.QuicksilverActivity", str)) != null) {
                                                                    str7 = "fb://instantgames?source={source}&appid={app_id}&payload={?entry_point_data}&chaining={?!chaining_activity}&tab_redirection={?!tab_redirection}&open_tab_on_close={?!open_tab_on_close}&open_play_pivot_tab_on_close={?!open_play_pivot_tab_on_close}&game_type={?#game_type}&cloud_binary_id={?cloud_binary_id}&message_id={?invitation_id}&entrypoint_video_id={?entrypoint_video_id}&custom_update_id={?custom_update_id}&content_identifier={?content_identifer}&click_identifier={?click_identifer}&cgreferral={?cgreferral}&entrypoint_feature={?entrypoint_feature}&gd_impression_id={?gd_impression_id}&play_style={?play_style}";
                                                                }
                                                            }
                                                        }
                                                    } else if (c14 == 's' && C83593uQ.A08("hortcut", cArr, 13) && 20 < i18) {
                                                        int i37 = 21;
                                                        char c15 = cArr[20];
                                                        if (c15 != '/') {
                                                            if (c15 == '?') {
                                                                i12 = i18 - i37;
                                                                String strA0J8 = AbstractC76803hP.A0J(cArr, i37, i12);
                                                                Bundle bundle9 = null;
                                                                length10 = 0;
                                                                int i38 = 0;
                                                                boolean z8 = false;
                                                                while (true) {
                                                                    if (length10 < i12) {
                                                                        int iA017 = A01(strA0J8, length10);
                                                                        if (iA017 >= 0) {
                                                                            String strSubstring19 = strA0J8.substring(length10, iA017);
                                                                            int iA007 = A00(strA0J8, iA017);
                                                                            int i39 = iA017 + 1;
                                                                            if (iA007 > 0) {
                                                                                strSubstring9 = strA0J8.substring(i39, iA007);
                                                                                length10 = iA007 + 1;
                                                                            } else {
                                                                                strSubstring9 = strA0J8.substring(i39);
                                                                                length10 = strA0J8.length();
                                                                            }
                                                                            switch (strSubstring19.hashCode()) {
                                                                                case -786701938:
                                                                                    if (strSubstring19.equals("payload")) {
                                                                                        i38 |= 4;
                                                                                        bundleA0E = A0E(bundleA0E);
                                                                                        str10 = "entry_point_data";
                                                                                        bundleA0E.putString(str10, strSubstring9);
                                                                                    } else {
                                                                                        bundleA025 = C83593uQ.A02(strSubstring19, strSubstring9, bundle9);
                                                                                        if (bundleA025 == null) {
                                                                                            bundle9 = bundleA025;
                                                                                        } else {
                                                                                            z8 = true;
                                                                                        }
                                                                                    }
                                                                                case 93029116:
                                                                                    if (strSubstring19.equals("appid")) {
                                                                                        i38 |= 1;
                                                                                        bundleA0E = A0E(bundleA0E);
                                                                                        str10 = "app_id";
                                                                                        bundleA0E.putString(str10, strSubstring9);
                                                                                    } else {
                                                                                        bundleA025 = C83593uQ.A02(strSubstring19, strSubstring9, bundle9);
                                                                                        if (bundleA025 == null) {
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 1001169767:
                                                                                    if (strSubstring19.equals("game_type")) {
                                                                                        Long lA042 = C83593uQ.A04(strSubstring9);
                                                                                        if (lA042 == null) {
                                                                                            break;
                                                                                        } else {
                                                                                            i38 |= 2;
                                                                                            bundleA0E = A0E(bundleA0E);
                                                                                            bundleA0E.putLong("game_type", lA042.longValue());
                                                                                        }
                                                                                    } else {
                                                                                        bundleA025 = C83593uQ.A02(strSubstring19, strSubstring9, bundle9);
                                                                                        if (bundleA025 == null) {
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    bundleA025 = C83593uQ.A02(strSubstring19, strSubstring9, bundle9);
                                                                                    if (bundleA025 == null) {
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    } else if (A0L(i38, 1, 7, z8) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, AbstractC44809L6o.A00(369), str)) != null) {
                                                                        str7 = "fb://instantgamesshortcut?appid={app_id}&payload={?entry_point_data}&game_type={?#game_type}";
                                                                    }
                                                                }
                                                            }
                                                        } else if (21 < i18 && cArr[21] == '?') {
                                                            i37 = 22;
                                                            i12 = i18 - i37;
                                                            String strA0J82 = AbstractC76803hP.A0J(cArr, i37, i12);
                                                            Bundle bundle92 = null;
                                                            length10 = 0;
                                                            int i382 = 0;
                                                            boolean z82 = false;
                                                            while (true) {
                                                                if (length10 < i12) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (13 < i18 && cArr[13] == '?') {
                                                    i34 = 14;
                                                    i11 = i18 - i34;
                                                    String strA0J72 = AbstractC76803hP.A0J(cArr, i34, i11);
                                                    Bundle bundle82 = null;
                                                    length9 = 0;
                                                    int i352 = 0;
                                                    boolean z72 = false;
                                                    while (true) {
                                                        if (length9 >= i11) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("iration_settings", cArr, 4)) {
                                            i8 = 20;
                                            if (20 < i18) {
                                                num = C0RG.A00;
                                                i10 = 406;
                                                C83593uQ.A06(num, cArr, i10, i8);
                                            } else {
                                                i9 = 406;
                                                intentA0C = A0C(context, str);
                                                if (intentA0C != null) {
                                                    intentA0C.putExtra("target_fragment", 406);
                                                    str9 = "fb://inspiration_settings";
                                                    intentA0C.putExtra("matched_pattern", str9);
                                                    intentA0C.putExtra("access_scope", "SAME_APP");
                                                    intentA0C.putExtra("enforce_scope", true);
                                                    intentA0C.putExtra("access_domains", "[]");
                                                    intentA0C.putExtra("fragment_type", i9);
                                                    intentA0C.putExtra("access_fbpermissions", "[]");
                                                    intentA0C.putExtra("app_set", "[]");
                                                    return intentA0C;
                                                }
                                            }
                                        }
                                    }
                                    intentA00.putExtra("enforce_scope", true);
                                    intentA00.putExtra("access_domains", "[]");
                                    A0F(intentA00);
                                    return intentA00;
                                }
                                if (C83593uQ.A08("dpr_consents", cArr, 1)) {
                                    if (13 < i18) {
                                        int i40 = 14;
                                        char c16 = cArr[13];
                                        if (c16 != '/') {
                                            if (c16 == '?') {
                                                i7 = i18 - i40;
                                                String strA0J9 = AbstractC76803hP.A0J(cArr, i40, i7);
                                                Bundle bundle10 = null;
                                                length8 = 0;
                                                int i41 = 0;
                                                boolean z9 = false;
                                                while (true) {
                                                    if (length8 < i7) {
                                                        int iA018 = A01(strA0J9, length8);
                                                        if (iA018 < 0) {
                                                            break;
                                                        }
                                                        String strSubstring20 = strA0J9.substring(length8, iA018);
                                                        int iA008 = A00(strA0J9, iA018);
                                                        int i42 = iA018 + 1;
                                                        if (iA008 > 0) {
                                                            strSubstring7 = strA0J9.substring(i42, iA008);
                                                            length8 = iA008 + 1;
                                                        } else {
                                                            strSubstring7 = strA0J9.substring(i42);
                                                            length8 = strA0J9.length();
                                                        }
                                                        if (strSubstring20.equals(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY)) {
                                                            i41 |= 2;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, strSubstring7);
                                                        } else if (strSubstring20.equals("extra_data")) {
                                                            i41 |= 1;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("extra_data", strSubstring7);
                                                        } else {
                                                            Bundle bundleA0210 = C83593uQ.A02(strSubstring20, strSubstring7, bundle10);
                                                            if (bundleA0210 != null) {
                                                                bundle10 = bundleA0210;
                                                            } else {
                                                                z9 = true;
                                                            }
                                                        }
                                                    } else if (A0L(i41, 0, 3, z9) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.businessintegrity.gdpr.consents.GDPRConsentsActivity", str)) != null) {
                                                        str2 = "fb://gdpr_consents?version={?version}&extra_data={?extra_data}";
                                                    }
                                                }
                                            }
                                        } else if (14 < i18 && cArr[14] == '?') {
                                            i40 = 15;
                                            i7 = i18 - i40;
                                            String strA0J92 = AbstractC76803hP.A0J(cArr, i40, i7);
                                            Bundle bundle102 = null;
                                            length8 = 0;
                                            int i412 = 0;
                                            boolean z92 = false;
                                            while (true) {
                                                if (length8 < i7) {
                                                }
                                            }
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.businessintegrity.gdpr.consents.GDPRConsentsActivity", str);
                                        if (intentA00 != null) {
                                            str2 = "fb://gdpr_consents";
                                            intentA00.putExtra("matched_pattern", str2);
                                            str3 = "access_scope";
                                            str4 = str14;
                                        }
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("wp_login", cArr, 1) && 9 < i18) {
                            int i43 = 10;
                            char c17 = cArr[9];
                            if (c17 != '/') {
                                if (c17 == '?') {
                                    i3 = i18 - i43;
                                    String strA0J10 = AbstractC76803hP.A0J(cArr, i43, i3);
                                    Bundle bundle11 = null;
                                    length4 = 0;
                                    int i44 = 0;
                                    boolean z10 = false;
                                    while (true) {
                                        if (length4 >= i3) {
                                            int iA019 = A01(strA0J10, length4);
                                            if (iA019 >= 0) {
                                                String strSubstring21 = strA0J10.substring(length4, iA019);
                                                int iA009 = A00(strA0J10, iA019);
                                                int i45 = iA019 + 1;
                                                if (iA009 > 0) {
                                                    strSubstring3 = strA0J10.substring(i45, iA009);
                                                    length4 = iA009 + 1;
                                                } else {
                                                    strSubstring3 = strA0J10.substring(i45);
                                                    length4 = strA0J10.length();
                                                }
                                                String str19 = "code";
                                                switch (strSubstring21.hashCode()) {
                                                    case 3059181:
                                                        if (!strSubstring21.equals("code")) {
                                                            bundleA022 = C83593uQ.A02(strSubstring21, strSubstring3, bundle11);
                                                            if (bundleA022 != null) {
                                                                z10 = true;
                                                                break;
                                                            } else {
                                                                bundle11 = bundleA022;
                                                                break;
                                                            }
                                                        } else {
                                                            i44 |= 2;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString(str19, strSubstring3);
                                                            break;
                                                        }
                                                    case 96784904:
                                                        if (strSubstring21.equals("error")) {
                                                            i44 |= 1;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("error", strSubstring3);
                                                            break;
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring21, strSubstring3, bundle11);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    case 109757585:
                                                        if (strSubstring21.equals("state")) {
                                                            i44 |= 4;
                                                            bundleA0E = A0E(bundleA0E);
                                                            str19 = "state";
                                                            bundleA0E.putString(str19, strSubstring3);
                                                            break;
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring21, strSubstring3, bundle11);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        bundleA022 = C83593uQ.A02(strSubstring21, strSubstring3, bundle11);
                                                        if (bundleA022 != null) {
                                                        }
                                                        break;
                                                }
                                            }
                                        } else {
                                            Integer num7 = C0RG.A0C;
                                            str15 = "PUBLIC";
                                            if (C83593uQ.A07(num7, i44, 0, 6, z10)) {
                                                intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.bwpclientauthmanager.AuthenticationActivity", str);
                                                if (intentA00 != null) {
                                                    str5 = "fb://bwp_login/?state={?state}&code={?code}";
                                                }
                                            } else if (C83593uQ.A07(num7, i44, 0, 1, z10) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.bwpclientauthmanager.AuthenticationActivity", str)) != null) {
                                                str5 = "fb://bwp_login/?error={?error}";
                                            }
                                        }
                                    }
                                }
                            } else if (10 < i18 && cArr[10] == '?') {
                                i43 = 11;
                                i3 = i18 - i43;
                                String strA0J102 = AbstractC76803hP.A0J(cArr, i43, i3);
                                Bundle bundle112 = null;
                                length4 = 0;
                                int i442 = 0;
                                boolean z102 = false;
                                while (true) {
                                    if (length4 >= i3) {
                                    }
                                }
                            }
                        }
                        str3 = "access_scope";
                        str4 = str15;
                    } else if (1 < i18) {
                        char c18 = cArr[1];
                        if (c18 != 'u') {
                            if (c18 == 'v' && C83593uQ.A08("atar", cArr, 2)) {
                                if (6 < i18) {
                                    int i46 = 7;
                                    char c19 = cArr[6];
                                    if (c19 != '/') {
                                        if (c19 == '?') {
                                            i2 = i18 - i46;
                                            String strA0J11 = AbstractC76803hP.A0J(cArr, i46, i2);
                                            Bundle bundle12 = null;
                                            length3 = 0;
                                            int i47 = 0;
                                            boolean z11 = false;
                                            while (true) {
                                                if (length3 >= i2) {
                                                    int iA0110 = A01(strA0J11, length3);
                                                    if (iA0110 >= 0) {
                                                        String strSubstring22 = strA0J11.substring(length3, iA0110);
                                                        int iA0010 = A00(strA0J11, iA0110);
                                                        int i48 = iA0110 + 1;
                                                        if (iA0010 > 0) {
                                                            strSubstring2 = strA0J11.substring(i48, iA0010);
                                                            length3 = iA0010 + 1;
                                                        } else {
                                                            strSubstring2 = strA0J11.substring(i48);
                                                            length3 = strA0J11.length();
                                                        }
                                                        String str20 = "surface";
                                                        switch (strSubstring22.hashCode()) {
                                                            case -1853231955:
                                                                if (strSubstring22.equals("surface")) {
                                                                    i47 |= 1024;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    bundleA0E.putString(str20, strSubstring2);
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                    if (bundleA02 != null) {
                                                                        bundle12 = bundleA02;
                                                                    } else {
                                                                        z11 = true;
                                                                    }
                                                                }
                                                            case -1613093687:
                                                                if (strSubstring22.equals("on_launch_navigation_data")) {
                                                                    i47 |= 32;
                                                                    if (bundleA0E == null) {
                                                                        bundleA0E = new Bundle(2);
                                                                    }
                                                                    bundleA0E.putString("on_launch_navigation_data", strSubstring2);
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            case -1429847026:
                                                                if (strSubstring22.equals("destination")) {
                                                                    i47 |= 1;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    str20 = "destination";
                                                                    bundleA0E.putString(str20, strSubstring2);
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            case -84625186:
                                                                if (strSubstring22.equals("source_type")) {
                                                                    i47 |= 512;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    str20 = "source_type";
                                                                    bundleA0E.putString(str20, strSubstring2);
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            case 109457:
                                                                if (strSubstring22.equals("nux")) {
                                                                    Boolean boolA036 = C83593uQ.A03(strSubstring2);
                                                                    if (boolA036 == null) {
                                                                        break;
                                                                    } else {
                                                                        i47 |= 8;
                                                                        bundleA0E = A0E(bundleA0E);
                                                                        A0K(bundleA0E, boolA036, "nux");
                                                                    }
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            case 211193821:
                                                                if (strSubstring22.equals("on_launch_navigate_to")) {
                                                                    i47 |= 16;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    str20 = "on_launch_navigate_to";
                                                                    bundleA0E.putString(str20, strSubstring2);
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            case 554362209:
                                                                if (strSubstring22.equals("target_user_id")) {
                                                                    i47 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    str20 = "target_user_id";
                                                                    bundleA0E.putString(str20, strSubstring2);
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            case 701088376:
                                                                if (strSubstring22.equals("post_save_share_option")) {
                                                                    i47 |= 64;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    str20 = "post_save_share_option";
                                                                    bundleA0E.putString(str20, strSubstring2);
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            case 911550545:
                                                                if (strSubstring22.equals("post_save_wait_time_millis")) {
                                                                    Long lA043 = C83593uQ.A04(strSubstring2);
                                                                    if (lA043 == null) {
                                                                        break;
                                                                    } else {
                                                                        i47 |= 128;
                                                                        bundleA0E = A0E(bundleA0E);
                                                                        bundleA0E.putLong("post_save_wait_time_millis", lA043.longValue());
                                                                    }
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            case 951230092:
                                                                if (strSubstring22.equals("redirect_url")) {
                                                                    i47 |= 256;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    str20 = "redirect_url";
                                                                    bundleA0E.putString(str20, strSubstring2);
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            case 1225089881:
                                                                if (strSubstring22.equals("mechanism")) {
                                                                    i47 |= 4;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    str20 = "mechanism";
                                                                    bundleA0E.putString(str20, strSubstring2);
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            case 1664719745:
                                                                if (strSubstring22.equals("initial_category_id")) {
                                                                    i47 |= 2;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    str20 = "initial_category_id";
                                                                    bundleA0E.putString(str20, strSubstring2);
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            default:
                                                                bundleA02 = C83593uQ.A02(strSubstring22, strSubstring2, bundle12);
                                                                if (bundleA02 != null) {
                                                                }
                                                                break;
                                                        }
                                                    }
                                                } else if (A0L(i47, 0, 4095, z11) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.fbavatar.FbAvatarEditorActivity", str)) != null) {
                                                    A0H(intentA00, "fb://avatar?surface={?surface}&mechanism={?mechanism}&nux={?!nux}&source_type={?source_type}&destination={?destination}&post_save_share_option={?post_save_share_option}&post_save_wait_time_millis={?#post_save_wait_time_millis}&initial_category_id={?initial_category_id}&redirect_url={?redirect_url}&on_launch_navigate_to={?on_launch_navigate_to}&on_launch_navigation_data={?on_launch_navigation_data}&target_user_id={?target_user_id}");
                                                }
                                            }
                                        }
                                    } else if (7 < i18 && cArr[7] == '?') {
                                        i46 = 8;
                                        i2 = i18 - i46;
                                        String strA0J112 = AbstractC76803hP.A0J(cArr, i46, i2);
                                        Bundle bundle122 = null;
                                        length3 = 0;
                                        int i472 = 0;
                                        boolean z112 = false;
                                        while (true) {
                                            if (length3 >= i2) {
                                            }
                                        }
                                    }
                                } else {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.fbavatar.FbAvatarEditorActivity", str);
                                    if (intentA00 != null) {
                                        intentA00.putExtra("matched_pattern", "fb://avatar");
                                        str15 = "ALL_FAMILY";
                                        str3 = "access_scope";
                                        str4 = str15;
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("toflex_info_screen", cArr, 2)) {
                            if (20 < i18) {
                                int i49 = 21;
                                char c20 = cArr[20];
                                if (c20 != '/') {
                                    if (c20 == '?') {
                                        i = i18 - i49;
                                        String strA0J12 = AbstractC76803hP.A0J(cArr, i49, i);
                                        Bundle bundle13 = null;
                                        length2 = 0;
                                        int i50 = 0;
                                        boolean z12 = false;
                                        while (true) {
                                            if (length2 < i) {
                                                int iA0111 = A01(strA0J12, length2);
                                                if (iA0111 < 0) {
                                                    break;
                                                }
                                                String strSubstring23 = strA0J12.substring(length2, iA0111);
                                                int iA0011 = A00(strA0J12, iA0111);
                                                int i51 = iA0111 + 1;
                                                if (iA0011 > 0) {
                                                    strSubstring = strA0J12.substring(i51, iA0011);
                                                    length2 = iA0011 + 1;
                                                } else {
                                                    strSubstring = strA0J12.substring(i51);
                                                    length2 = strA0J12.length();
                                                }
                                                if (strSubstring23.equals("location")) {
                                                    i50 = 1;
                                                    bundleA0E = A0E(bundleA0E);
                                                    bundleA0E.putString("location", strSubstring);
                                                } else {
                                                    Bundle bundleA0211 = C83593uQ.A02(strSubstring23, strSubstring, bundle13);
                                                    if (bundleA0211 != null) {
                                                        bundle13 = bundleA0211;
                                                    } else {
                                                        z12 = true;
                                                    }
                                                }
                                            } else if (A0L(i50, 0, 1, z12) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.zero.zerobalance.ui.AutoflexSettingsActivity", str)) != null) {
                                                str2 = "fb://autoflex_info_screen/?location={?location}";
                                            }
                                        }
                                    }
                                } else if (21 < i18 && cArr[21] == '?') {
                                    i49 = 22;
                                    i = i18 - i49;
                                    String strA0J122 = AbstractC76803hP.A0J(cArr, i49, i);
                                    Bundle bundle132 = null;
                                    length2 = 0;
                                    int i502 = 0;
                                    boolean z122 = false;
                                    while (true) {
                                        if (length2 < i) {
                                        }
                                    }
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.zero.zerobalance.ui.AutoflexSettingsActivity", str);
                                if (intentA00 != null) {
                                    str2 = "fb://autoflex_info_screen";
                                    intentA00.putExtra("matched_pattern", str2);
                                    str3 = "access_scope";
                                    str4 = str14;
                                }
                            }
                        }
                    }
                    intentA00.putExtra(str3, str4);
                    intentA00.putExtra("enforce_scope", true);
                    intentA00.putExtra("access_domains", "[]");
                    A0F(intentA00);
                    return intentA00;
                }
                return A05(context, c4uo, str, strSubstring12, cArr, i18);
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1710:0x0d6c, code lost:
    
        r11.putExtra("matched_pattern", r0);
        r11.putExtra("access_scope", "SAME_APP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1783:0x0ed4, code lost:
    
        r11.putExtra("enforce_scope", true);
        r11.putExtra("access_domains", "[]");
        r1 = 1166;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:1027:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:1029:0x0033 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1030:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:1035:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:1048:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:1468:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:1684:0x0ccb  */
    /* JADX WARN: Removed duplicated region for block: B:1762:0x0e53  */
    /* JADX WARN: Removed duplicated region for block: B:2005:0x08c6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2016:0x0d55 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2018:0x0d02 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2019:0x0cff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2033:0x0eb3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A03(Context context, C4UO c4uo, String str, String str2, char[] cArr, char c, int i) {
        Intent intentA00;
        String str3;
        String str4;
        String strA00;
        int i2;
        int length;
        Intent intentA002;
        String strSubstring;
        int i3;
        int length2;
        int i4;
        String str5;
        String strSubstring2;
        Bundle bundleA02;
        int i5;
        int length3;
        String strSubstring3;
        int i6;
        String str6;
        String str7;
        String str8;
        Bundle bundle;
        int[] iArrA09;
        String str9 = "SAME_KEY";
        String str10 = "SAME_APP";
        boolean z = false;
        switch (c) {
            case 'm':
                if (1 >= i) {
                    switch (str2.hashCode()) {
                        case -803040374:
                            if (str2.equals("fb-avatar") && C83593uQ.A08("fb_avatar_editor", cArr, 0)) {
                                return A0A(context, c4uo, str, cArr, i);
                            }
                            return null;
                        case 95945896:
                            if (!str2.equals("dummy") || !C83593uQ.A08("pattern", cArr, 0)) {
                                return null;
                            }
                            str10 = "PUBLIC";
                            str7 = "dummy://dummy://pattern";
                            if (7 < i) {
                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.crudolib.urimap.runtime.DummyComponentMapActivity", str, cArr, 7);
                                if (intentA00 == null) {
                                    return null;
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.crudolib.urimap.runtime.DummyComponentMapActivity", str);
                                if (intentA00 == null) {
                                    return intentA00;
                                }
                            }
                            break;
                        case 951530617:
                            if (str2.equals("content") && C83593uQ.A08("com.android.contacts/data/", cArr, 0)) {
                                return A0B(context, c4uo, str, cArr, i);
                            }
                            return null;
                        default:
                            return null;
                    }
                    intentA00.putExtra("matched_pattern", str7);
                    intentA00.putExtra("access_scope", str10);
                    intentA00.putExtra("enforce_scope", true);
                    intentA00.putExtra("access_domains", "[]");
                    i6 = 248;
                } else {
                    char c2 = cArr[1];
                    if (c2 == 'a') {
                        if (2 < i) {
                            char c3 = cArr[2];
                            if (c3 != 'n') {
                                if (c3 == 'r' && C83593uQ.A08("keting_message_push_reminder", cArr, 3)) {
                                    if (31 < i) {
                                        Intent intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.marketingmessages.intent.MarketingMessagePushReminderDeepLinkHandler", str, cArr, 31);
                                        if (intentA01 != null) {
                                            intentA01.putExtra("matched_pattern", "fb-messenger-secure://marketing_message_push_reminder");
                                            intentA01.putExtra("access_scope", "PUBLIC");
                                            intentA01.putExtra("enforce_scope", true);
                                            intentA01.putExtra("access_domains", "[]");
                                            A0G(intentA01);
                                            return intentA01;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.marketingmessages.intent.MarketingMessagePushReminderDeepLinkHandler", str);
                                        if (intentA00 != null) {
                                            str6 = "fb-messenger-secure://marketing_message_push_reminder";
                                            intentA00.putExtra("matched_pattern", str6);
                                            str9 = "PUBLIC";
                                            intentA00.putExtra("access_scope", str9);
                                            intentA00.putExtra("enforce_scope", true);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("age_qa_private_reply", cArr, 3)) {
                                if (23 < i) {
                                    Intent intentA012 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.commerce.qa.manageprivatereply.intent.QAManagePrivateReplyIntentHandler", str, cArr, 23);
                                    if (intentA012 != null) {
                                        intentA012.putExtra("matched_pattern", "fb-messenger-secure://manage_qa_private_reply");
                                        intentA012.putExtra("access_scope", "SAME_KEY");
                                        intentA012.putExtra("enforce_scope", true);
                                        intentA012.putExtra("access_domains", "[]");
                                        A0G(intentA012);
                                        return intentA012;
                                    }
                                } else {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.commerce.qa.manageprivatereply.intent.QAManagePrivateReplyIntentHandler", str);
                                    if (intentA00 != null) {
                                        str4 = "fb-messenger-secure://manage_qa_private_reply";
                                        intentA00.putExtra("matched_pattern", str4);
                                        intentA00.putExtra("access_scope", str9);
                                        intentA00.putExtra("enforce_scope", true);
                                        intentA00.putExtra("access_domains", "[]");
                                        i6 = 1166;
                                    }
                                }
                            }
                        }
                        switch (str2.hashCode()) {
                            case -803040374:
                                break;
                            case 95945896:
                                break;
                            case 951530617:
                                break;
                        }
                        intentA00.putExtra("matched_pattern", str7);
                        intentA00.putExtra("access_scope", str10);
                        intentA00.putExtra("enforce_scope", true);
                        intentA00.putExtra("access_domains", "[]");
                        i6 = 248;
                    } else if (c2 == 'e') {
                        if (2 < i) {
                            char c4 = cArr[2];
                            if (c4 != 'm') {
                                if (c4 == 's' && 3 < i && cArr[3] == 's' && 4 < i) {
                                    char c5 = cArr[4];
                                    if (c5 != 'a') {
                                        if (c5 == 'e' && C83593uQ.A08("nger_kids", cArr, 5)) {
                                            if (14 < i) {
                                                Intent intentA013 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.invites.messengerkids.MessengerKidsIntentHandler", str, cArr, 14);
                                                if (intentA013 != null) {
                                                    intentA013.putExtra("matched_pattern", "fb-messenger-secure://messenger_kids");
                                                    intentA013.putExtra("access_scope", "SAME_KEY");
                                                    intentA013.putExtra("enforce_scope", true);
                                                    intentA013.putExtra("access_domains", "[]");
                                                    A0G(intentA013);
                                                    return intentA013;
                                                }
                                            } else {
                                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.invites.messengerkids.MessengerKidsIntentHandler", str);
                                                if (intentA00 != null) {
                                                    str4 = "fb-messenger-secure://messenger_kids";
                                                    intentA00.putExtra("matched_pattern", str4);
                                                    intentA00.putExtra("access_scope", str9);
                                                    intentA00.putExtra("enforce_scope", true);
                                                    intentA00.putExtra("access_domains", "[]");
                                                    i6 = 1166;
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("ge", cArr, 5) && 7 < i) {
                                        char c6 = cArr[7];
                                        if (c6 != 'r') {
                                            if (c6 == 's' && C83593uQ.A08("earch", cArr, 8)) {
                                                if (13 < i) {
                                                    Intent intentA014 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.search.messages.MessageSearchIntentHandler", str, cArr, 13);
                                                    if (intentA014 != null) {
                                                        intentA014.putExtra("matched_pattern", "fb-messenger-secure://messagesearch");
                                                        intentA014.putExtra("access_scope", "SAME_APP");
                                                        intentA014.putExtra("enforce_scope", true);
                                                        intentA014.putExtra("access_domains", "[]");
                                                        A0G(intentA014);
                                                        return intentA014;
                                                    }
                                                } else {
                                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.search.messages.MessageSearchIntentHandler", str);
                                                    if (intentA00 != null) {
                                                        strA00 = "fb-messenger-secure://messagesearch";
                                                        intentA00.putExtra("matched_pattern", strA00);
                                                        intentA00.putExtra("access_scope", str10);
                                                        intentA00.putExtra("enforce_scope", true);
                                                        intentA00.putExtra("access_domains", "[]");
                                                        i6 = 1166;
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("equests", cArr, 8)) {
                                            if (15 < i) {
                                                Intent intentA015 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsIntentHandler", str, cArr, 15);
                                                if (intentA015 != null) {
                                                    intentA015.putExtra("matched_pattern", "fb-messenger-secure://messagerequests");
                                                    intentA015.putExtra("access_scope", "PUBLIC");
                                                    intentA015.putExtra("enforce_scope", true);
                                                    intentA015.putExtra("access_domains", "[]");
                                                    A0G(intentA015);
                                                    return intentA015;
                                                }
                                            } else {
                                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsIntentHandler", str);
                                                if (intentA00 != null) {
                                                    str6 = "fb-messenger-secure://messagerequests";
                                                    intentA00.putExtra("matched_pattern", str6);
                                                    str9 = "PUBLIC";
                                                    intentA00.putExtra("access_scope", str9);
                                                    intentA00.putExtra("enforce_scope", true);
                                                    intentA00.putExtra("access_domains", "[]");
                                                    i6 = 1166;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (3 < i) {
                                char c7 = cArr[3];
                                if (c7 != 'b') {
                                    if (c7 == 'u' && C83593uQ.A08("_onboarding", cArr, 4)) {
                                        if (15 < i) {
                                            Intent intentA016 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.aibot.memu.intent.MemuOnboardingIntentHandler", str, cArr, 15);
                                            if (intentA016 != null) {
                                                intentA016.putExtra("matched_pattern", "fb-messenger-secure://memu_onboarding");
                                                intentA016.putExtra("access_scope", "SAME_APP");
                                                intentA016.putExtra("enforce_scope", true);
                                                intentA016.putExtra("access_domains", "[]");
                                                A0G(intentA016);
                                                return intentA016;
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.aibot.memu.intent.MemuOnboardingIntentHandler", str);
                                            if (intentA00 != null) {
                                                strA00 = "fb-messenger-secure://memu_onboarding";
                                                intentA00.putExtra("matched_pattern", strA00);
                                                intentA00.putExtra("access_scope", str10);
                                                intentA00.putExtra("enforce_scope", true);
                                                intentA00.putExtra("access_domains", "[]");
                                                i6 = 1166;
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("er_chat_suggestion", cArr, 4)) {
                                    if (22 < i) {
                                        Intent intentA017 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.intent.CommunitySuggestChatIntentHandler", str, cArr, 22);
                                        if (intentA017 != null) {
                                            intentA017.putExtra("matched_pattern", "fb-messenger-secure://member_chat_suggestion");
                                            intentA017.putExtra("access_scope", "SAME_KEY");
                                            intentA017.putExtra("enforce_scope", true);
                                            intentA017.putExtra("access_domains", "[]");
                                            A0G(intentA017);
                                            return intentA017;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.intent.CommunitySuggestChatIntentHandler", str);
                                        if (intentA00 != null) {
                                            str4 = "fb-messenger-secure://member_chat_suggestion";
                                            intentA00.putExtra("matched_pattern", str4);
                                            intentA00.putExtra("access_scope", str9);
                                            intentA00.putExtra("enforce_scope", true);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            }
                        }
                        switch (str2.hashCode()) {
                            case -803040374:
                                break;
                            case 95945896:
                                break;
                            case 951530617:
                                break;
                        }
                        intentA00.putExtra("matched_pattern", str7);
                        intentA00.putExtra("access_scope", str10);
                        intentA00.putExtra("enforce_scope", true);
                        intentA00.putExtra("access_domains", "[]");
                        i6 = 248;
                    } else if (c2 == 'o') {
                        if (2 < i) {
                            char c8 = cArr[2];
                            if (c8 != 'n') {
                                if (c8 == 'r' && C83593uQ.A08("e_options_in_small_group_request", cArr, 3)) {
                                    if (35 < i) {
                                        Intent intentA018 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.friending.intent.MoreOptionsInSmallGroupRequestIntentHandler", str, cArr, 35);
                                        if (intentA018 != null) {
                                            intentA018.putExtra("matched_pattern", "fb-messenger-secure://more_options_in_small_group_request");
                                            intentA018.putExtra("access_scope", "SAME_KEY");
                                            intentA018.putExtra("enforce_scope", true);
                                            intentA018.putExtra("access_domains", "[]");
                                            A0G(intentA018);
                                            return intentA018;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.friending.intent.MoreOptionsInSmallGroupRequestIntentHandler", str);
                                        if (intentA00 != null) {
                                            str4 = "fb-messenger-secure://more_options_in_small_group_request";
                                            intentA00.putExtra("matched_pattern", str4);
                                            intentA00.putExtra("access_scope", str9);
                                            intentA00.putExtra("enforce_scope", true);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("tage", cArr, 3) && 7 < i) {
                                char c9 = cArr[7];
                                if (c9 != '_') {
                                    if (c9 == 'a' && C83593uQ.A08("udiencepicker", cArr, 8)) {
                                        if (21 < i) {
                                            Intent intentA019 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.montage.audience.picker.MontageAudiencePickerIntentHandler", str, cArr, 21);
                                            if (intentA019 != null) {
                                                intentA019.putExtra("matched_pattern", "fb-messenger-secure://montageaudiencepicker");
                                                intentA019.putExtra("access_scope", "SAME_KEY");
                                                intentA019.putExtra("enforce_scope", true);
                                                intentA019.putExtra("access_domains", "[]");
                                                A0G(intentA019);
                                                return intentA019;
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.montage.audience.picker.MontageAudiencePickerIntentHandler", str);
                                            if (intentA00 != null) {
                                                str4 = "fb-messenger-secure://montageaudiencepicker";
                                                intentA00.putExtra("matched_pattern", str4);
                                                intentA00.putExtra("access_scope", str9);
                                                intentA00.putExtra("enforce_scope", true);
                                                intentA00.putExtra("access_domains", "[]");
                                                i6 = 1166;
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("mediapicker", cArr, 8)) {
                                    if (19 < i) {
                                        Intent intentA0110 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.montage.composer.MontageMediaPickerIntentHandler", str, cArr, 19);
                                        if (intentA0110 != null) {
                                            intentA0110.putExtra("matched_pattern", "fb-messenger-secure://montage_mediapicker");
                                            intentA0110.putExtra("access_scope", "SAME_APP");
                                            intentA0110.putExtra("enforce_scope", true);
                                            intentA0110.putExtra("access_domains", "[]");
                                            A0G(intentA0110);
                                            return intentA0110;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.montage.composer.MontageMediaPickerIntentHandler", str);
                                        if (intentA00 != null) {
                                            strA00 = "fb-messenger-secure://montage_mediapicker";
                                            intentA00.putExtra("matched_pattern", strA00);
                                            intentA00.putExtra("access_scope", str10);
                                            intentA00.putExtra("enforce_scope", true);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            }
                        }
                        switch (str2.hashCode()) {
                            case -803040374:
                                break;
                            case 95945896:
                                break;
                            case 951530617:
                                break;
                        }
                        intentA00.putExtra("matched_pattern", str7);
                        intentA00.putExtra("access_scope", str10);
                        intentA00.putExtra("enforce_scope", true);
                        intentA00.putExtra("access_domains", "[]");
                        i6 = 248;
                    } else if (c2 == 's' && 2 < i) {
                        char c10 = cArr[2];
                        if (c10 != 'g') {
                            if (c10 == 'p' && C83593uQ.A08("lit_", cArr, 3) && 7 < i) {
                                char c11 = cArr[7];
                                if (c11 != 'c') {
                                    if (c11 == 's' && C83593uQ.A08("ecure_web_view_creation", cArr, 8)) {
                                        if (31 < i) {
                                            Intent intentA0111 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.dma.intenthandler.MsplitSecureWebviewLauncher", str, cArr, 31);
                                            if (intentA0111 != null) {
                                                intentA0111.putExtra("matched_pattern", "fb-messenger-secure://msplit_secure_web_view_creation");
                                                intentA0111.putExtra("access_scope", "SAME_APP");
                                                intentA0111.putExtra("enforce_scope", true);
                                                intentA0111.putExtra("access_domains", "[]");
                                                A0G(intentA0111);
                                                return intentA0111;
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.dma.intenthandler.MsplitSecureWebviewLauncher", str);
                                            if (intentA00 != null) {
                                                strA00 = "fb-messenger-secure://msplit_secure_web_view_creation";
                                                intentA00.putExtra("matched_pattern", strA00);
                                                intentA00.putExtra("access_scope", str10);
                                                intentA00.putExtra("enforce_scope", true);
                                                intentA00.putExtra("access_domains", "[]");
                                                i6 = 1166;
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("ontacts_import", cArr, 8)) {
                                    if (22 < i) {
                                        Intent intentA0112 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.dma.intenthandler.MsplitContactImportDeeplinkHandler", str, cArr, 22);
                                        if (intentA0112 != null) {
                                            intentA0112.putExtra("matched_pattern", "fb-messenger-secure://msplit_contacts_import");
                                            intentA0112.putExtra("access_scope", "SAME_APP");
                                            intentA0112.putExtra("enforce_scope", true);
                                            intentA0112.putExtra("access_domains", "[]");
                                            A0G(intentA0112);
                                            return intentA0112;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.dma.intenthandler.MsplitContactImportDeeplinkHandler", str);
                                        if (intentA00 != null) {
                                            strA00 = "fb-messenger-secure://msplit_contacts_import";
                                            intentA00.putExtra("matched_pattern", strA00);
                                            intentA00.putExtra("access_scope", str10);
                                            intentA00.putExtra("enforce_scope", true);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            }
                        } else if (3 < i && cArr[3] == '_' && 4 < i) {
                            char c12 = cArr[4];
                            if (c12 != 'b') {
                                if (c12 == 'c' && C83593uQ.A08("ds_native_open_example", cArr, 5)) {
                                    if (27 >= i) {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.bloks.messenger.bloksembedded.nativeprops.MsgCdsNativeOpenSheetExample", str);
                                        if (intentA00 != null) {
                                            str8 = "fb-messenger-secure://msg_cds_native_open_example";
                                            intentA00.putExtra("matched_pattern", str8);
                                            str10 = "PUBLIC";
                                            intentA00.putExtra("access_scope", str10);
                                            intentA00.putExtra("enforce_scope", true);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 248;
                                        }
                                    } else if (cArr[27] == '/' && ((28 >= i || cArr[28] != '?') && (iArrA09 = C83593uQ.A09((bundle = new Bundle(2)), "sheet_type", cArr, 28)) != null)) {
                                        int i7 = iArrA09[0];
                                        int i8 = iArrA09[1];
                                        if (i8 < 1 || i8 > 3) {
                                            throw C18O.A0V("Unexpected templateType: ", i8);
                                        }
                                        bundle.putString("sheet_type", AbstractC76803hP.A0J(cArr, 28, i7 - 28));
                                        if (i <= i7 && (intentA002 = C83593uQ.A00(context, bundle, c4uo, "com.facebook.bloks.messenger.bloksembedded.nativeprops.MsgCdsNativeOpenSheetExample", str)) != null) {
                                            intentA002.putExtra("matched_pattern", "fb-messenger-secure://msg_cds_native_open_example/{sheet_type}");
                                            intentA002.putExtra("access_scope", "PUBLIC");
                                            intentA002.putExtra("enforce_scope", true);
                                            intentA002.putExtra("access_domains", "[]");
                                            int i9 = 248;
                                            intentA002.putExtra("fragment_type", i9);
                                            intentA002.putExtra("access_fbpermissions", "[]");
                                            intentA002.putExtra("app_set", "[]");
                                            return intentA002;
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("loks_native_embedded_", cArr, 5) && 26 < i) {
                                char c13 = cArr[26];
                                if (c13 != 'p') {
                                    if (c13 == 's' && C83593uQ.A08("creen_example", cArr, 27)) {
                                        if (40 < i) {
                                            Intent intentA0113 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.bloks.messenger.bloksembedded.nativeprops.MsgBloksNativeEmbeddedScreenActivity", str, cArr, 40);
                                            if (intentA0113 != null) {
                                                intentA0113.putExtra("matched_pattern", "fb-messenger-secure://msg_bloks_native_embedded_screen_example");
                                                intentA0113.putExtra("access_scope", "PUBLIC");
                                                intentA0113.putExtra("enforce_scope", true);
                                                intentA0113.putExtra("access_domains", "[]");
                                                A0F(intentA0113);
                                                return intentA0113;
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.bloks.messenger.bloksembedded.nativeprops.MsgBloksNativeEmbeddedScreenActivity", str);
                                            if (intentA00 != null) {
                                                str8 = "fb-messenger-secure://msg_bloks_native_embedded_screen_example";
                                                intentA00.putExtra("matched_pattern", str8);
                                                str10 = "PUBLIC";
                                                intentA00.putExtra("access_scope", str10);
                                                intentA00.putExtra("enforce_scope", true);
                                                intentA00.putExtra("access_domains", "[]");
                                                i6 = 248;
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("refetch_example", cArr, 27)) {
                                    if (42 < i) {
                                        Intent intentA0114 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.bloks.messenger.bloksembedded.prefetch.MsgBloksNativePrefetchActivity", str, cArr, 42);
                                        if (intentA0114 != null) {
                                            intentA0114.putExtra("matched_pattern", "fb-messenger-secure://msg_bloks_native_embedded_prefetch_example");
                                            intentA0114.putExtra("access_scope", "SAME_APP");
                                            intentA0114.putExtra("enforce_scope", true);
                                            intentA0114.putExtra("access_domains", "[]");
                                            A0F(intentA0114);
                                            return intentA0114;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.bloks.messenger.bloksembedded.prefetch.MsgBloksNativePrefetchActivity", str);
                                        if (intentA00 != null) {
                                            str7 = "fb-messenger-secure://msg_bloks_native_embedded_prefetch_example";
                                        }
                                        intentA00.putExtra("matched_pattern", str7);
                                        intentA00.putExtra("access_scope", str10);
                                        intentA00.putExtra("enforce_scope", true);
                                        intentA00.putExtra("access_domains", "[]");
                                        i6 = 248;
                                    }
                                }
                            }
                        }
                        switch (str2.hashCode()) {
                            case -803040374:
                                break;
                            case 95945896:
                                break;
                            case 951530617:
                                break;
                        }
                        intentA00.putExtra("matched_pattern", str7);
                        intentA00.putExtra("access_scope", str10);
                        intentA00.putExtra("enforce_scope", true);
                        intentA00.putExtra("access_domains", "[]");
                        i6 = 248;
                    }
                }
                intentA00.putExtra("fragment_type", i6);
                intentA00.putExtra("access_fbpermissions", "[]");
                intentA00.putExtra("app_set", "[]");
                return intentA00;
            case 'n':
                if (1 < i) {
                    char c14 = cArr[1];
                    if (c14 != 'i') {
                        if (c14 == 'o' && C83593uQ.A08("tif", cArr, 2) && 5 < i) {
                            char c15 = cArr[5];
                            if (c15 != '_') {
                                if (c15 == 'i' && C83593uQ.A08("cation_", cArr, 6) && 13 < i) {
                                    char c16 = cArr[13];
                                    if (c16 != 'p') {
                                        if (c16 == 't' && C83593uQ.A08("o_account_switch", cArr, 14)) {
                                            if (30 < i) {
                                                Intent intentA0115 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.nativepagereply.notification.notificationtoaccountswitch.handler.SilentAccountSwitchIntentHandler", str, cArr, 30);
                                                if (intentA0115 != null) {
                                                    intentA0115.putExtra("matched_pattern", "fb-messenger-secure://notification_to_account_switch");
                                                    intentA0115.putExtra("access_scope", "SAME_KEY");
                                                    intentA0115.putExtra("enforce_scope", false);
                                                    intentA0115.putExtra("access_domains", "[]");
                                                    A0G(intentA0115);
                                                    return intentA0115;
                                                }
                                            } else {
                                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.nativepagereply.notification.notificationtoaccountswitch.handler.SilentAccountSwitchIntentHandler", str);
                                                if (intentA00 != null) {
                                                    intentA00.putExtra("matched_pattern", "fb-messenger-secure://notification_to_account_switch");
                                                    intentA00.putExtra("access_scope", "SAME_KEY");
                                                    intentA00.putExtra("enforce_scope", false);
                                                    intentA00.putExtra("access_domains", "[]");
                                                    i6 = 1166;
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("ermission_setting", cArr, 14)) {
                                        if (31 < i) {
                                            Intent intentA0116 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.notify.permissions.deeplink.NotificationUnmuteIntentHandler", str, cArr, 31);
                                            if (intentA0116 != null) {
                                                intentA0116.putExtra("matched_pattern", "fb-messenger-secure://notification_permission_setting");
                                                intentA0116.putExtra("access_scope", "SAME_KEY");
                                                intentA0116.putExtra("enforce_scope", true);
                                                intentA0116.putExtra("access_domains", "[]");
                                                A0G(intentA0116);
                                                return intentA0116;
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.notify.permissions.deeplink.NotificationUnmuteIntentHandler", str);
                                            if (intentA00 != null) {
                                                str4 = "fb-messenger-secure://notification_permission_setting";
                                                intentA00.putExtra("matched_pattern", str4);
                                                intentA00.putExtra("access_scope", str9);
                                                intentA00.putExtra("enforce_scope", true);
                                                intentA00.putExtra("access_domains", "[]");
                                                i6 = 1166;
                                            }
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("sound_pref", cArr, 6)) {
                                if (16 < i) {
                                    Intent intentA0117 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.messengerprefs.NotificationSoundPreferenceIntentHandler", str, cArr, 16);
                                    if (intentA0117 != null) {
                                        intentA0117.putExtra("matched_pattern", "fb-messenger-secure://notif_sound_pref");
                                        intentA0117.putExtra("access_scope", "SAME_KEY");
                                        intentA0117.putExtra("enforce_scope", true);
                                        intentA0117.putExtra("access_domains", "[]");
                                        A0G(intentA0117);
                                        return intentA0117;
                                    }
                                } else {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.messengerprefs.NotificationSoundPreferenceIntentHandler", str);
                                    if (intentA00 != null) {
                                        str4 = "fb-messenger-secure://notif_sound_pref";
                                        intentA00.putExtra("matched_pattern", str4);
                                        intentA00.putExtra("access_scope", str9);
                                        intentA00.putExtra("enforce_scope", true);
                                        intentA00.putExtra("access_domains", "[]");
                                        i6 = 1166;
                                    }
                                }
                            }
                            intentA00.putExtra("fragment_type", i6);
                            intentA00.putExtra("access_fbpermissions", "[]");
                            intentA00.putExtra("app_set", "[]");
                            return intentA00;
                        }
                    } else if (C83593uQ.A08("do_enrollment_and_graduation_nux", cArr, 2)) {
                        if (34 < i) {
                            Intent intentA0118 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.wellbeing.nido.nux.deeplink.NidoEnrollmentAndGraduationNuxIntentHandler", str, cArr, 34);
                            if (intentA0118 != null) {
                                intentA0118.putExtra("matched_pattern", "fb-messenger-secure://nido_enrollment_and_graduation_nux");
                                intentA0118.putExtra("access_scope", "SAME_APP");
                                intentA0118.putExtra("enforce_scope", true);
                                intentA0118.putExtra("access_domains", "[]");
                                A0G(intentA0118);
                                return intentA0118;
                            }
                        } else {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.wellbeing.nido.nux.deeplink.NidoEnrollmentAndGraduationNuxIntentHandler", str);
                            if (intentA00 != null) {
                                strA00 = "fb-messenger-secure://nido_enrollment_and_graduation_nux";
                                intentA00.putExtra("matched_pattern", strA00);
                                intentA00.putExtra("access_scope", str10);
                                intentA00.putExtra("enforce_scope", true);
                                intentA00.putExtra("access_domains", "[]");
                                i6 = 1166;
                                intentA00.putExtra("fragment_type", i6);
                                intentA00.putExtra("access_fbpermissions", "[]");
                                intentA00.putExtra("app_set", "[]");
                                return intentA00;
                            }
                        }
                    }
                }
                switch (str2.hashCode()) {
                    case -803040374:
                        break;
                    case 95945896:
                        break;
                    case 951530617:
                        break;
                }
                intentA00.putExtra("matched_pattern", str7);
                intentA00.putExtra("access_scope", str10);
                intentA00.putExtra("enforce_scope", true);
                intentA00.putExtra("access_domains", "[]");
                i6 = 248;
                intentA00.putExtra("fragment_type", i6);
                intentA00.putExtra("access_fbpermissions", "[]");
                intentA00.putExtra("app_set", "[]");
                return intentA00;
            case 'o':
                str10 = "SAME_KEY";
                if (C83593uQ.A08("pen_", cArr, 1) && 5 < i) {
                    char c17 = cArr[5];
                    if (c17 != 'b') {
                        if (c17 == 'n' && C83593uQ.A08("otes_creation", cArr, 6)) {
                            if (19 < i) {
                                Intent intentA0119 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.presence.note.ui.creation.NotesCreationIntentHandler", str, cArr, 19);
                                if (intentA0119 != null) {
                                    intentA0119.putExtra("matched_pattern", "fb-messenger-secure://open_notes_creation");
                                    intentA0119.putExtra("access_scope", "SAME_KEY");
                                    intentA0119.putExtra("enforce_scope", true);
                                    intentA0119.putExtra("access_domains", "[]");
                                    A0G(intentA0119);
                                    return intentA0119;
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.presence.note.ui.creation.NotesCreationIntentHandler", str);
                                if (intentA00 != null) {
                                    strA00 = "fb-messenger-secure://open_notes_creation";
                                    intentA00.putExtra("matched_pattern", strA00);
                                    intentA00.putExtra("access_scope", str10);
                                    intentA00.putExtra("enforce_scope", true);
                                    intentA00.putExtra("access_domains", "[]");
                                    i6 = 1166;
                                }
                            }
                        }
                    } else if (C83593uQ.A08("c_poll_nux", cArr, 6)) {
                        if (16 < i) {
                            Intent intentA0120 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.publicchats.quickpromotion.pollsdiscoverability.PollsDiscoverabilityQPIntentHandler", str, cArr, 16);
                            if (intentA0120 != null) {
                                intentA0120.putExtra("matched_pattern", "fb-messenger-secure://open_bc_poll_nux");
                                intentA0120.putExtra("access_scope", "SAME_KEY");
                                intentA0120.putExtra("enforce_scope", true);
                                intentA0120.putExtra("access_domains", "[]");
                                A0G(intentA0120);
                                return intentA0120;
                            }
                        } else {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.publicchats.quickpromotion.pollsdiscoverability.PollsDiscoverabilityQPIntentHandler", str);
                            if (intentA00 != null) {
                                strA00 = "fb-messenger-secure://open_bc_poll_nux";
                                intentA00.putExtra("matched_pattern", strA00);
                                intentA00.putExtra("access_scope", str10);
                                intentA00.putExtra("enforce_scope", true);
                                intentA00.putExtra("access_domains", "[]");
                                i6 = 1166;
                            }
                        }
                    }
                    intentA00.putExtra("fragment_type", i6);
                    intentA00.putExtra("access_fbpermissions", "[]");
                    intentA00.putExtra("app_set", "[]");
                    return intentA00;
                }
                switch (str2.hashCode()) {
                    case -803040374:
                        break;
                    case 95945896:
                        break;
                    case 951530617:
                        break;
                }
                intentA00.putExtra("matched_pattern", str7);
                intentA00.putExtra("access_scope", str10);
                intentA00.putExtra("enforce_scope", true);
                intentA00.putExtra("access_domains", "[]");
                i6 = 248;
                intentA00.putExtra("fragment_type", i6);
                intentA00.putExtra("access_fbpermissions", "[]");
                intentA00.putExtra("app_set", "[]");
                return intentA00;
            case 'p':
                if (1 < i) {
                    char c18 = cArr[1];
                    if (c18 == 'a') {
                        str10 = "SAME_KEY";
                        if (C83593uQ.A08("ge_", cArr, 2) && 5 < i) {
                            char c19 = cArr[5];
                            if (c19 != 'n') {
                                if (c19 == 'r' && C83593uQ.A08("tc_notification_to_account_switch", cArr, 6)) {
                                    if (39 < i) {
                                        Intent intentA0121 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.business.bizrtc.handler.PageIncomingCallNotificationIntentHandler", str, cArr, 39);
                                        if (intentA0121 != null) {
                                            intentA0121.putExtra("matched_pattern", "fb-messenger-secure://page_rtc_notification_to_account_switch");
                                            intentA0121.putExtra("access_scope", "SAME_KEY");
                                            intentA0121.putExtra("enforce_scope", true);
                                            intentA0121.putExtra("access_domains", "[]");
                                            A0G(intentA0121);
                                            return intentA0121;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.bizrtc.handler.PageIncomingCallNotificationIntentHandler", str);
                                        if (intentA00 != null) {
                                            strA00 = "fb-messenger-secure://page_rtc_notification_to_account_switch";
                                            intentA00.putExtra("matched_pattern", strA00);
                                            intentA00.putExtra("access_scope", str10);
                                            intentA00.putExtra("enforce_scope", true);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("otification_direct_reply", cArr, 6)) {
                                if (30 < i) {
                                    Intent intentA0122 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.nativepagereply.notification.directreply.PageMessageNotificationDirectReplyIntentHandler", str, cArr, 30);
                                    if (intentA0122 != null) {
                                        intentA0122.putExtra("matched_pattern", "fb-messenger-secure://page_notification_direct_reply");
                                        intentA0122.putExtra("access_scope", "PUBLIC");
                                        intentA0122.putExtra("enforce_scope", true);
                                        intentA0122.putExtra("access_domains", "[]");
                                        A0G(intentA0122);
                                        return intentA0122;
                                    }
                                } else {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.nativepagereply.notification.directreply.PageMessageNotificationDirectReplyIntentHandler", str);
                                    if (intentA00 != null) {
                                        intentA00.putExtra("matched_pattern", "fb-messenger-secure://page_notification_direct_reply");
                                        str10 = "PUBLIC";
                                        intentA00.putExtra("access_scope", str10);
                                        intentA00.putExtra("enforce_scope", true);
                                        intentA00.putExtra("access_domains", "[]");
                                        i6 = 1166;
                                    }
                                }
                            }
                        }
                    } else if (c18 != 'e') {
                        if (c18 != 'r') {
                            if (c18 != 'u') {
                                if (c18 != 'h') {
                                    if (c18 == 'i' && 2 < i && cArr[2] == 'n' && 3 < i) {
                                        char c20 = cArr[3];
                                        if (c20 != '_') {
                                            if (c20 == 'n' && C83593uQ.A08("ed_messages_list", cArr, 4)) {
                                                if (20 < i) {
                                                    Intent intentA0123 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.intent.CommunityPinnedMessagesIntentHandler", str, cArr, 20);
                                                    if (intentA0123 != null) {
                                                        intentA0123.putExtra("matched_pattern", "fb-messenger-secure://pinned_messages_list");
                                                        intentA0123.putExtra("access_scope", "SAME_KEY");
                                                        intentA0123.putExtra("enforce_scope", true);
                                                        intentA0123.putExtra("access_domains", "[]");
                                                        A0G(intentA0123);
                                                        return intentA0123;
                                                    }
                                                } else {
                                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.intent.CommunityPinnedMessagesIntentHandler", str);
                                                    if (intentA00 != null) {
                                                        str4 = "fb-messenger-secure://pinned_messages_list";
                                                        intentA00.putExtra("matched_pattern", str4);
                                                        intentA00.putExtra("access_scope", str9);
                                                        intentA00.putExtra("enforce_scope", true);
                                                        intentA00.putExtra("access_domains", "[]");
                                                        i6 = 1166;
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("thread", cArr, 4) && 10 < i) {
                                            int i10 = 11;
                                            char c21 = cArr[10];
                                            if (c21 != '/') {
                                                if (c21 == '?') {
                                                    i5 = i - i10;
                                                    String strA0J = AbstractC76803hP.A0J(cArr, i10, i5);
                                                    length3 = 0;
                                                    Bundle bundleA0E = null;
                                                    Bundle bundle2 = null;
                                                    int i11 = 0;
                                                    boolean z2 = false;
                                                    while (true) {
                                                        if (length3 < i5) {
                                                            if (C83593uQ.A07(C0RG.A0C, i11, 1, 1, z2) && (intentA002 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.threadlist.pin.intent.PinThreadIntentHandler", str)) != null) {
                                                                str5 = "fb-messenger-secure://pin_thread/?thread_id={thread_id}";
                                                                break;
                                                            }
                                                        } else {
                                                            int iA01 = A01(strA0J, length3);
                                                            if (iA01 >= 0) {
                                                                String strSubstring4 = strA0J.substring(length3, iA01);
                                                                int iA00 = A00(strA0J, iA01);
                                                                int i12 = iA01 + 1;
                                                                if (iA00 > 0) {
                                                                    strSubstring3 = strA0J.substring(i12, iA00);
                                                                    length3 = iA00 + 1;
                                                                } else {
                                                                    strSubstring3 = strA0J.substring(i12);
                                                                    length3 = strA0J.length();
                                                                }
                                                                if (strSubstring4.equals("thread_id")) {
                                                                    i11 = 1;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    bundleA0E.putString("thread_id", strSubstring3);
                                                                } else {
                                                                    Bundle bundleA022 = C83593uQ.A02(strSubstring4, strSubstring3, bundle2);
                                                                    if (bundleA022 != null) {
                                                                        bundle2 = bundleA022;
                                                                    } else {
                                                                        z2 = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (c21 == '_' && C83593uQ.A08("nux", cArr, 11)) {
                                                    if (14 < i) {
                                                        Intent intentA0124 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threadlist.pin.nux.PinThreadNuxIntentHandler", str, cArr, 14);
                                                        if (intentA0124 != null) {
                                                            intentA0124.putExtra("matched_pattern", "fb-messenger-secure://pin_thread_nux");
                                                            intentA0124.putExtra("access_scope", "SAME_APP");
                                                            intentA0124.putExtra("enforce_scope", true);
                                                            intentA0124.putExtra("access_domains", "[]");
                                                            A0G(intentA0124);
                                                            return intentA0124;
                                                        }
                                                    } else {
                                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threadlist.pin.nux.PinThreadNuxIntentHandler", str);
                                                        if (intentA00 != null) {
                                                            strA00 = "fb-messenger-secure://pin_thread_nux";
                                                            intentA00.putExtra("matched_pattern", strA00);
                                                            intentA00.putExtra("access_scope", str10);
                                                            intentA00.putExtra("enforce_scope", true);
                                                            intentA00.putExtra("access_domains", "[]");
                                                            i6 = 1166;
                                                        }
                                                    }
                                                }
                                            } else if (11 < i && cArr[11] == '?') {
                                                i10 = 12;
                                                i5 = i - i10;
                                                String strA0J2 = AbstractC76803hP.A0J(cArr, i10, i5);
                                                length3 = 0;
                                                Bundle bundleA0E2 = null;
                                                Bundle bundle22 = null;
                                                int i112 = 0;
                                                boolean z22 = false;
                                                while (true) {
                                                    if (length3 < i5) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("one_number_confirmation", cArr, 2)) {
                                    if (25 < i) {
                                        Intent intentA0125 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.contactacquisition.PhoneNumberAcquisitionIntentHandler", str, cArr, 25);
                                        if (intentA0125 != null) {
                                            intentA0125.putExtra("matched_pattern", "fb-messenger-secure://phone_number_confirmation");
                                            intentA0125.putExtra("access_scope", "SAME_APP");
                                            intentA0125.putExtra("enforce_scope", true);
                                            intentA0125.putExtra("access_domains", "[]");
                                            A0G(intentA0125);
                                            return intentA0125;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.contactacquisition.PhoneNumberAcquisitionIntentHandler", str);
                                        if (intentA00 != null) {
                                            strA00 = "fb-messenger-secure://phone_number_confirmation";
                                            intentA00.putExtra("matched_pattern", strA00);
                                            intentA00.putExtra("access_scope", str10);
                                            intentA00.putExtra("enforce_scope", true);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("blic_identity_usernames_upsell_nux", cArr, 2)) {
                                if (36 < i) {
                                    Intent intentA0126 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.publicidentity.usernames.quickpromotion.intent.MessengerPublicIdentityUsernamesUpsellNuxIntentHandler", str, cArr, 36);
                                    if (intentA0126 != null) {
                                        intentA0126.putExtra("matched_pattern", "fb-messenger-secure://public_identity_usernames_upsell_nux");
                                        intentA0126.putExtra("access_scope", "SAME_APP");
                                        intentA0126.putExtra("enforce_scope", true);
                                        intentA0126.putExtra("access_domains", "[]");
                                        A0G(intentA0126);
                                        return intentA0126;
                                    }
                                } else {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.publicidentity.usernames.quickpromotion.intent.MessengerPublicIdentityUsernamesUpsellNuxIntentHandler", str);
                                    if (intentA00 != null) {
                                        strA00 = "fb-messenger-secure://public_identity_usernames_upsell_nux";
                                        intentA00.putExtra("matched_pattern", strA00);
                                        intentA00.putExtra("access_scope", str10);
                                        intentA00.putExtra("enforce_scope", true);
                                        intentA00.putExtra("access_domains", "[]");
                                        i6 = 1166;
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("iva", cArr, 2) && 5 < i) {
                            char c22 = cArr[5];
                            if (c22 != 'c') {
                                if (c22 == 't' && C83593uQ.A08("e_reply_tab", cArr, 6)) {
                                    if (17 < i) {
                                        Intent intentA0127 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.nativepagereply.privatereply.intent.PrivateReplyTabIntentHandler", str, cArr, 17);
                                        if (intentA0127 != null) {
                                            intentA0127.putExtra("matched_pattern", "fb-messenger-secure://private_reply_tab");
                                            intentA0127.putExtra("access_scope", "SAME_KEY");
                                            intentA0127.putExtra("enforce_scope", true);
                                            intentA0127.putExtra("access_domains", "[]");
                                            A0G(intentA0127);
                                            return intentA0127;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.nativepagereply.privatereply.intent.PrivateReplyTabIntentHandler", str);
                                        if (intentA00 != null) {
                                            str4 = "fb-messenger-secure://private_reply_tab";
                                            intentA00.putExtra("matched_pattern", str4);
                                            intentA00.putExtra("access_scope", str9);
                                            intentA00.putExtra("enforce_scope", true);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("y_checkup", cArr, 6)) {
                                if (15 < i) {
                                    Intent intentA0128 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.privacycheckup.plugins.deeplink.PrivacyCheckupIntentHandler", str, cArr, 15);
                                    if (intentA0128 != null) {
                                        intentA0128.putExtra("matched_pattern", "fb-messenger-secure://privacy_checkup");
                                        intentA0128.putExtra("access_scope", "SAME_APP");
                                        intentA0128.putExtra("enforce_scope", true);
                                        intentA0128.putExtra("access_domains", "[]");
                                        A0G(intentA0128);
                                        return intentA0128;
                                    }
                                } else {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.privacycheckup.plugins.deeplink.PrivacyCheckupIntentHandler", str);
                                    if (intentA00 != null) {
                                        strA00 = "fb-messenger-secure://privacy_checkup";
                                        intentA00.putExtra("matched_pattern", strA00);
                                        intentA00.putExtra("access_scope", str10);
                                        intentA00.putExtra("enforce_scope", true);
                                        intentA00.putExtra("access_domains", "[]");
                                        i6 = 1166;
                                    }
                                }
                            }
                        }
                    } else if (2 < i) {
                        char c23 = cArr[2];
                        if (c23 != 'n') {
                            if (c23 == 'r' && 3 < i) {
                                char c24 = cArr[3];
                                if (c24 == 'i') {
                                    str10 = "SAME_KEY";
                                    if (C83593uQ.A08("odic_deprecation_", cArr, 4) && 21 < i) {
                                        char c25 = cArr[21];
                                        if (c25 != 'h') {
                                            if (c25 == 's' && C83593uQ.A08("oft_block", cArr, 22)) {
                                                if (31 < i) {
                                                    Intent intentA0129 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.intentskt.PeriodicDeprecationSoftBlockIntentHandler", str, cArr, 31);
                                                    if (intentA0129 != null) {
                                                        intentA0129.putExtra("matched_pattern", "fb-messenger-secure://periodic_deprecation_soft_block");
                                                        intentA0129.putExtra("access_scope", "SAME_KEY");
                                                        intentA0129.putExtra("enforce_scope", true);
                                                        intentA0129.putExtra("access_domains", "[]");
                                                        A0G(intentA0129);
                                                        return intentA0129;
                                                    }
                                                } else {
                                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.PeriodicDeprecationSoftBlockIntentHandler", str);
                                                    if (intentA00 != null) {
                                                        strA00 = "fb-messenger-secure://periodic_deprecation_soft_block";
                                                        intentA00.putExtra("matched_pattern", strA00);
                                                        intentA00.putExtra("access_scope", str10);
                                                        intentA00.putExtra("enforce_scope", true);
                                                        intentA00.putExtra("access_domains", "[]");
                                                        i6 = 1166;
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("ard_block", cArr, 22)) {
                                            if (31 < i) {
                                                Intent intentA0130 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.intentskt.PeriodicDeprecationHardBlockIntentHandler", str, cArr, 31);
                                                if (intentA0130 != null) {
                                                    intentA0130.putExtra("matched_pattern", C18M.A00(412));
                                                    intentA0130.putExtra("access_scope", "SAME_KEY");
                                                    intentA0130.putExtra("enforce_scope", true);
                                                    intentA0130.putExtra("access_domains", "[]");
                                                    A0G(intentA0130);
                                                    return intentA0130;
                                                }
                                            } else {
                                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.PeriodicDeprecationHardBlockIntentHandler", str);
                                                if (intentA00 != null) {
                                                    strA00 = C18M.A00(412);
                                                    intentA00.putExtra("matched_pattern", strA00);
                                                    intentA00.putExtra("access_scope", str10);
                                                    intentA00.putExtra("enforce_scope", true);
                                                    intentA00.putExtra("access_domains", "[]");
                                                    i6 = 1166;
                                                }
                                            }
                                        }
                                    }
                                } else if (c24 == 's' && C83593uQ.A08("onalqr", cArr, 4)) {
                                    if (10 < i) {
                                        Intent intentA0131 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.qrcode.deeplink.QrCodeIntentHandler", str, cArr, 10);
                                        if (intentA0131 != null) {
                                            intentA0131.putExtra("matched_pattern", "fb-messenger-secure://personalqr");
                                            intentA0131.putExtra("access_scope", "SAME_KEY");
                                            intentA0131.putExtra("enforce_scope", true);
                                            intentA0131.putExtra("access_domains", "[]");
                                            A0G(intentA0131);
                                            return intentA0131;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.qrcode.deeplink.QrCodeIntentHandler", str);
                                        if (intentA00 != null) {
                                            str4 = "fb-messenger-secure://personalqr";
                                            intentA00.putExtra("matched_pattern", str4);
                                            intentA00.putExtra("access_scope", str9);
                                            intentA00.putExtra("enforce_scope", true);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("ding_group_general_room", cArr, 3)) {
                            if (26 < i) {
                                Intent intentA0132 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.PendingGeneralRoomThreadIntentHandler", str, cArr, 26);
                                if (intentA0132 != null) {
                                    intentA0132.putExtra("matched_pattern", "fb-messenger-secure://pending_group_general_room");
                                    intentA0132.putExtra("access_scope", "SAME_APP");
                                    intentA0132.putExtra("enforce_scope", true);
                                    intentA0132.putExtra("access_domains", "[]");
                                    A0G(intentA0132);
                                    return intentA0132;
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.PendingGeneralRoomThreadIntentHandler", str);
                                if (intentA00 != null) {
                                    strA00 = "fb-messenger-secure://pending_group_general_room";
                                    intentA00.putExtra("matched_pattern", strA00);
                                    intentA00.putExtra("access_scope", str10);
                                    intentA00.putExtra("enforce_scope", true);
                                    intentA00.putExtra("access_domains", "[]");
                                    i6 = 1166;
                                }
                            }
                        }
                    }
                    intentA00.putExtra("fragment_type", i6);
                    intentA00.putExtra("access_fbpermissions", "[]");
                    intentA00.putExtra("app_set", "[]");
                    return intentA00;
                }
                switch (str2.hashCode()) {
                    case -803040374:
                        break;
                    case 95945896:
                        break;
                    case 951530617:
                        break;
                }
                intentA00.putExtra("matched_pattern", str7);
                intentA00.putExtra("access_scope", str10);
                intentA00.putExtra("enforce_scope", true);
                intentA00.putExtra("access_domains", "[]");
                i6 = 248;
                intentA00.putExtra("fragment_type", i6);
                intentA00.putExtra("access_fbpermissions", "[]");
                intentA00.putExtra("app_set", "[]");
                return intentA00;
            case 'r':
                if (1 < i) {
                    char c26 = cArr[1];
                    if (c26 != 'e') {
                        if (c26 == 't' && 2 < i && cArr[2] == 'c' && 3 < i) {
                            char c27 = cArr[3];
                            if (c27 != '_') {
                                if (c27 == 'c' && C83593uQ.A08("all", cArr, 4)) {
                                    if (7 < i) {
                                        Intent intentA0133 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.rtc.intent.StartCallIntentHandler", str, cArr, 7);
                                        if (intentA0133 != null) {
                                            intentA0133.putExtra("matched_pattern", "fb-messenger-secure://rtccall");
                                            intentA0133.putExtra("access_scope", "SAME_KEY");
                                            intentA0133.putExtra("enforce_scope", true);
                                            intentA0133.putExtra("access_domains", "[]");
                                            A0G(intentA0133);
                                            return intentA0133;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.rtc.intent.StartCallIntentHandler", str);
                                        if (intentA00 != null) {
                                            str3 = "fb-messenger-secure://rtccall";
                                            intentA00.putExtra("matched_pattern", str3);
                                            intentA00.putExtra("access_scope", "SAME_KEY");
                                            z = true;
                                            intentA00.putExtra("enforce_scope", z);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            } else if (4 < i) {
                                char c28 = cArr[4];
                                if (c28 != 'c') {
                                    if (c28 == 'g' && C83593uQ.A08("roup_call", cArr, 5)) {
                                        if (14 < i) {
                                            Intent intentA0134 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.rtc.intent.StartGroupCallIntentHandler", str, cArr, 14);
                                            if (intentA0134 != null) {
                                                A0H(intentA0134, "fb-messenger-secure://rtc_group_call");
                                                intentA0134.putExtra("enforce_scope", true);
                                                intentA0134.putExtra("access_domains", "[]");
                                                A0G(intentA0134);
                                                return intentA0134;
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.rtc.intent.StartGroupCallIntentHandler", str);
                                            if (intentA00 != null) {
                                                A0H(intentA00, "fb-messenger-secure://rtc_group_call");
                                                z = true;
                                                intentA00.putExtra("enforce_scope", z);
                                                intentA00.putExtra("access_domains", "[]");
                                                i6 = 1166;
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("ustom_ringtone", cArr, 5) && 19 < i) {
                                    int i13 = 20;
                                    char c29 = cArr[19];
                                    if (c29 != '/') {
                                        if (c29 == '?') {
                                            i3 = i - i13;
                                            String strA0J3 = AbstractC76803hP.A0J(cArr, i13, i3);
                                            Bundle bundleA0E3 = null;
                                            Bundle bundle3 = null;
                                            length2 = 0;
                                            int i14 = 0;
                                            boolean z3 = false;
                                            while (true) {
                                                i4 = length2;
                                                if (i4 < i3) {
                                                    if (C83593uQ.A07(C0RG.A0C, i14, 7, 7, z3) && (intentA002 = C83593uQ.A00(context, bundleA0E3, c4uo, "com.facebook.rtc.intent.CustomRingtoneIntentHandler", str)) != null) {
                                                        str5 = "fb-messenger-secure://rtc_custom_ringtone?thread_id={thread_id}&thread_pk={thread_pk}&thread_type={thread_type}";
                                                        break;
                                                    }
                                                } else {
                                                    int iA012 = A01(strA0J3, i4);
                                                    if (iA012 >= 0) {
                                                        String strSubstring5 = strA0J3.substring(i4, iA012);
                                                        int iA002 = A00(strA0J3, iA012);
                                                        int i15 = iA012 + 1;
                                                        if (iA002 > 0) {
                                                            strSubstring2 = strA0J3.substring(i15, iA002);
                                                            length2 = iA002 + 1;
                                                        } else {
                                                            strSubstring2 = strA0J3.substring(i15);
                                                            length2 = strA0J3.length();
                                                        }
                                                        switch (strSubstring5.hashCode()) {
                                                            case -1562235024:
                                                                if (!strSubstring5.equals("thread_id")) {
                                                                    bundleA02 = C83593uQ.A02(strSubstring5, strSubstring2, bundle3);
                                                                    if (bundleA02 != null) {
                                                                        z3 = true;
                                                                        break;
                                                                    } else {
                                                                        bundle3 = bundleA02;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    i14 |= 1;
                                                                    bundleA0E3 = A0E(bundleA0E3);
                                                                    bundleA0E3.putString("thread_id", strSubstring2);
                                                                    break;
                                                                }
                                                            case -1562234800:
                                                                if (strSubstring5.equals("thread_pk")) {
                                                                    i14 |= 2;
                                                                    bundleA0E3 = A0E(bundleA0E3);
                                                                    bundleA0E3.putString("thread_pk", strSubstring2);
                                                                    break;
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring5, strSubstring2, bundle3);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            case 1931046991:
                                                                if (strSubstring5.equals("thread_type")) {
                                                                    i14 |= 4;
                                                                    bundleA0E3 = A0E(bundleA0E3);
                                                                    bundleA0E3.putString("thread_type", strSubstring2);
                                                                    break;
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring5, strSubstring2, bundle3);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                }
                                                                break;
                                                            default:
                                                                bundleA02 = C83593uQ.A02(strSubstring5, strSubstring2, bundle3);
                                                                if (bundleA02 != null) {
                                                                }
                                                                break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (20 < i && cArr[20] == '?') {
                                        i13 = 21;
                                        i3 = i - i13;
                                        String strA0J32 = AbstractC76803hP.A0J(cArr, i13, i3);
                                        Bundle bundleA0E32 = null;
                                        Bundle bundle32 = null;
                                        length2 = 0;
                                        int i142 = 0;
                                        boolean z32 = false;
                                        while (true) {
                                            i4 = length2;
                                            if (i4 < i3) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (C83593uQ.A08("share_hub", cArr, 2)) {
                        if (11 < i) {
                            Intent intentA0135 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.stickers.threadview.intent.MessengerReshareHubIntentHandler", str, cArr, 11);
                            if (intentA0135 != null) {
                                intentA0135.putExtra("matched_pattern", "fb-messenger-secure://reshare_hub");
                                intentA0135.putExtra("access_scope", "SAME_KEY");
                                intentA0135.putExtra("enforce_scope", true);
                                intentA0135.putExtra("access_domains", "[]");
                                A0G(intentA0135);
                                return intentA0135;
                            }
                        } else {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.stickers.threadview.intent.MessengerReshareHubIntentHandler", str);
                            if (intentA00 != null) {
                                str3 = "fb-messenger-secure://reshare_hub";
                                intentA00.putExtra("matched_pattern", str3);
                                intentA00.putExtra("access_scope", "SAME_KEY");
                                z = true;
                                intentA00.putExtra("enforce_scope", z);
                                intentA00.putExtra("access_domains", "[]");
                                i6 = 1166;
                            }
                        }
                    }
                    intentA00.putExtra("fragment_type", i6);
                    intentA00.putExtra("access_fbpermissions", "[]");
                    intentA00.putExtra("app_set", "[]");
                    return intentA00;
                }
                switch (str2.hashCode()) {
                    case -803040374:
                        break;
                    case 95945896:
                        break;
                    case 951530617:
                        break;
                }
                intentA00.putExtra("matched_pattern", str7);
                intentA00.putExtra("access_scope", str10);
                intentA00.putExtra("enforce_scope", true);
                intentA00.putExtra("access_domains", "[]");
                i6 = 248;
                intentA00.putExtra("fragment_type", i6);
                intentA00.putExtra("access_fbpermissions", "[]");
                intentA00.putExtra("app_set", "[]");
                return intentA00;
            case 's':
                if (1 < i) {
                    char c30 = cArr[1];
                    if (c30 != 'a') {
                        if (c30 != 'c') {
                            if (c30 != 'e') {
                                if (c30 == 't' && C83593uQ.A08("ickerstore", cArr, 2)) {
                                    if (12 < i) {
                                        Intent intentA0136 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.stickers.store.StickerStoreIntentHandler", str, cArr, 12);
                                        if (intentA0136 != null) {
                                            intentA0136.putExtra("matched_pattern", "fb-messenger-secure://stickerstore");
                                            intentA0136.putExtra("access_scope", "SAME_KEY");
                                            intentA0136.putExtra("enforce_scope", true);
                                            intentA0136.putExtra("access_domains", "[]");
                                            A0G(intentA0136);
                                            return intentA0136;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.stickers.store.StickerStoreIntentHandler", str);
                                        if (intentA00 != null) {
                                            str3 = "fb-messenger-secure://stickerstore";
                                            intentA00.putExtra("matched_pattern", str3);
                                            intentA00.putExtra("access_scope", "SAME_KEY");
                                            z = true;
                                            intentA00.putExtra("enforce_scope", z);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            } else if (2 < i) {
                                char c31 = cArr[2];
                                if (c31 != 'c') {
                                    if (c31 == 'n' && C83593uQ.A08("d_friend_request", cArr, 3)) {
                                        if (19 < i) {
                                            int i16 = 20;
                                            char c32 = cArr[19];
                                            if (c32 != '/') {
                                                if (c32 == '?') {
                                                    i2 = i - i16;
                                                    String strA0J4 = AbstractC76803hP.A0J(cArr, i16, i2);
                                                    length = 0;
                                                    Bundle bundleA0E4 = null;
                                                    Bundle bundle4 = null;
                                                    int i17 = 0;
                                                    boolean z4 = false;
                                                    while (true) {
                                                        if (length < i2) {
                                                            if (C83593uQ.A07(C0RG.A0C, i17, 3, 3, z4) && (intentA002 = C83593uQ.A00(context, bundleA0E4, c4uo, "com.facebook.messaging.friending.intent.SendFriendRequestIntentHandler", str)) != null) {
                                                                intentA002.putExtra("matched_pattern", "fb-messenger-secure://send_friend_request?target_user_id={target_user_id}&user_id={user_id}");
                                                                intentA002.putExtra("access_scope", "SAME_KEY");
                                                                break;
                                                            }
                                                        } else {
                                                            int iA013 = A01(strA0J4, length);
                                                            if (iA013 >= 0) {
                                                                String strSubstring6 = strA0J4.substring(length, iA013);
                                                                int iA003 = A00(strA0J4, iA013);
                                                                int i18 = iA013 + 1;
                                                                if (iA003 > 0) {
                                                                    strSubstring = strA0J4.substring(i18, iA003);
                                                                    length = iA003 + 1;
                                                                } else {
                                                                    strSubstring = strA0J4.substring(i18);
                                                                    length = strA0J4.length();
                                                                }
                                                                if (strSubstring6.equals("user_id")) {
                                                                    i17 |= 2;
                                                                    bundleA0E4 = A0E(bundleA0E4);
                                                                    bundleA0E4.putString("user_id", strSubstring);
                                                                } else if (strSubstring6.equals("target_user_id")) {
                                                                    i17 |= 1;
                                                                    bundleA0E4 = A0E(bundleA0E4);
                                                                    bundleA0E4.putString("target_user_id", strSubstring);
                                                                } else {
                                                                    Bundle bundleA023 = C83593uQ.A02(strSubstring6, strSubstring, bundle4);
                                                                    if (bundleA023 != null) {
                                                                        bundle4 = bundleA023;
                                                                    } else {
                                                                        z4 = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (20 < i && cArr[20] == '?') {
                                                i16 = 21;
                                                i2 = i - i16;
                                                String strA0J42 = AbstractC76803hP.A0J(cArr, i16, i2);
                                                length = 0;
                                                Bundle bundleA0E42 = null;
                                                Bundle bundle42 = null;
                                                int i172 = 0;
                                                boolean z42 = false;
                                                while (true) {
                                                    if (length < i2) {
                                                    }
                                                }
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.friending.intent.SendFriendRequestIntentHandler", str);
                                            if (intentA00 != null) {
                                                str3 = "fb-messenger-secure://send_friend_request";
                                                intentA00.putExtra("matched_pattern", str3);
                                                intentA00.putExtra("access_scope", "SAME_KEY");
                                                z = true;
                                                intentA00.putExtra("enforce_scope", z);
                                                intentA00.putExtra("access_domains", "[]");
                                                i6 = 1166;
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("ret_conversations_education_nux", cArr, 3)) {
                                    if (34 < i) {
                                        Intent intentA0137 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.secretconversations.intents.SecretConversationsEducationNUXDeeplinkIntentHandler", str, cArr, 34);
                                        if (intentA0137 != null) {
                                            intentA0137.putExtra("matched_pattern", "fb-messenger-secure://secret_conversations_education_nux");
                                            intentA0137.putExtra("access_scope", "SAME_KEY");
                                            intentA0137.putExtra("enforce_scope", true);
                                            intentA0137.putExtra("access_domains", "[]");
                                            A0G(intentA0137);
                                            return intentA0137;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.secretconversations.intents.SecretConversationsEducationNUXDeeplinkIntentHandler", str);
                                        if (intentA00 != null) {
                                            str3 = "fb-messenger-secure://secret_conversations_education_nux";
                                            intentA00.putExtra("matched_pattern", str3);
                                            intentA00.putExtra("access_scope", "SAME_KEY");
                                            z = true;
                                            intentA00.putExtra("enforce_scope", z);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("_user_thread", cArr, 2)) {
                            if (14 < i) {
                                Intent intentA0138 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.SecretConversationUserThreadIntentHandler", str, cArr, 14);
                                if (intentA0138 != null) {
                                    intentA0138.putExtra("matched_pattern", "fb-messenger-secure://sc_user_thread");
                                    intentA0138.putExtra("access_scope", "SAME_KEY");
                                    intentA0138.putExtra("enforce_scope", true);
                                    intentA0138.putExtra("access_domains", "[]");
                                    A0G(intentA0138);
                                    return intentA0138;
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.SecretConversationUserThreadIntentHandler", str);
                                if (intentA00 != null) {
                                    str3 = "fb-messenger-secure://sc_user_thread";
                                    intentA00.putExtra("matched_pattern", str3);
                                    intentA00.putExtra("access_scope", "SAME_KEY");
                                    z = true;
                                    intentA00.putExtra("enforce_scope", z);
                                    intentA00.putExtra("access_domains", "[]");
                                    i6 = 1166;
                                }
                            }
                        }
                        intentA00.putExtra("fragment_type", i6);
                        intentA00.putExtra("access_fbpermissions", "[]");
                        intentA00.putExtra("app_set", "[]");
                        return intentA00;
                    }
                    if (C83593uQ.A08("msung_floating_notifications_settings", cArr, 2)) {
                        if (39 < i) {
                            Intent intentA0139 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.bubbles.intent.SamsungFloatingNotificationsSettingsIntentHandler", str, cArr, 39);
                            if (intentA0139 != null) {
                                intentA0139.putExtra("matched_pattern", "fb-messenger-secure://samsung_floating_notifications_settings");
                                intentA0139.putExtra("access_scope", "SAME_KEY");
                                intentA0139.putExtra("enforce_scope", false);
                                intentA0139.putExtra("access_domains", "[]");
                                A0G(intentA0139);
                                return intentA0139;
                            }
                        } else {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.bubbles.intent.SamsungFloatingNotificationsSettingsIntentHandler", str);
                            if (intentA00 != null) {
                                intentA00.putExtra("matched_pattern", "fb-messenger-secure://samsung_floating_notifications_settings");
                                intentA00.putExtra("access_scope", "SAME_KEY");
                                intentA00.putExtra("enforce_scope", z);
                                intentA00.putExtra("access_domains", "[]");
                                i6 = 1166;
                                intentA00.putExtra("fragment_type", i6);
                                intentA00.putExtra("access_fbpermissions", "[]");
                                intentA00.putExtra("app_set", "[]");
                                return intentA00;
                            }
                        }
                    }
                }
                switch (str2.hashCode()) {
                    case -803040374:
                        break;
                    case 95945896:
                        break;
                    case 951530617:
                        break;
                }
                intentA00.putExtra("matched_pattern", str7);
                intentA00.putExtra("access_scope", str10);
                intentA00.putExtra("enforce_scope", true);
                intentA00.putExtra("access_domains", "[]");
                i6 = 248;
                intentA00.putExtra("fragment_type", i6);
                intentA00.putExtra("access_fbpermissions", "[]");
                intentA00.putExtra("app_set", "[]");
                return intentA00;
            case 't':
                if (1 < i) {
                    char c33 = cArr[1];
                    if (c33 != 'h') {
                        if (c33 != 'o') {
                            if (c33 == 'u' && C83593uQ.A08("rn_on_new_friend_chats_request", cArr, 2)) {
                                if (32 < i) {
                                    Intent intentA0140 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.friending.intent.TurnOnNewFriendChatsRequestHandler", str, cArr, 32);
                                    if (intentA0140 != null) {
                                        intentA0140.putExtra("matched_pattern", "fb-messenger-secure://turn_on_new_friend_chats_request");
                                        intentA0140.putExtra("access_scope", "SAME_APP");
                                        intentA0140.putExtra("enforce_scope", true);
                                        intentA0140.putExtra("access_domains", "[]");
                                        A0G(intentA0140);
                                        return intentA0140;
                                    }
                                } else {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.friending.intent.TurnOnNewFriendChatsRequestHandler", str);
                                    if (intentA00 != null) {
                                        strA00 = "fb-messenger-secure://turn_on_new_friend_chats_request";
                                        intentA00.putExtra("matched_pattern", strA00);
                                        intentA00.putExtra("access_scope", str10);
                                        intentA00.putExtra("enforce_scope", true);
                                        intentA00.putExtra("access_domains", "[]");
                                        i6 = 1166;
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("p_level_event_creation", cArr, 2)) {
                            if (24 < i) {
                                Intent intentA0141 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.events.creation.intent.CommunityMessagingTopLevelEventCreationIntentHandler", str, cArr, 24);
                                if (intentA0141 != null) {
                                    intentA0141.putExtra("matched_pattern", "fb-messenger-secure://top_level_event_creation");
                                    intentA0141.putExtra("access_scope", "SAME_KEY");
                                    intentA0141.putExtra("enforce_scope", true);
                                    intentA0141.putExtra("access_domains", "[]");
                                    A0G(intentA0141);
                                    return intentA0141;
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.events.creation.intent.CommunityMessagingTopLevelEventCreationIntentHandler", str);
                                if (intentA00 != null) {
                                    str4 = "fb-messenger-secure://top_level_event_creation";
                                    intentA00.putExtra("matched_pattern", str4);
                                    intentA00.putExtra("access_scope", str9);
                                    intentA00.putExtra("enforce_scope", true);
                                    intentA00.putExtra("access_domains", "[]");
                                    i6 = 1166;
                                }
                            }
                        }
                    } else if (C83593uQ.A08("read", cArr, 2) && 6 < i) {
                        char c34 = cArr[6];
                        if (c34 != '_') {
                            if (c34 != 'k') {
                                if (c34 == 's' && C83593uQ.A08("ettings", cArr, 7)) {
                                    if (14 < i) {
                                        Intent intentA0142 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.neue.threadsettings.ThreadSettingsIntentHandler", str, cArr, 14);
                                        if (intentA0142 != null) {
                                            intentA0142.putExtra("matched_pattern", "fb-messenger-secure://threadsettings");
                                            intentA0142.putExtra("access_scope", "SAME_APP");
                                            intentA0142.putExtra("enforce_scope", true);
                                            intentA0142.putExtra("access_domains", "[]");
                                            A0G(intentA0142);
                                            return intentA0142;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.neue.threadsettings.ThreadSettingsIntentHandler", str);
                                        if (intentA00 != null) {
                                            strA00 = "fb-messenger-secure://threadsettings";
                                            intentA00.putExtra("matched_pattern", strA00);
                                            intentA00.putExtra("access_scope", str10);
                                            intentA00.putExtra("enforce_scope", true);
                                            intentA00.putExtra("access_domains", "[]");
                                            i6 = 1166;
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("eystring", cArr, 7)) {
                                if (15 < i) {
                                    Intent intentA0143 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.ThreadKeyStringIntentHandler", str, cArr, 15);
                                    if (intentA0143 != null) {
                                        intentA0143.putExtra("matched_pattern", "fb-messenger-secure://threadkeystring");
                                        intentA0143.putExtra("access_scope", "SAME_KEY");
                                        intentA0143.putExtra("enforce_scope", true);
                                        intentA0143.putExtra("access_domains", "[]");
                                        A0G(intentA0143);
                                        return intentA0143;
                                    }
                                } else {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.ThreadKeyStringIntentHandler", str);
                                    if (intentA00 != null) {
                                        str4 = "fb-messenger-secure://threadkeystring";
                                        intentA00.putExtra("matched_pattern", str4);
                                        intentA00.putExtra("access_scope", str9);
                                        intentA00.putExtra("enforce_scope", true);
                                        intentA00.putExtra("access_domains", "[]");
                                        i6 = 1166;
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("notif_setting", cArr, 7)) {
                            if (20 < i) {
                                Intent intentA0144 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.ThreadNotificationSettingIntentHandler", str, cArr, 20);
                                if (intentA0144 != null) {
                                    intentA0144.putExtra("matched_pattern", "fb-messenger-secure://thread_notif_setting");
                                    intentA0144.putExtra("access_scope", "SAME_KEY");
                                    intentA0144.putExtra("enforce_scope", true);
                                    intentA0144.putExtra("access_domains", "[]");
                                    A0G(intentA0144);
                                    return intentA0144;
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.ThreadNotificationSettingIntentHandler", str);
                                if (intentA00 != null) {
                                    str4 = "fb-messenger-secure://thread_notif_setting";
                                    intentA00.putExtra("matched_pattern", str4);
                                    intentA00.putExtra("access_scope", str9);
                                    intentA00.putExtra("enforce_scope", true);
                                    intentA00.putExtra("access_domains", "[]");
                                    i6 = 1166;
                                }
                            }
                        }
                    }
                    intentA00.putExtra("fragment_type", i6);
                    intentA00.putExtra("access_fbpermissions", "[]");
                    intentA00.putExtra("app_set", "[]");
                    return intentA00;
                }
                switch (str2.hashCode()) {
                    case -803040374:
                        break;
                    case 95945896:
                        break;
                    case 951530617:
                        break;
                }
                intentA00.putExtra("matched_pattern", str7);
                intentA00.putExtra("access_scope", str10);
                intentA00.putExtra("enforce_scope", true);
                intentA00.putExtra("access_domains", "[]");
                i6 = 248;
                intentA00.putExtra("fragment_type", i6);
                intentA00.putExtra("access_fbpermissions", "[]");
                intentA00.putExtra("app_set", "[]");
                return intentA00;
            case 'u':
                if (1 < i) {
                    char c35 = cArr[1];
                    if (c35 != 'n') {
                        if (c35 != 'p') {
                            if (c35 == 's' && C83593uQ.A08("er_thread_account_switch", cArr, 2)) {
                                if (26 < i) {
                                    Intent intentA0145 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.nativepagereply.accountswitch.appredirect.UserThreadWithAccountSwitchIntentHandler", str, cArr, 26);
                                    if (intentA0145 != null) {
                                        intentA0145.putExtra("matched_pattern", "fb-messenger-secure://user_thread_account_switch");
                                        intentA0145.putExtra("access_scope", "SAME_KEY");
                                        intentA0145.putExtra("enforce_scope", true);
                                        intentA0145.putExtra("access_domains", "[]");
                                        A0G(intentA0145);
                                        return intentA0145;
                                    }
                                } else {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.nativepagereply.accountswitch.appredirect.UserThreadWithAccountSwitchIntentHandler", str);
                                    if (intentA00 != null) {
                                        str4 = "fb-messenger-secure://user_thread_account_switch";
                                        intentA00.putExtra("matched_pattern", str4);
                                        intentA00.putExtra("access_scope", str9);
                                        intentA00.putExtra("enforce_scope", true);
                                        intentA00.putExtra("access_domains", "[]");
                                        i6 = 1166;
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("date_app", cArr, 2)) {
                            if (10 < i) {
                                Intent intentA0146 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.intentskt.MessengerUpdateIntentHandler", str, cArr, 10);
                                if (intentA0146 != null) {
                                    intentA0146.putExtra("matched_pattern", "fb-messenger-secure://update_app");
                                    intentA0146.putExtra("access_scope", "SAME_APP");
                                    intentA0146.putExtra("enforce_scope", true);
                                    intentA0146.putExtra("access_domains", "[]");
                                    A0G(intentA0146);
                                    return intentA0146;
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.MessengerUpdateIntentHandler", str);
                                if (intentA00 != null) {
                                    strA00 = "fb-messenger-secure://update_app";
                                    intentA00.putExtra("matched_pattern", strA00);
                                    intentA00.putExtra("access_scope", str10);
                                    intentA00.putExtra("enforce_scope", true);
                                    intentA00.putExtra("access_domains", "[]");
                                    i6 = 1166;
                                }
                            }
                        }
                    } else if (C83593uQ.A08("read_sort_qp_try_it", cArr, 2)) {
                        if (21 < i) {
                            Intent intentA0147 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threadlist.unread.qp.UnreadSortQpTryItIntentHandler", str, cArr, 21);
                            if (intentA0147 != null) {
                                intentA0147.putExtra("matched_pattern", "fb-messenger-secure://unread_sort_qp_try_it");
                                intentA0147.putExtra("access_scope", "SAME_KEY");
                                intentA0147.putExtra("enforce_scope", true);
                                intentA0147.putExtra("access_domains", "[]");
                                A0G(intentA0147);
                                return intentA0147;
                            }
                        } else {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threadlist.unread.qp.UnreadSortQpTryItIntentHandler", str);
                            if (intentA00 != null) {
                                str4 = "fb-messenger-secure://unread_sort_qp_try_it";
                                intentA00.putExtra("matched_pattern", str4);
                                intentA00.putExtra("access_scope", str9);
                                intentA00.putExtra("enforce_scope", true);
                                intentA00.putExtra("access_domains", "[]");
                                i6 = 1166;
                            }
                        }
                    }
                    intentA00.putExtra("fragment_type", i6);
                    intentA00.putExtra("access_fbpermissions", "[]");
                    intentA00.putExtra("app_set", "[]");
                    return intentA00;
                }
                switch (str2.hashCode()) {
                    case -803040374:
                        break;
                    case 95945896:
                        break;
                    case 951530617:
                        break;
                }
                intentA00.putExtra("matched_pattern", str7);
                intentA00.putExtra("access_scope", str10);
                intentA00.putExtra("enforce_scope", true);
                intentA00.putExtra("access_domains", "[]");
                i6 = 248;
                intentA00.putExtra("fragment_type", i6);
                intentA00.putExtra("access_fbpermissions", "[]");
                intentA00.putExtra("app_set", "[]");
                return intentA00;
            case 'v':
                if (C83593uQ.A08("erifyphonenux", cArr, 1)) {
                    if (14 < i) {
                        Intent intentA0148 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.neue.nux.VerifyPhoneNuxIntentHandler", str, cArr, 14);
                        if (intentA0148 != null) {
                            intentA0148.putExtra("matched_pattern", "fb-messenger-secure://verifyphonenux");
                            intentA0148.putExtra("access_scope", "SAME_KEY");
                            intentA0148.putExtra("enforce_scope", true);
                            intentA0148.putExtra("access_domains", "[]");
                            A0G(intentA0148);
                            return intentA0148;
                        }
                    } else {
                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.neue.nux.VerifyPhoneNuxIntentHandler", str);
                        if (intentA00 != null) {
                            str3 = "fb-messenger-secure://verifyphonenux";
                            intentA00.putExtra("matched_pattern", str3);
                            intentA00.putExtra("access_scope", "SAME_KEY");
                            z = true;
                            intentA00.putExtra("enforce_scope", z);
                            intentA00.putExtra("access_domains", "[]");
                            i6 = 1166;
                            intentA00.putExtra("fragment_type", i6);
                            intentA00.putExtra("access_fbpermissions", "[]");
                            intentA00.putExtra("app_set", "[]");
                            return intentA00;
                        }
                    }
                }
                switch (str2.hashCode()) {
                    case -803040374:
                        break;
                    case 95945896:
                        break;
                    case 951530617:
                        break;
                }
                intentA00.putExtra("matched_pattern", str7);
                intentA00.putExtra("access_scope", str10);
                intentA00.putExtra("enforce_scope", true);
                intentA00.putExtra("access_domains", "[]");
                i6 = 248;
                intentA00.putExtra("fragment_type", i6);
                intentA00.putExtra("access_fbpermissions", "[]");
                intentA00.putExtra("app_set", "[]");
                return intentA00;
            case 'y':
                if (C83593uQ.A08("outh_defaults_", cArr, 1) && 15 < i) {
                    char c36 = cArr[15];
                    if (c36 != 'f') {
                        if (c36 == 's' && C83593uQ.A08("econd_nux", cArr, 16)) {
                            if (25 < i) {
                                Intent intentA0149 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.nux.YouthDefaultsSecondNuxIntentHandler", str, cArr, 25);
                                if (intentA0149 != null) {
                                    intentA0149.putExtra("matched_pattern", "fb-messenger-secure://youth_defaults_second_nux");
                                    intentA0149.putExtra("access_scope", "SAME_KEY");
                                    intentA0149.putExtra("enforce_scope", true);
                                    intentA0149.putExtra("access_domains", "[]");
                                    A0G(intentA0149);
                                    return intentA0149;
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.nux.YouthDefaultsSecondNuxIntentHandler", str);
                                if (intentA00 != null) {
                                    str3 = "fb-messenger-secure://youth_defaults_second_nux";
                                    intentA00.putExtra("matched_pattern", str3);
                                    intentA00.putExtra("access_scope", "SAME_KEY");
                                    z = true;
                                    intentA00.putExtra("enforce_scope", z);
                                    intentA00.putExtra("access_domains", "[]");
                                    i6 = 1166;
                                }
                            }
                        }
                    } else if (C83593uQ.A08("irst_nux", cArr, 16)) {
                        if (24 < i) {
                            Intent intentA0150 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.nux.YouthDefaultsFirstNuxIntentHandler", str, cArr, 24);
                            if (intentA0150 != null) {
                                intentA0150.putExtra("matched_pattern", "fb-messenger-secure://youth_defaults_first_nux");
                                intentA0150.putExtra("access_scope", "SAME_KEY");
                                intentA0150.putExtra("enforce_scope", true);
                                intentA0150.putExtra("access_domains", "[]");
                                A0G(intentA0150);
                                return intentA0150;
                            }
                        } else {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.nux.YouthDefaultsFirstNuxIntentHandler", str);
                            if (intentA00 != null) {
                                str3 = "fb-messenger-secure://youth_defaults_first_nux";
                                intentA00.putExtra("matched_pattern", str3);
                                intentA00.putExtra("access_scope", "SAME_KEY");
                                z = true;
                                intentA00.putExtra("enforce_scope", z);
                                intentA00.putExtra("access_domains", "[]");
                                i6 = 1166;
                            }
                        }
                    }
                    intentA00.putExtra("fragment_type", i6);
                    intentA00.putExtra("access_fbpermissions", "[]");
                    intentA00.putExtra("app_set", "[]");
                    return intentA00;
                }
                switch (str2.hashCode()) {
                    case -803040374:
                        break;
                    case 95945896:
                        break;
                    case 951530617:
                        break;
                }
                intentA00.putExtra("matched_pattern", str7);
                intentA00.putExtra("access_scope", str10);
                intentA00.putExtra("enforce_scope", true);
                intentA00.putExtra("access_domains", "[]");
                i6 = 248;
                intentA00.putExtra("fragment_type", i6);
                intentA00.putExtra("access_fbpermissions", "[]");
                intentA00.putExtra("app_set", "[]");
                return intentA00;
            case 'z':
                if (C83593uQ.A08("ero", cArr, 1)) {
                    if (4 < i) {
                        Intent intentA0151 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.zero.messenger.internal.deeplink.ZeroIntentHandler", str, cArr, 4);
                        if (intentA0151 != null) {
                            intentA0151.putExtra("matched_pattern", "fb-messenger-secure://zero");
                            intentA0151.putExtra("access_scope", "SAME_KEY");
                            intentA0151.putExtra("enforce_scope", true);
                            intentA0151.putExtra("access_domains", "[]");
                            A0G(intentA0151);
                            return intentA0151;
                        }
                    } else {
                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.zero.messenger.internal.deeplink.ZeroIntentHandler", str);
                        if (intentA00 != null) {
                            str3 = "fb-messenger-secure://zero";
                            intentA00.putExtra("matched_pattern", str3);
                            intentA00.putExtra("access_scope", "SAME_KEY");
                            z = true;
                            intentA00.putExtra("enforce_scope", z);
                            intentA00.putExtra("access_domains", "[]");
                            i6 = 1166;
                            intentA00.putExtra("fragment_type", i6);
                            intentA00.putExtra("access_fbpermissions", "[]");
                            intentA00.putExtra("app_set", "[]");
                            return intentA00;
                        }
                    }
                }
                switch (str2.hashCode()) {
                    case -803040374:
                        break;
                    case 95945896:
                        break;
                    case 951530617:
                        break;
                }
                intentA00.putExtra("matched_pattern", str7);
                intentA00.putExtra("access_scope", str10);
                intentA00.putExtra("enforce_scope", true);
                intentA00.putExtra("access_domains", "[]");
                i6 = 248;
                intentA00.putExtra("fragment_type", i6);
                intentA00.putExtra("access_fbpermissions", "[]");
                intentA00.putExtra("app_set", "[]");
                return intentA00;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:544:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:771:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:775:0x025c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:776:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:785:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:796:0x0414 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:809:0x04a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:824:0x0542 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A04(Context context, C4UO c4uo, String str, String str2, char[] cArr, char c, int i) {
        Intent intentA00;
        String str3;
        int i2;
        int length;
        String strSubstring;
        int i3;
        int length2;
        String strSubstring2;
        int i4;
        int length3;
        String strSubstring3;
        String str4;
        String str5;
        Bundle bundle;
        String strA00;
        int[] iArrA09;
        int i5;
        int i6;
        int length4;
        Intent intentA002;
        String strSubstring4;
        String strA002;
        int i7;
        int i8;
        int length5;
        Intent intentA003;
        String strSubstring5;
        String strA003;
        Bundle bundleA02;
        Bundle bundle2;
        int[] iArrA092;
        String strSubstring6;
        String str6;
        Bundle bundle3;
        String strA004;
        int[] iArrA093;
        String strSubstring7;
        Bundle bundle4 = null;
        String str7 = "PUBLIC";
        switch (c) {
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                if (C83593uQ.A08("egacy_app_settings/autoplay", cArr, 1)) {
                    if (28 < i) {
                        int i9 = 29;
                        char c2 = cArr[28];
                        if (c2 != '/') {
                            if (c2 == '?') {
                                i2 = i - i9;
                                String strA0J = AbstractC76803hP.A0J(cArr, i9, i2);
                                length = 0;
                                Bundle bundle5 = null;
                                int i10 = 0;
                                boolean z = false;
                                while (true) {
                                    if (length < i2) {
                                        int iA01 = A01(strA0J, length);
                                        if (iA01 >= 0) {
                                            String strSubstring8 = strA0J.substring(length, iA01);
                                            int iA00 = A00(strA0J, iA01);
                                            int i11 = iA01 + 1;
                                            if (iA00 > 0) {
                                                strSubstring = strA0J.substring(i11, iA00);
                                                length = iA00 + 1;
                                            } else {
                                                strSubstring = strA0J.substring(i11);
                                                length = strA0J.length();
                                            }
                                            if (strSubstring8.equals("autoplay_value")) {
                                                i10 = 1;
                                                if (bundle4 == null) {
                                                    bundle4 = new Bundle(2);
                                                }
                                                bundle4.putString("autoplay_value", strSubstring);
                                            } else {
                                                Bundle bundleA022 = C83593uQ.A02(strSubstring8, strSubstring, bundle5);
                                                if (bundleA022 != null) {
                                                    bundle5 = bundleA022;
                                                } else {
                                                    z = true;
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A07(C0RG.A00, i10, 1, 1, z) && (intentA00 = C83593uQ.A00(context, bundle4, c4uo, "com.facebook.video.settings.VideoAutoPlaySettingsActivity", str2)) != null) {
                                        str3 = "fb://legacy_app_settings/autoplay/?autoplay_value={autoplay_value}";
                                    }
                                }
                            }
                        } else if (29 < i && cArr[29] == '?') {
                            i9 = 30;
                            i2 = i - i9;
                            String strA0J2 = AbstractC76803hP.A0J(cArr, i9, i2);
                            length = 0;
                            Bundle bundle52 = null;
                            int i102 = 0;
                            boolean z2 = false;
                            while (true) {
                                if (length < i2) {
                                }
                            }
                        }
                    } else {
                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.video.settings.VideoAutoPlaySettingsActivity", str2);
                        if (intentA00 != null) {
                            str3 = "fb://legacy_app_settings/autoplay";
                            intentA00.putExtra("matched_pattern", str3);
                            str4 = "access_scope";
                            str5 = "SAME_APP";
                        }
                    }
                    intentA00.putExtra(str4, str5);
                    intentA00.putExtra("enforce_scope", true);
                    intentA00.putExtra("access_domains", "[]");
                    A0F(intentA00);
                    return intentA00;
                }
                return A05(context, c4uo, str2, str, cArr, i);
            case 'm':
            case 'n':
            case 'o':
            default:
                return A05(context, c4uo, str2, str, cArr, i);
            case 'p':
                if (1 < i) {
                    char c3 = cArr[1];
                    if (c3 != 'a') {
                        if (c3 == 'r' && 2 < i) {
                            char c4 = cArr[2];
                            if (c4 != 'e') {
                                if (c4 == 'o' && C83593uQ.A08("file/", cArr, 3) && (iArrA093 = C83593uQ.A09((bundle3 = new Bundle(2)), (strA004 = AbstractC36434HSp.A00(293)), cArr, 8)) != null) {
                                    int length6 = 0;
                                    int i12 = iArrA093[0];
                                    int i13 = iArrA093[1];
                                    if (i13 < 1 || i13 > 3) {
                                        throw C18O.A0V("Unexpected templateType: ", i13);
                                    }
                                    bundle3.putString(strA004, AbstractC76803hP.A0J(cArr, 8, i12 - 8));
                                    if (i > i12) {
                                        int i14 = i12 + 1;
                                        char c5 = cArr[i12];
                                        if (c5 == '/') {
                                            c5 = cArr[i14];
                                            i14++;
                                        }
                                        if (c5 == '?') {
                                            int i15 = i - i14;
                                            String strA0J3 = AbstractC76803hP.A0J(cArr, i14, i15);
                                            int i16 = 0;
                                            boolean z3 = false;
                                            while (true) {
                                                if (length6 < i15) {
                                                    int iA012 = A01(strA0J3, length6);
                                                    if (iA012 >= 0) {
                                                        String strSubstring9 = strA0J3.substring(length6, iA012);
                                                        int iA002 = A00(strA0J3, iA012);
                                                        int i17 = iA012 + 1;
                                                        if (iA002 > 0) {
                                                            strSubstring7 = strA0J3.substring(i17, iA002);
                                                            length6 = iA002 + 1;
                                                        } else {
                                                            strSubstring7 = strA0J3.substring(i17);
                                                            length6 = strA0J3.length();
                                                        }
                                                        if (strSubstring9.equals(AbstractC93724aA.A00(444))) {
                                                            i16 = 1;
                                                            bundle3.putString("com.facebook.katana.profile.type", strSubstring7);
                                                        } else {
                                                            Bundle bundleA023 = C83593uQ.A02(strSubstring9, strSubstring7, bundle4);
                                                            if (bundleA023 != null) {
                                                                bundle4 = bundleA023;
                                                            } else {
                                                                z3 = true;
                                                            }
                                                        }
                                                    }
                                                } else if (C83593uQ.A07(C0RG.A00, i16, 1, 1, z3) && (intentA00 = C83593uQ.A00(context, bundle3, c4uo, "com.facebook.platform.PlatformCanonicalProfileIdActivity", str2)) != null) {
                                                    str3 = "fb://profile/{com.facebook.katana.profile.id}?profile_type={com.facebook.katana.profile.type}";
                                                }
                                            }
                                            intentA00.putExtra("matched_pattern", str3);
                                            str4 = "access_scope";
                                            str5 = "SAME_APP";
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("ferred_businesses/link_account/", cArr, 3) && (iArrA092 = C83593uQ.A09((bundle2 = new Bundle(2)), "consent_flow_name", cArr, 34)) != null) {
                                int length7 = 0;
                                int i18 = iArrA092[0];
                                int i19 = iArrA092[1];
                                if (i19 < 1 || i19 > 3) {
                                    throw C18O.A0V("Unexpected templateType: ", i19);
                                }
                                bundle2.putString("consent_flow_name", AbstractC76803hP.A0J(cArr, 34, i18 - 34));
                                if (i > i18) {
                                    int i20 = i18 + 1;
                                    char c6 = cArr[i18];
                                    if (c6 == '/') {
                                        c6 = cArr[i20];
                                        i20++;
                                    }
                                    if (c6 == '?') {
                                        int i21 = i - i20;
                                        String strA0J4 = AbstractC76803hP.A0J(cArr, i20, i21);
                                        int i22 = 0;
                                        boolean z4 = false;
                                        while (true) {
                                            if (length7 < i21) {
                                                int iA013 = A01(strA0J4, length7);
                                                if (iA013 >= 0) {
                                                    String strSubstring10 = strA0J4.substring(length7, iA013);
                                                    int iA003 = A00(strA0J4, iA013);
                                                    int i23 = iA013 + 1;
                                                    if (iA003 > 0) {
                                                        strSubstring6 = strA0J4.substring(i23, iA003);
                                                        length7 = iA003 + 1;
                                                    } else {
                                                        strSubstring6 = strA0J4.substring(i23);
                                                        length7 = strA0J4.length();
                                                    }
                                                    if (strSubstring10.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                                        i22 |= 2;
                                                        str6 = "partnership_name";
                                                    } else {
                                                        str6 = "extra_params";
                                                        if (strSubstring10.equals("extra_params")) {
                                                            i22 |= 1;
                                                        } else {
                                                            Bundle bundleA024 = C83593uQ.A02(strSubstring10, strSubstring6, bundle4);
                                                            if (bundleA024 != null) {
                                                                bundle4 = bundleA024;
                                                            } else {
                                                                z4 = true;
                                                            }
                                                        }
                                                    }
                                                    bundle2.putString(str6, strSubstring6);
                                                }
                                            } else if (A0L(i22, 2, 3, z4) && (intentA00 = C83593uQ.A00(context, bundle2, c4uo, "com.facebook.bwpclientauthmanager.SingleEntryPointAuthenticationActivity", str2)) != null) {
                                                intentA00.putExtra("matched_pattern", "fb://preferred_businesses/link_account/{consent_flow_name}?source={partnership_name}&extra_params={?extra_params}");
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (C83593uQ.A08("ge", cArr, 2) && 4 < i) {
                        char c7 = cArr[4];
                        if (c7 != '_') {
                            if (c7 == 's' && 5 < i && cArr[5] == '/' && ((6 >= i || cArr[6] != '?') && (iArrA09 = C83593uQ.A09((bundle = new Bundle(2)), (strA00 = AbstractC36434HSp.A00(97)), cArr, 6)) != null)) {
                                int i24 = iArrA09[0];
                                int i25 = iArrA09[1];
                                if (i25 < 1 || i25 > 3) {
                                    throw C18O.A0V("Unexpected templateType: ", i25);
                                }
                                bundle.putString(strA00, AbstractC76803hP.A0J(cArr, 6, i24 - 6));
                                if (i > i24) {
                                    int i26 = i24 + 1;
                                    if (cArr[i24] == '/' && i26 < i) {
                                        int i27 = i26 + 1;
                                        char c8 = cArr[i26];
                                        if (c8 != 'e') {
                                            if (c8 == 'u' && C83593uQ.A08("psell_calendar_export", cArr, i27) && (i7 = i27 + 21) < i) {
                                                int i28 = i7 + 1;
                                                char c9 = cArr[i7];
                                                if (c9 != '/') {
                                                    if (c9 == '?') {
                                                        i8 = i - i28;
                                                        String strA0J5 = AbstractC76803hP.A0J(cArr, i28, i8);
                                                        length5 = 0;
                                                        int i29 = 0;
                                                        boolean z5 = false;
                                                        while (true) {
                                                            if (length5 >= i8) {
                                                                int iA014 = A01(strA0J5, length5);
                                                                if (iA014 >= 0) {
                                                                    String strSubstring11 = strA0J5.substring(length5, iA014);
                                                                    int iA004 = A00(strA0J5, iA014);
                                                                    int i30 = iA014 + 1;
                                                                    if (iA004 > 0) {
                                                                        strSubstring5 = strA0J5.substring(i30, iA004);
                                                                        length5 = iA004 + 1;
                                                                    } else {
                                                                        strSubstring5 = strA0J5.substring(i30);
                                                                        length5 = strA0J5.length();
                                                                    }
                                                                    switch (strSubstring11.hashCode()) {
                                                                        case 112787:
                                                                            if (strSubstring11.equals("ref")) {
                                                                                i29 |= 4;
                                                                                strA003 = AbstractC36434HSp.A00(39);
                                                                                bundle.putString(strA003, strSubstring5);
                                                                            } else {
                                                                                bundleA02 = C83593uQ.A02(strSubstring11, strSubstring5, bundle4);
                                                                                if (bundleA02 == null) {
                                                                                    bundle4 = bundleA02;
                                                                                } else {
                                                                                    z5 = true;
                                                                                }
                                                                            }
                                                                        case 306646129:
                                                                            if (strSubstring11.equals("booking_request_id")) {
                                                                                i29 |= 1;
                                                                                strA003 = "arg_booking_request_id";
                                                                                bundle.putString(strA003, strSubstring5);
                                                                            } else {
                                                                                bundleA02 = C83593uQ.A02(strSubstring11, strSubstring5, bundle4);
                                                                                if (bundleA02 == null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        case 1084706835:
                                                                            if (strSubstring11.equals("calendar_status")) {
                                                                                i29 |= 2;
                                                                                strA003 = "arg_calendar_status";
                                                                                bundle.putString(strA003, strSubstring5);
                                                                            } else {
                                                                                bundleA02 = C83593uQ.A02(strSubstring11, strSubstring5, bundle4);
                                                                                if (bundleA02 == null) {
                                                                                }
                                                                            }
                                                                            break;
                                                                        default:
                                                                            bundleA02 = C83593uQ.A02(strSubstring11, strSubstring5, bundle4);
                                                                            if (bundleA02 == null) {
                                                                            }
                                                                            break;
                                                                    }
                                                                }
                                                            } else if (C83593uQ.A07(C0RG.A00, i29, 6, 7, z5) && (intentA003 = C83593uQ.A00(context, bundle, c4uo, "com.facebook.messaging.professionalservices.booking.calendar.CalendarExportUpsellActivity", str2)) != null) {
                                                                intentA003.putExtra("matched_pattern", "fb://pages/{arg_page_id}/upsell_calendar_export?booking_request_id={?arg_booking_request_id}&calendar_status={arg_calendar_status}&ref={arg_referrer}");
                                                                intentA003.putExtra("access_scope", "PUBLIC");
                                                                intentA003.putExtra("enforce_scope", false);
                                                                intentA003.putExtra("access_domains", "[]");
                                                                A0F(intentA003);
                                                                return intentA003;
                                                            }
                                                        }
                                                    }
                                                } else if (i28 < i && cArr[i28] == '?') {
                                                    i28++;
                                                    i8 = i - i28;
                                                    String strA0J52 = AbstractC76803hP.A0J(cArr, i28, i8);
                                                    length5 = 0;
                                                    int i292 = 0;
                                                    boolean z52 = false;
                                                    while (true) {
                                                        if (length5 >= i8) {
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("nable_server_calendar_export", cArr, i27) && (i5 = i27 + 28) < i) {
                                            int i31 = i5 + 1;
                                            char c10 = cArr[i5];
                                            if (c10 != '/') {
                                                if (c10 == '?') {
                                                    i6 = i - i31;
                                                    String strA0J6 = AbstractC76803hP.A0J(cArr, i31, i6);
                                                    length4 = 0;
                                                    int i32 = 0;
                                                    boolean z6 = false;
                                                    while (true) {
                                                        if (length4 >= i6) {
                                                            int iA015 = A01(strA0J6, length4);
                                                            if (iA015 >= 0) {
                                                                String strSubstring12 = strA0J6.substring(length4, iA015);
                                                                int iA005 = A00(strA0J6, iA015);
                                                                int i33 = iA015 + 1;
                                                                if (iA005 > 0) {
                                                                    strSubstring4 = strA0J6.substring(i33, iA005);
                                                                    length4 = iA005 + 1;
                                                                } else {
                                                                    strSubstring4 = strA0J6.substring(i33);
                                                                    length4 = strA0J6.length();
                                                                }
                                                                if (strSubstring12.equals("provider")) {
                                                                    i32 |= 1;
                                                                    strA002 = "arg_provider";
                                                                } else if (strSubstring12.equals("ref")) {
                                                                    i32 |= 2;
                                                                    strA002 = AbstractC36434HSp.A00(39);
                                                                } else {
                                                                    Bundle bundleA025 = C83593uQ.A02(strSubstring12, strSubstring4, bundle4);
                                                                    if (bundleA025 != null) {
                                                                        bundle4 = bundleA025;
                                                                    } else {
                                                                        z6 = true;
                                                                    }
                                                                }
                                                                bundle.putString(strA002, strSubstring4);
                                                            }
                                                        } else if (C83593uQ.A07(C0RG.A00, i32, 3, 3, z6) && (intentA002 = C83593uQ.A00(context, bundle, c4uo, "com.facebook.messaging.professionalservices.booking.calendar.CalendarExportUpsellActivity", str2)) != null) {
                                                            intentA002.putExtra("matched_pattern", "fb://pages/{arg_page_id}/enable_server_calendar_export?provider={arg_provider}&ref={arg_referrer}");
                                                            intentA002.putExtra("access_scope", "PUBLIC");
                                                            intentA002.putExtra("enforce_scope", false);
                                                            intentA002.putExtra("access_domains", "[]");
                                                            A0F(intentA002);
                                                            return intentA002;
                                                        }
                                                    }
                                                }
                                            } else if (i31 < i && cArr[i31] == '?') {
                                                i31++;
                                                i6 = i - i31;
                                                String strA0J62 = AbstractC76803hP.A0J(cArr, i31, i6);
                                                length4 = 0;
                                                int i322 = 0;
                                                boolean z62 = false;
                                                while (true) {
                                                    if (length4 >= i6) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("or_profile_selector", cArr, 5)) {
                            if (24 < i) {
                                Intent intentA01 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.pages.composer.pageselect.PageSelectorActivity", str2, cArr, 24);
                                if (intentA01 != null) {
                                    intentA01.putExtra("matched_pattern", "fb://page_or_profile_selector");
                                    intentA01.putExtra("access_scope", "SAME_KEY");
                                    intentA01.putExtra("enforce_scope", true);
                                    intentA01.putExtra("access_domains", "[]");
                                    A0F(intentA01);
                                    return intentA01;
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.pages.composer.pageselect.PageSelectorActivity", str2);
                                if (intentA00 != null) {
                                    intentA00.putExtra("matched_pattern", "fb://page_or_profile_selector");
                                    str7 = "SAME_KEY";
                                    str4 = "access_scope";
                                    str5 = str7;
                                }
                            }
                        }
                    }
                    intentA00.putExtra(str4, str5);
                    intentA00.putExtra("enforce_scope", true);
                    intentA00.putExtra("access_domains", "[]");
                    A0F(intentA00);
                    return intentA00;
                }
                return A05(context, c4uo, str2, str, cArr, i);
            case 'q':
                if (C83593uQ.A08("p_interstitial", cArr, 1) && 15 < i) {
                    int i34 = 16;
                    char c11 = cArr[15];
                    if (c11 != '/') {
                        if (c11 == '?') {
                            i4 = i - i34;
                            String strA0J7 = AbstractC76803hP.A0J(cArr, i34, i4);
                            length3 = 0;
                            Bundle bundle6 = null;
                            int i35 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (length3 >= i4) {
                                    if (C83593uQ.A07(C0RG.A00, i35, 3, 3, z7) && (intentA00 = C83593uQ.A00(context, bundle4, c4uo, "com.facebook.quickpromotion.ui.QpInterstitialChainActivity", str2)) != null) {
                                        str3 = "fb://qp_interstitial?surface_nux_id={surface_nux_id}&dismiss_last_qp={dismiss_last_qp}";
                                        break;
                                    }
                                } else {
                                    int iA016 = A01(strA0J7, length3);
                                    if (iA016 >= 0) {
                                        String strSubstring13 = strA0J7.substring(length3, iA016);
                                        int iA006 = A00(strA0J7, iA016);
                                        int i36 = iA016 + 1;
                                        if (iA006 > 0) {
                                            strSubstring3 = strA0J7.substring(i36, iA006);
                                            length3 = iA006 + 1;
                                        } else {
                                            strSubstring3 = strA0J7.substring(i36);
                                            length3 = strA0J7.length();
                                        }
                                        if (strSubstring13.equals("dismiss_last_qp")) {
                                            i35 |= 1;
                                            bundle4 = A0E(bundle4);
                                            bundle4.putString("dismiss_last_qp", strSubstring3);
                                        } else if (strSubstring13.equals("surface_nux_id")) {
                                            i35 |= 2;
                                            bundle4 = A0E(bundle4);
                                            bundle4.putString("surface_nux_id", strSubstring3);
                                        } else {
                                            Bundle bundleA026 = C83593uQ.A02(strSubstring13, strSubstring3, bundle6);
                                            if (bundleA026 != null) {
                                                bundle6 = bundleA026;
                                            } else {
                                                z7 = true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (16 < i && cArr[16] == '?') {
                        i34 = 17;
                        i4 = i - i34;
                        String strA0J72 = AbstractC76803hP.A0J(cArr, i34, i4);
                        length3 = 0;
                        Bundle bundle62 = null;
                        int i352 = 0;
                        boolean z72 = false;
                        while (true) {
                            if (length3 >= i4) {
                            }
                        }
                    }
                    intentA00.putExtra(str4, str5);
                    intentA00.putExtra("enforce_scope", true);
                    intentA00.putExtra("access_domains", "[]");
                    A0F(intentA00);
                    return intentA00;
                }
                return A05(context, c4uo, str2, str, cArr, i);
            case 'r':
                if (C83593uQ.A08("apid_reporting", cArr, 1) && 15 < i) {
                    int i37 = 16;
                    char c12 = cArr[15];
                    if (c12 != '/') {
                        if (c12 == '?') {
                            i3 = i - i37;
                            String strA0J8 = AbstractC76803hP.A0J(cArr, i37, i3);
                            length2 = 0;
                            Bundle bundle7 = null;
                            int i38 = 0;
                            boolean z8 = false;
                            while (true) {
                                if (length2 >= i3) {
                                    Integer num = C0RG.A00;
                                    if (!C83593uQ.A07(num, i38, 3, 3, z8)) {
                                        if (C83593uQ.A07(num, i38, 1, 1, z8) && (intentA00 = C83593uQ.A00(context, bundle4, c4uo, "com.facebook.reportingcoordinator.RapidReportingHostActivity", str2)) != null) {
                                            str3 = "fb://rapid_reporting?object_id={object_id}";
                                            break;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, bundle4, c4uo, "com.facebook.reportingcoordinator.RapidReportingHostActivity", str2);
                                        if (intentA00 != null) {
                                            str3 = "fb://rapid_reporting?object_id={object_id}&location={location}";
                                            break;
                                        }
                                    }
                                } else {
                                    int iA017 = A01(strA0J8, length2);
                                    if (iA017 >= 0) {
                                        String strSubstring14 = strA0J8.substring(length2, iA017);
                                        int iA007 = A00(strA0J8, iA017);
                                        int i39 = iA017 + 1;
                                        if (iA007 > 0) {
                                            strSubstring2 = strA0J8.substring(i39, iA007);
                                            length2 = iA007 + 1;
                                        } else {
                                            strSubstring2 = strA0J8.substring(i39);
                                            length2 = strA0J8.length();
                                        }
                                        if (strSubstring14.equals("object_id")) {
                                            i38 |= 1;
                                            bundle4 = A0E(bundle4);
                                            bundle4.putString("object_id", strSubstring2);
                                        } else if (strSubstring14.equals("location")) {
                                            i38 |= 2;
                                            bundle4 = A0E(bundle4);
                                            bundle4.putString("location", strSubstring2);
                                        } else {
                                            Bundle bundleA027 = C83593uQ.A02(strSubstring14, strSubstring2, bundle7);
                                            if (bundleA027 != null) {
                                                bundle7 = bundleA027;
                                            } else {
                                                z8 = true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (16 < i && cArr[16] == '?') {
                        i37 = 17;
                        i3 = i - i37;
                        String strA0J82 = AbstractC76803hP.A0J(cArr, i37, i3);
                        length2 = 0;
                        Bundle bundle72 = null;
                        int i382 = 0;
                        boolean z82 = false;
                        while (true) {
                            if (length2 >= i3) {
                            }
                        }
                    }
                    intentA00.putExtra(str4, str5);
                    intentA00.putExtra("enforce_scope", true);
                    intentA00.putExtra("access_domains", "[]");
                    A0F(intentA00);
                    return intentA00;
                }
                return A05(context, c4uo, str2, str, cArr, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:531:0x00de, code lost:
    
        r8 = "fbinternal://zero_status";
     */
    /* JADX WARN: Code restructure failed: missing block: B:541:0x0105, code lost:
    
        r8 = "fbinternal://zero_settings";
     */
    /* JADX WARN: Code restructure failed: missing block: B:559:0x0145, code lost:
    
        r8 = "fbinternal://zero_flex_optin_reconsider";
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x016d, code lost:
    
        r8 = p000X.AbstractC36434HSp.A00(107);
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x0199, code lost:
    
        r8 = "fbinternal://zero_e2e_tests";
     */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x01c1, code lost:
    
        r8 = "fbinternal://some_native_raw_activity";
     */
    /* JADX WARN: Removed duplicated region for block: B:632:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:762:0x04ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:765:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:812:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:833:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:854:0x060a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:869:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:888:0x0482 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:890:0x0361 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:895:0x035e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:942:0x0573 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:944:0x0571 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A05(Context context, C4UO c4uo, String str, String str2, char[] cArr, int i) {
        char c;
        String str3;
        String str4;
        String str5;
        String str6;
        Intent intentA01;
        int i2;
        Bundle bundle;
        int[] iArrA09;
        Intent intentA00;
        String strSubstring;
        Bundle bundleA02;
        String strA00;
        String strA002;
        String str7;
        int i3;
        int length;
        String strSubstring2;
        Bundle bundleA022;
        int i4;
        int length2;
        String strSubstring3;
        int i5;
        int length3;
        String strSubstring4;
        Bundle bundle2 = null;
        if (!"fbinternal".equals(str2) || i <= 0) {
            if ("http".equals(str2) && i > 0) {
                c = cArr[0];
                if (c == 'f') {
                    if (c == 'w' && C83593uQ.A08("ww.messenger.com/p2p/opg/account/linked/", cArr, 1) && (iArrA09 = C83593uQ.A09((bundle = new Bundle(2)), "provider", cArr, 41)) != null) {
                        int i6 = iArrA09[0];
                        int i7 = iArrA09[1];
                        if (i7 < 1 || i7 > 3) {
                            throw C18O.A0V("Unexpected templateType: ", i7);
                        }
                        bundle.putString("provider", AbstractC76803hP.A0J(cArr, 41, i6 - 41));
                        if (i > i6) {
                            int i8 = i6 + 1;
                            char c2 = cArr[i6];
                            if (c2 == '/') {
                                c2 = cArr[i8];
                                i8++;
                            }
                            if (c2 == '?') {
                                int i9 = i - i8;
                                String strA0J = AbstractC76803hP.A0J(cArr, i8, i9);
                                int length4 = 0;
                                int i10 = 0;
                                boolean z = false;
                                while (true) {
                                    if (length4 < i9) {
                                        int iA01 = A01(strA0J, length4);
                                        if (iA01 >= 0) {
                                            String strSubstring5 = strA0J.substring(length4, iA01);
                                            int iA00 = A00(strA0J, iA01);
                                            int i11 = iA01 + 1;
                                            if (iA00 > 0) {
                                                strSubstring = strA0J.substring(i11, iA00);
                                                length4 = iA00 + 1;
                                            } else {
                                                strSubstring = strA0J.substring(i11);
                                                length4 = strA0J.length();
                                            }
                                            switch (strSubstring5.hashCode()) {
                                                case 3059181:
                                                    if (!strSubstring5.equals("code")) {
                                                        bundleA02 = C83593uQ.A02(strSubstring5, strSubstring, bundle2);
                                                        if (bundleA02 != null) {
                                                            z = true;
                                                            break;
                                                        } else {
                                                            bundle2 = bundleA02;
                                                            break;
                                                        }
                                                    } else {
                                                        i10 |= 1;
                                                        bundle.putString("code", strSubstring);
                                                        break;
                                                    }
                                                case 109264468:
                                                    if (strSubstring5.equals("scope")) {
                                                        i10 |= 2;
                                                        bundle.putString("scope", strSubstring);
                                                        break;
                                                    } else {
                                                        bundleA02 = C83593uQ.A02(strSubstring5, strSubstring, bundle2);
                                                        if (bundleA02 != null) {
                                                        }
                                                    }
                                                    break;
                                                case 109757585:
                                                    if (strSubstring5.equals("state")) {
                                                        i10 |= 4;
                                                        bundle.putString("state", strSubstring);
                                                        break;
                                                    } else {
                                                        bundleA02 = C83593uQ.A02(strSubstring5, strSubstring, bundle2);
                                                        if (bundleA02 != null) {
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    bundleA02 = C83593uQ.A02(strSubstring5, strSubstring, bundle2);
                                                    if (bundleA02 != null) {
                                                    }
                                                    break;
                                            }
                                        }
                                    } else if (C83593uQ.A07(C0RG.A0C, i10, 7, 7, z) && (intentA00 = C83593uQ.A00(context, bundle, c4uo, "com.facebook.payments.p2p.messenger.opg.P2pOpgUniversalLinkHandler", str)) != null) {
                                        A0I(intentA00, "http://www.messenger.com/p2p/opg/account/linked/{provider}?code={code}&scope={scope}&state={state}");
                                        return intentA00;
                                    }
                                }
                            }
                        }
                    }
                } else if (C83593uQ.A08("amilycenter.messenger.com", cArr, 1)) {
                    str3 = "app_set";
                    str4 = "access_fbpermissions";
                    str5 = "fragment_type";
                    str6 = "[]";
                    if (26 < i) {
                        intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.familycenter.intent.FamilyCenterIntentHandler", str, cArr, 26);
                        if (intentA01 != null) {
                            intentA01.putExtra("matched_pattern", "http://familycenter.messenger.com");
                            intentA01.putExtra("access_scope", "PUBLIC");
                            intentA01.putExtra("enforce_scope", true);
                            intentA01.putExtra("access_domains", "[]");
                            i2 = 1166;
                        }
                    } else {
                        Intent intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.familycenter.intent.FamilyCenterIntentHandler", str);
                        if (intentA002 != null) {
                            intentA002.putExtra("matched_pattern", "http://familycenter.messenger.com");
                            intentA002.putExtra("access_scope", "PUBLIC");
                            intentA002.putExtra("enforce_scope", true);
                            intentA002.putExtra("access_domains", "[]");
                            A0G(intentA002);
                            return intentA002;
                        }
                    }
                }
            }
            return A06(context, c4uo, str, str2, cArr, i);
        }
        char c3 = cArr[0];
        str3 = "app_set";
        str4 = "access_fbpermissions";
        str5 = "fragment_type";
        str6 = "[]";
        if (c3 == 'a') {
            if (1 < i) {
                char c4 = cArr[1];
                if (c4 != 't') {
                    if (c4 == 'v' && C83593uQ.A08("atar", cArr, 2)) {
                        if (6 < i) {
                            int i12 = 7;
                            char c5 = cArr[6];
                            if (c5 != '/') {
                                if (c5 == '?') {
                                    i3 = i - i12;
                                    String strA0J2 = AbstractC76803hP.A0J(cArr, i12, i3);
                                    Bundle bundleA0E = null;
                                    Bundle bundle3 = null;
                                    length = 0;
                                    int i13 = 0;
                                    boolean z2 = false;
                                    while (true) {
                                        if (length >= i3) {
                                            int iA012 = A01(strA0J2, length);
                                            if (iA012 >= 0) {
                                                String strSubstring6 = strA0J2.substring(length, iA012);
                                                int iA002 = A00(strA0J2, iA012);
                                                int i14 = iA012 + 1;
                                                if (iA002 > 0) {
                                                    strSubstring2 = strA0J2.substring(i14, iA002);
                                                    length = iA002 + 1;
                                                } else {
                                                    strSubstring2 = strA0J2.substring(i14);
                                                    length = strA0J2.length();
                                                }
                                                switch (strSubstring6.hashCode()) {
                                                    case -1853231955:
                                                        if (strSubstring6.equals("surface")) {
                                                            i13 |= 1024;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("surface", strSubstring2);
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                            if (bundleA022 != null) {
                                                                bundle3 = bundleA022;
                                                            } else {
                                                                z2 = true;
                                                            }
                                                        }
                                                    case -1613093687:
                                                        if (strSubstring6.equals("on_launch_navigation_data")) {
                                                            i13 |= 32;
                                                            if (bundleA0E == null) {
                                                                bundleA0E = new Bundle(2);
                                                            }
                                                            bundleA0E.putString("on_launch_navigation_data", strSubstring2);
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    case -1429847026:
                                                        if (strSubstring6.equals("destination")) {
                                                            i13 |= 1;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("destination", strSubstring2);
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    case -84625186:
                                                        if (strSubstring6.equals("source_type")) {
                                                            i13 |= 512;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("source_type", strSubstring2);
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    case 109457:
                                                        if (strSubstring6.equals("nux")) {
                                                            Boolean boolA03 = C83593uQ.A03(strSubstring2);
                                                            if (boolA03 == null) {
                                                                break;
                                                            } else {
                                                                i13 |= 8;
                                                                bundleA0E = A0E(bundleA0E);
                                                                A0K(bundleA0E, boolA03, "nux");
                                                            }
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    case 211193821:
                                                        if (strSubstring6.equals("on_launch_navigate_to")) {
                                                            i13 |= 16;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("on_launch_navigate_to", strSubstring2);
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    case 554362209:
                                                        if (strSubstring6.equals("target_user_id")) {
                                                            i13 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("target_user_id", strSubstring2);
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    case 701088376:
                                                        if (strSubstring6.equals("post_save_share_option")) {
                                                            i13 |= 64;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("post_save_share_option", strSubstring2);
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    case 911550545:
                                                        if (strSubstring6.equals("post_save_wait_time_millis")) {
                                                            Long lA04 = C83593uQ.A04(strSubstring2);
                                                            if (lA04 == null) {
                                                                break;
                                                            } else {
                                                                i13 |= 128;
                                                                bundleA0E = A0E(bundleA0E);
                                                                bundleA0E.putLong("post_save_wait_time_millis", lA04.longValue());
                                                            }
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    case 951230092:
                                                        if (strSubstring6.equals("redirect_url")) {
                                                            i13 |= 256;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("redirect_url", strSubstring2);
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    case 1225089881:
                                                        if (strSubstring6.equals("mechanism")) {
                                                            i13 |= 4;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("mechanism", strSubstring2);
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    case 1664719745:
                                                        if (strSubstring6.equals("initial_category_id")) {
                                                            i13 |= 2;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("initial_category_id", strSubstring2);
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        bundleA022 = C83593uQ.A02(strSubstring6, strSubstring2, bundle3);
                                                        if (bundleA022 != null) {
                                                        }
                                                        break;
                                                }
                                            }
                                        } else if (A0L(i13, 0, 4095, z2) && (intentA01 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.fbavatar.FbAvatarEditorActivity", str)) != null) {
                                            strA002 = "fbinternal://avatar?surface={?surface}&mechanism={?mechanism}&nux={?!nux}&source_type={?source_type}&destination={?destination}&post_save_share_option={?post_save_share_option}&post_save_wait_time_millis={?#post_save_wait_time_millis}&initial_category_id={?initial_category_id}&redirect_url={?redirect_url}&on_launch_navigate_to={?on_launch_navigate_to}&on_launch_navigation_data={?on_launch_navigation_data}&target_user_id={?target_user_id}";
                                        }
                                    }
                                }
                            } else if (7 < i && cArr[7] == '?') {
                                i12 = 8;
                                i3 = i - i12;
                                String strA0J22 = AbstractC76803hP.A0J(cArr, i12, i3);
                                Bundle bundleA0E2 = null;
                                Bundle bundle32 = null;
                                length = 0;
                                int i132 = 0;
                                boolean z22 = false;
                                while (true) {
                                    if (length >= i3) {
                                    }
                                }
                            }
                        } else {
                            intentA01 = C83593uQ.A00(context, null, c4uo, "com.facebook.fbavatar.FbAvatarEditorActivity", str);
                            if (intentA01 != null) {
                                strA002 = AbstractC36434HSp.A00(310);
                                intentA01.putExtra("matched_pattern", strA002);
                                str7 = "ALL_FAMILY";
                                intentA01.putExtra("access_scope", str7);
                            }
                        }
                        intentA01.putExtra("enforce_scope", true);
                        intentA01.putExtra("access_domains", "[]");
                        i2 = 248;
                    }
                } else if (C83593uQ.A08("tribution/flush_events", cArr, 2) && (24 >= i ? (intentA01 = C83593uQ.A00(context, null, c4uo, "com.facebook.growth.attribution.AttributionUriMapper", str)) != null : (intentA01 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.growth.attribution.AttributionUriMapper", str, cArr, 24)) != null)) {
                    strA00 = "fbinternal://attribution/flush_events";
                    intentA01.putExtra("matched_pattern", strA00);
                    intentA01.putExtra("access_scope", "SAME_APP");
                    intentA01.putExtra("enforce_scope", true);
                    intentA01.putExtra("access_domains", "[]");
                    i2 = 248;
                }
            }
            if ("http".equals(str2)) {
            }
            return A06(context, c4uo, str, str2, cArr, i);
        }
        if (c3 == 'd') {
            if (C83593uQ.A08("ynamic_descriptor", cArr, 1) && 18 < i) {
                int i15 = 19;
                char c6 = cArr[18];
                if (c6 != '/') {
                    if (c6 == '?') {
                        i4 = i - i15;
                        String strA0J3 = AbstractC76803hP.A0J(cArr, i15, i4);
                        Bundle bundleA0E3 = null;
                        Bundle bundle4 = null;
                        length2 = 0;
                        int i16 = 0;
                        boolean z3 = false;
                        while (true) {
                            if (length2 < i4) {
                                int iA013 = A01(strA0J3, length2);
                                if (iA013 < 0) {
                                    break;
                                }
                                String strSubstring7 = strA0J3.substring(length2, iA013);
                                int iA003 = A00(strA0J3, iA013);
                                int i17 = iA013 + 1;
                                if (iA003 > 0) {
                                    strSubstring3 = strA0J3.substring(i17, iA003);
                                    length2 = iA003 + 1;
                                } else {
                                    strSubstring3 = strA0J3.substring(i17);
                                    length2 = strA0J3.length();
                                }
                                if (strSubstring7.equals("entry_point")) {
                                    i16 |= 2;
                                    bundleA0E3 = A0E(bundleA0E3);
                                    bundleA0E3.putString("entry_point_val", strSubstring3);
                                } else if (strSubstring7.equals("ad_account_id")) {
                                    i16 |= 1;
                                    bundleA0E3 = A0E(bundleA0E3);
                                    bundleA0E3.putString("ad_account_id_val", strSubstring3);
                                } else {
                                    Bundle bundleA023 = C83593uQ.A02(strSubstring7, strSubstring3, bundle4);
                                    if (bundleA023 != null) {
                                        bundle4 = bundleA023;
                                    } else {
                                        z3 = true;
                                    }
                                }
                            } else {
                                Integer num = C0RG.A00;
                                if (C83593uQ.A07(num, i16, 0, 3, z3)) {
                                    intentA01 = C83593uQ.A00(context, bundleA0E3, c4uo, "com.facebook.payments.auth.dynamicdescriptor.DDExternalIntentActivity", str);
                                    if (intentA01 != null) {
                                        strA00 = "fbinternal://dynamic_descriptor/?ad_account_id={?ad_account_id_val}&entry_point={?entry_point_val}";
                                    }
                                } else if (C83593uQ.A07(num, i16, 0, 1, z3) && (intentA01 = C83593uQ.A00(context, bundleA0E3, c4uo, "com.facebook.payments.auth.dynamicdescriptor.DDExternalIntentActivity", str)) != null) {
                                    strA00 = "fbinternal://dynamic_descriptor?ad_account_id={?ad_account_id_val}";
                                }
                            }
                        }
                    }
                } else if (19 < i && cArr[19] == '?') {
                    i15 = 20;
                    i4 = i - i15;
                    String strA0J32 = AbstractC76803hP.A0J(cArr, i15, i4);
                    Bundle bundleA0E32 = null;
                    Bundle bundle42 = null;
                    length2 = 0;
                    int i162 = 0;
                    boolean z32 = false;
                    while (true) {
                        if (length2 < i4) {
                        }
                    }
                }
            }
            if ("http".equals(str2)) {
            }
            return A06(context, c4uo, str, str2, cArr, i);
        }
        if (c3 == 'f') {
            if (1 < i) {
                char c7 = cArr[1];
                if (c7 != 'o') {
                    if (c7 == 'x' && C83593uQ.A08("_cal/fb", cArr, 2) && (9 >= i ? (intentA01 = C83593uQ.A00(context, null, c4uo, "com.facebook.fxcal.helper.FxCalUrlHandlerForFacebookActivity", str)) != null : (intentA01 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.fxcal.helper.FxCalUrlHandlerForFacebookActivity", str, cArr, 9)) != null)) {
                        intentA01.putExtra("matched_pattern", "fbinternal://fx_cal/fb");
                        str7 = "PUBLIC";
                        intentA01.putExtra("access_scope", str7);
                        intentA01.putExtra("enforce_scope", true);
                        intentA01.putExtra("access_domains", "[]");
                        i2 = 248;
                    }
                } else if (C83593uQ.A08("a_native_playground", cArr, 2) && (21 >= i ? (intentA01 = C83593uQ.A00(context, null, c4uo, "com.meta.foa.demo.FbCommonFoaPlaygroundDeeplinkActivity", str)) != null : (intentA01 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.meta.foa.demo.FbCommonFoaPlaygroundDeeplinkActivity", str, cArr, 21)) != null)) {
                    strA00 = "fbinternal://foa_native_playground";
                    intentA01.putExtra("matched_pattern", strA00);
                    intentA01.putExtra("access_scope", "SAME_APP");
                    intentA01.putExtra("enforce_scope", true);
                    intentA01.putExtra("access_domains", "[]");
                    i2 = 248;
                }
            }
            if ("http".equals(str2)) {
            }
            return A06(context, c4uo, str, str2, cArr, i);
        }
        if (c3 == 's') {
            if (C83593uQ.A08("ome_native_raw_activity", cArr, 1)) {
                if (24 < i) {
                }
                intentA01.putExtra("enforce_scope", true);
                intentA01.putExtra("access_domains", "[]");
                i2 = 248;
            }
            if ("http".equals(str2)) {
            }
            return A06(context, c4uo, str, str2, cArr, i);
        }
        if (c3 == 'z') {
            if (C83593uQ.A08("ero_", cArr, 1) && 5 < i) {
                char c8 = cArr[5];
                if (c8 != 'e') {
                    if (c8 != 'f') {
                        if (c8 == 's' && 6 < i) {
                            char c9 = cArr[6];
                            if (c9 != 'e') {
                                if (c9 == 't' && C83593uQ.A08("atus", cArr, 7)) {
                                    if (11 < i) {
                                    }
                                    intentA01.putExtra("enforce_scope", true);
                                    intentA01.putExtra("access_domains", "[]");
                                    i2 = 248;
                                }
                            } else if (C83593uQ.A08("ttings", cArr, 7)) {
                                if (13 < i) {
                                }
                                intentA01.putExtra("enforce_scope", true);
                                intentA01.putExtra("access_domains", "[]");
                                i2 = 248;
                            }
                        }
                    } else if (C83593uQ.A08("lex_optin_", cArr, 6) && 16 < i) {
                        char c10 = cArr[16];
                        if (c10 != 'i') {
                            if (c10 == 'r' && C83593uQ.A08("econsider", cArr, 17)) {
                                if (26 < i) {
                                }
                                intentA01.putExtra("enforce_scope", true);
                                intentA01.putExtra("access_domains", "[]");
                                i2 = 248;
                            }
                        } else if (C83593uQ.A08("nterstitial_redesign", cArr, 17)) {
                            if (37 < i) {
                            }
                            intentA01.putExtra("enforce_scope", true);
                            intentA01.putExtra("access_domains", "[]");
                            i2 = 248;
                        }
                    }
                } else if (C83593uQ.A08("2e_tests", cArr, 6)) {
                    if (14 < i) {
                    }
                    intentA01.putExtra("enforce_scope", true);
                    intentA01.putExtra("access_domains", "[]");
                    i2 = 248;
                }
            }
            if ("http".equals(str2)) {
            }
            return A06(context, c4uo, str, str2, cArr, i);
        }
        if (c3 != 'm') {
            if (c3 == 'n' && C83593uQ.A08("otification_permission_system_dialog", cArr, 1)) {
                strA00 = "fbinternal://notification_permission_system_dialog";
                if (37 >= i) {
                }
            }
            if ("http".equals(str2)) {
                c = cArr[0];
                if (c == 'f') {
                }
            }
            return A06(context, c4uo, str, str2, cArr, i);
        }
        if (C83593uQ.A08("essaging/youtube/player", cArr, 1) && 24 < i) {
            int i18 = 25;
            char c11 = cArr[24];
            if (c11 != '/') {
                if (c11 == '?') {
                    i5 = i - i18;
                    String strA0J4 = AbstractC76803hP.A0J(cArr, i18, i5);
                    length3 = 0;
                    Bundle bundleA0E4 = null;
                    Bundle bundle5 = null;
                    int i19 = 0;
                    boolean z4 = false;
                    while (true) {
                        if (length3 < i5) {
                            int iA014 = A01(strA0J4, length3);
                            if (iA014 < 0) {
                                break;
                            }
                            String strSubstring8 = strA0J4.substring(length3, iA014);
                            int iA004 = A00(strA0J4, iA014);
                            int i20 = iA014 + 1;
                            if (iA004 > 0) {
                                strSubstring4 = strA0J4.substring(i20, iA004);
                                length3 = iA004 + 1;
                            } else {
                                strSubstring4 = strA0J4.substring(i20);
                                length3 = strA0J4.length();
                            }
                            if (strSubstring8.equals("is_shorts")) {
                                i19 |= 1;
                                bundleA0E4 = A0E(bundleA0E4);
                                bundleA0E4.putString("is_shorts", strSubstring4);
                            } else if (strSubstring8.equals(TraceFieldType.VideoId)) {
                                i19 |= 2;
                                bundleA0E4 = A0E(bundleA0E4);
                                bundleA0E4.putString(TraceFieldType.VideoId, strSubstring4);
                            } else {
                                Bundle bundleA024 = C83593uQ.A02(strSubstring8, strSubstring4, bundle5);
                                if (bundleA024 != null) {
                                    bundle5 = bundleA024;
                                } else {
                                    z4 = true;
                                }
                            }
                        } else if (C83593uQ.A07(C0RG.A00, i19, 3, 3, z4) && (intentA01 = C83593uQ.A00(context, bundleA0E4, c4uo, "com.facebook.messaging.xma.template.activity.youtube.GenericXmaYoutubePlayerScreenActivity", str)) != null) {
                            strA00 = "fbinternal://messaging/youtube/player?video_id={video_id}&is_shorts={is_shorts}";
                        }
                    }
                }
            } else if (25 < i && cArr[25] == '?') {
                i18 = 26;
                i5 = i - i18;
                String strA0J42 = AbstractC76803hP.A0J(cArr, i18, i5);
                length3 = 0;
                Bundle bundleA0E42 = null;
                Bundle bundle52 = null;
                int i192 = 0;
                boolean z42 = false;
                while (true) {
                    if (length3 < i5) {
                    }
                }
            }
        }
        if ("http".equals(str2)) {
        }
        return A06(context, c4uo, str, str2, cArr, i);
        intentA01.putExtra(str5, i2);
        String str8 = str6;
        intentA01.putExtra(str4, str8);
        intentA01.putExtra(str3, str8);
        return intentA01;
    }

    /* JADX WARN: Code restructure failed: missing block: B:1193:0x0857, code lost:
    
        r5.putExtra("matched_pattern", r2);
        r5.putExtra("access_scope", "PUBLIC");
        r5.putExtra("enforce_scope", true);
        r5.putExtra("access_domains", "[]");
        r30 = 248;
     */
    /* JADX WARN: Removed duplicated region for block: B:1148:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:1209:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:1235:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1239:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1255:0x08fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1266:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1268:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1275:0x019e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1307:0x034d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1312:0x0398 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1314:0x034a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1375:0x07b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1380:0x0801 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1382:0x07b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:790:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:890:0x031b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A06(Context context, C4UO c4uo, String str, String str2, char[] cArr, int i) {
        int i2;
        int length;
        Intent intentA00;
        String str3;
        String strSubstring;
        Bundle bundleA02;
        Bundle bundle;
        int[] iArrA09;
        String strSubstring2;
        String str4;
        int i3;
        String str5;
        Bundle bundle2;
        int[] iArrA092;
        String strSubstring3;
        String str6;
        Bundle bundle3;
        int[] iArrA093;
        String strSubstring4;
        String str7;
        Bundle bundle4;
        int[] iArrA094;
        String strSubstring5;
        String str8;
        String str9;
        int i4;
        int length2;
        String strSubstring6;
        Bundle bundleA022;
        Bundle bundle5;
        int[] iArrA095;
        String strSubstring7;
        String str10;
        int i5;
        int length3;
        String strSubstring8;
        Bundle bundleA023;
        int i6;
        int length4;
        String strSubstring9;
        Bundle bundle6;
        int[] iArrA096;
        String strSubstring10;
        Bundle bundleA024;
        Bundle bundleA0E = null;
        if ("https".equals(str2) && i > 0) {
            char c = cArr[0];
            String str11 = "PUBLIC";
            if (c != 'f') {
                if (c != 'm') {
                    if (c == 'w' && 1 < i) {
                        char c2 = cArr[1];
                        if (c2 != 'e') {
                            if (c2 == 'w' && C83593uQ.A08("w.", cArr, 2) && 4 < i) {
                                char c3 = cArr[4];
                                i3 = 248;
                                if (c3 != 'f') {
                                    if (c3 != 'i') {
                                        if (c3 == 'm' && C83593uQ.A08("essenger.com/", cArr, 5) && 18 < i) {
                                            char c4 = cArr[18];
                                            if (c4 != 'a') {
                                                if (c4 == 'p' && C83593uQ.A08("2p/opg/account/linked/", cArr, 19) && (iArrA096 = C83593uQ.A09((bundle6 = new Bundle(2)), "provider", cArr, 41)) != null) {
                                                    int i7 = iArrA096[0];
                                                    int i8 = iArrA096[1];
                                                    if (i8 < 1 || i8 > 3) {
                                                        throw C18O.A0V("Unexpected templateType: ", i8);
                                                    }
                                                    bundle6.putString("provider", AbstractC76803hP.A0J(cArr, 41, i7 - 41));
                                                    if (i > i7) {
                                                        int i9 = i7 + 1;
                                                        char c5 = cArr[i7];
                                                        if (c5 == '/') {
                                                            c5 = cArr[i9];
                                                            i9++;
                                                        }
                                                        if (c5 == '?') {
                                                            int i10 = i - i9;
                                                            String strA0J = AbstractC76803hP.A0J(cArr, i9, i10);
                                                            int length5 = 0;
                                                            int i11 = 0;
                                                            boolean z = false;
                                                            while (true) {
                                                                if (length5 < i10) {
                                                                    int iA01 = A01(strA0J, length5);
                                                                    if (iA01 >= 0) {
                                                                        String strSubstring11 = strA0J.substring(length5, iA01);
                                                                        int iA00 = A00(strA0J, iA01);
                                                                        int i12 = iA01 + 1;
                                                                        if (iA00 > 0) {
                                                                            strSubstring10 = strA0J.substring(i12, iA00);
                                                                            length5 = iA00 + 1;
                                                                        } else {
                                                                            strSubstring10 = strA0J.substring(i12);
                                                                            length5 = strA0J.length();
                                                                        }
                                                                        switch (strSubstring11.hashCode()) {
                                                                            case 3059181:
                                                                                if (!strSubstring11.equals("code")) {
                                                                                    bundleA024 = C83593uQ.A02(strSubstring11, strSubstring10, bundleA0E);
                                                                                    if (bundleA024 != null) {
                                                                                        z = true;
                                                                                        break;
                                                                                    } else {
                                                                                        bundleA0E = bundleA024;
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    i11 |= 1;
                                                                                    bundle6.putString("code", strSubstring10);
                                                                                    break;
                                                                                }
                                                                            case 109264468:
                                                                                if (strSubstring11.equals("scope")) {
                                                                                    i11 |= 2;
                                                                                    bundle6.putString("scope", strSubstring10);
                                                                                    break;
                                                                                } else {
                                                                                    bundleA024 = C83593uQ.A02(strSubstring11, strSubstring10, bundleA0E);
                                                                                    if (bundleA024 != null) {
                                                                                    }
                                                                                }
                                                                                break;
                                                                            case 109757585:
                                                                                if (strSubstring11.equals("state")) {
                                                                                    i11 |= 4;
                                                                                    bundle6.putString("state", strSubstring10);
                                                                                    break;
                                                                                } else {
                                                                                    bundleA024 = C83593uQ.A02(strSubstring11, strSubstring10, bundleA0E);
                                                                                    if (bundleA024 != null) {
                                                                                    }
                                                                                }
                                                                                break;
                                                                            default:
                                                                                bundleA024 = C83593uQ.A02(strSubstring11, strSubstring10, bundleA0E);
                                                                                if (bundleA024 != null) {
                                                                                }
                                                                                break;
                                                                        }
                                                                    }
                                                                } else {
                                                                    str5 = (C83593uQ.A07(C0RG.A0C, i11, 7, 7, z) && (intentA00 = C83593uQ.A00(context, bundle6, c4uo, "com.facebook.payments.p2p.messenger.opg.P2pOpgUniversalLinkHandler", str)) != null) ? "https://www.messenger.com/p2p/opg/account/linked/{provider}?code={code}&scope={scope}&state={state}" : "https://familycenter.messenger.com";
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (C83593uQ.A08("ccount_link_auth", cArr, 19) && 35 < i) {
                                                int i13 = 36;
                                                char c6 = cArr[35];
                                                if (c6 != '/') {
                                                    if (c6 == '?') {
                                                        i6 = i - i13;
                                                        String strA0J2 = AbstractC76803hP.A0J(cArr, i13, i6);
                                                        Bundle bundle7 = null;
                                                        length4 = 0;
                                                        int i14 = 0;
                                                        boolean z2 = false;
                                                        while (true) {
                                                            if (length4 < i6) {
                                                                int iA012 = A01(strA0J2, length4);
                                                                if (iA012 < 0) {
                                                                    break;
                                                                }
                                                                String strSubstring12 = strA0J2.substring(length4, iA012);
                                                                int iA002 = A00(strA0J2, iA012);
                                                                int i15 = iA012 + 1;
                                                                if (iA002 > 0) {
                                                                    strSubstring9 = strA0J2.substring(i15, iA002);
                                                                    length4 = iA002 + 1;
                                                                } else {
                                                                    strSubstring9 = strA0J2.substring(i15);
                                                                    length4 = strA0J2.length();
                                                                }
                                                                if (strSubstring12.equals("blob")) {
                                                                    i14 |= 1;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    bundleA0E.putString("blob", strSubstring9);
                                                                } else if (strSubstring12.equals("token")) {
                                                                    i14 |= 2;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    bundleA0E.putString("token", strSubstring9);
                                                                } else {
                                                                    Bundle bundleA025 = C83593uQ.A02(strSubstring12, strSubstring9, bundle7);
                                                                    if (bundleA025 != null) {
                                                                        bundle7 = bundleA025;
                                                                    } else {
                                                                        z2 = true;
                                                                    }
                                                                }
                                                            } else if (A0L(i14, 0, 3, z2) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.fx.fetchwebauthdata.FxMsgrFetchWebAuthDataActivity", str)) != null) {
                                                                intentA00.putExtra("matched_pattern", "https://www.messenger.com/account_link_auth?token={?token}&blob={?blob}");
                                                                str11 = "SAME_APP";
                                                            }
                                                        }
                                                    }
                                                } else if (36 < i && cArr[36] == '?') {
                                                    i13 = 37;
                                                    i6 = i - i13;
                                                    String strA0J22 = AbstractC76803hP.A0J(cArr, i13, i6);
                                                    Bundle bundle72 = null;
                                                    length4 = 0;
                                                    int i142 = 0;
                                                    boolean z22 = false;
                                                    while (true) {
                                                        if (length4 < i6) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("nstagram.com/shop_pay_did_finish", cArr, 5)) {
                                        if (37 < i) {
                                            int i16 = 38;
                                            char c7 = cArr[37];
                                            if (c7 != '/') {
                                                if (c7 == '?') {
                                                    i5 = i - i16;
                                                    String strA0J3 = AbstractC76803hP.A0J(cArr, i16, i5);
                                                    Bundle bundle8 = null;
                                                    length3 = 0;
                                                    int i17 = 0;
                                                    boolean z3 = false;
                                                    while (true) {
                                                        if (length3 >= i5) {
                                                            int iA013 = A01(strA0J3, length3);
                                                            if (iA013 >= 0) {
                                                                String strSubstring13 = strA0J3.substring(length3, iA013);
                                                                int iA003 = A00(strA0J3, iA013);
                                                                int i18 = iA013 + 1;
                                                                if (iA003 > 0) {
                                                                    strSubstring8 = strA0J3.substring(i18, iA003);
                                                                    length3 = iA003 + 1;
                                                                } else {
                                                                    strSubstring8 = strA0J3.substring(i18);
                                                                    length3 = strA0J3.length();
                                                                }
                                                                String str12 = "status";
                                                                switch (strSubstring13.hashCode()) {
                                                                    case -892481550:
                                                                        if (!strSubstring13.equals("status")) {
                                                                            bundleA023 = C83593uQ.A02(strSubstring13, strSubstring8, bundle8);
                                                                            if (bundleA023 == null) {
                                                                                z3 = true;
                                                                                break;
                                                                            } else {
                                                                                bundle8 = bundleA023;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            i17 |= 32;
                                                                            bundleA0E = A0E(bundleA0E);
                                                                            bundleA0E.putString(str12, strSubstring8);
                                                                            break;
                                                                        }
                                                                    case 3059181:
                                                                        if (strSubstring13.equals("code")) {
                                                                            i17 |= 1;
                                                                            bundleA0E = A0E(bundleA0E);
                                                                            bundleA0E.putString("code", strSubstring8);
                                                                            break;
                                                                        } else {
                                                                            bundleA023 = C83593uQ.A02(strSubstring13, strSubstring8, bundle8);
                                                                            if (bundleA023 == null) {
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 109757585:
                                                                        if (strSubstring13.equals("state")) {
                                                                            i17 |= 16;
                                                                            bundleA0E = A0E(bundleA0E);
                                                                            bundleA0E.putString("state", strSubstring8);
                                                                            break;
                                                                        } else {
                                                                            bundleA023 = C83593uQ.A02(strSubstring13, strSubstring8, bundle8);
                                                                            if (bundleA023 == null) {
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 395622962:
                                                                        if (strSubstring13.equals("error_source")) {
                                                                            i17 |= 4;
                                                                            bundleA0E = A0E(bundleA0E);
                                                                            bundleA0E.putString("error_source", strSubstring8);
                                                                            break;
                                                                        } else {
                                                                            bundleA023 = C83593uQ.A02(strSubstring13, strSubstring8, bundle8);
                                                                            if (bundleA023 == null) {
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 1635686852:
                                                                        if (strSubstring13.equals(TraceFieldType.ErrorCode)) {
                                                                            i17 |= 2;
                                                                            bundleA0E = A0E(bundleA0E);
                                                                            str12 = TraceFieldType.ErrorCode;
                                                                            bundleA0E.putString(str12, strSubstring8);
                                                                            break;
                                                                        } else {
                                                                            bundleA023 = C83593uQ.A02(strSubstring13, strSubstring8, bundle8);
                                                                            if (bundleA023 == null) {
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 1661853540:
                                                                        if (strSubstring13.equals("session_id")) {
                                                                            i17 |= 8;
                                                                            bundleA0E = A0E(bundleA0E);
                                                                            str12 = "session_id";
                                                                            bundleA0E.putString(str12, strSubstring8);
                                                                            break;
                                                                        } else {
                                                                            bundleA023 = C83593uQ.A02(strSubstring13, strSubstring8, bundle8);
                                                                            if (bundleA023 == null) {
                                                                            }
                                                                        }
                                                                        break;
                                                                    default:
                                                                        bundleA023 = C83593uQ.A02(strSubstring13, strSubstring8, bundle8);
                                                                        if (bundleA023 == null) {
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        } else if (A0L(i17, 0, 63, z3) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.instagram.fbpay.shoppay.IGShopPayCustomTabsActivity", str)) != null) {
                                                            str9 = "https://www.instagram.com/shop_pay_did_finish?status={?status}&error_code={?error_code}&error_source={?error_source}&session_id={?session_id}&state={?state}&code={?code}";
                                                        }
                                                    }
                                                }
                                            } else if (38 < i && cArr[38] == '?') {
                                                i16 = 39;
                                                i5 = i - i16;
                                                String strA0J32 = AbstractC76803hP.A0J(cArr, i16, i5);
                                                Bundle bundle82 = null;
                                                length3 = 0;
                                                int i172 = 0;
                                                boolean z32 = false;
                                                while (true) {
                                                    if (length3 >= i5) {
                                                    }
                                                }
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.instagram.fbpay.shoppay.IGShopPayCustomTabsActivity", str);
                                            if (intentA00 != null) {
                                                str9 = "https://www.instagram.com/shop_pay_did_finish";
                                                intentA00.putExtra("matched_pattern", str9);
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("acebook.com/", cArr, 5) && 17 < i) {
                                    char c8 = cArr[17];
                                    if (c8 != 'm') {
                                        if (c8 != 'o') {
                                            if (c8 == 'p' && C83593uQ.A08("referred_businesses/link_account/", cArr, 18) && (iArrA095 = C83593uQ.A09((bundle5 = new Bundle(2)), "consent_flow_name", cArr, 51)) != null) {
                                                int length6 = 0;
                                                int i19 = iArrA095[0];
                                                int i20 = iArrA095[1];
                                                if (i20 < 1 || i20 > 3) {
                                                    throw C18O.A0V("Unexpected templateType: ", i20);
                                                }
                                                bundle5.putString("consent_flow_name", AbstractC76803hP.A0J(cArr, 51, i19 - 51));
                                                if (i > i19) {
                                                    int i21 = i19 + 1;
                                                    char c9 = cArr[i19];
                                                    if (c9 == '/') {
                                                        c9 = cArr[i21];
                                                        i21++;
                                                    }
                                                    if (c9 == '?') {
                                                        int i22 = i - i21;
                                                        String strA0J4 = AbstractC76803hP.A0J(cArr, i21, i22);
                                                        int i23 = 0;
                                                        boolean z4 = false;
                                                        while (true) {
                                                            if (length6 < i22) {
                                                                int iA014 = A01(strA0J4, length6);
                                                                if (iA014 < 0) {
                                                                    break;
                                                                }
                                                                String strSubstring14 = strA0J4.substring(length6, iA014);
                                                                int iA004 = A00(strA0J4, iA014);
                                                                int i24 = iA014 + 1;
                                                                if (iA004 > 0) {
                                                                    strSubstring7 = strA0J4.substring(i24, iA004);
                                                                    length6 = iA004 + 1;
                                                                } else {
                                                                    strSubstring7 = strA0J4.substring(i24);
                                                                    length6 = strA0J4.length();
                                                                }
                                                                if (strSubstring14.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                                                    i23 |= 2;
                                                                    str10 = "partnership_name";
                                                                } else {
                                                                    str10 = "extra_params";
                                                                    if (strSubstring14.equals("extra_params")) {
                                                                        i23 |= 1;
                                                                    } else {
                                                                        Bundle bundleA026 = C83593uQ.A02(strSubstring14, strSubstring7, bundleA0E);
                                                                        if (bundleA026 != null) {
                                                                            bundleA0E = bundleA026;
                                                                        } else {
                                                                            z4 = true;
                                                                        }
                                                                    }
                                                                }
                                                                bundle5.putString(str10, strSubstring7);
                                                            } else if (A0L(i23, 2, 3, z4) && (intentA00 = C83593uQ.A00(context, bundle5, c4uo, "com.facebook.bwpclientauthmanager.SingleEntryPointAuthenticationActivity", str)) != null) {
                                                                str9 = "https://www.facebook.com/preferred_businesses/link_account/{consent_flow_name}?source={partnership_name}&extra_params={?extra_params}";
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("auth_account_linking_mobile/login_redirect", cArr, 18) && 60 < i) {
                                            int i25 = 61;
                                            char c10 = cArr[60];
                                            if (c10 != '/') {
                                                if (c10 == '?') {
                                                    i4 = i - i25;
                                                    String strA0J5 = AbstractC76803hP.A0J(cArr, i25, i4);
                                                    Bundle bundle9 = null;
                                                    length2 = 0;
                                                    int i26 = 0;
                                                    boolean z5 = false;
                                                    while (true) {
                                                        if (length2 >= i4) {
                                                            int iA015 = A01(strA0J5, length2);
                                                            if (iA015 >= 0) {
                                                                String strSubstring15 = strA0J5.substring(length2, iA015);
                                                                int iA005 = A00(strA0J5, iA015);
                                                                int i27 = iA015 + 1;
                                                                if (iA005 > 0) {
                                                                    strSubstring6 = strA0J5.substring(i27, iA005);
                                                                    length2 = iA005 + 1;
                                                                } else {
                                                                    strSubstring6 = strA0J5.substring(i27);
                                                                    length2 = strA0J5.length();
                                                                }
                                                                switch (strSubstring15.hashCode()) {
                                                                    case 3059181:
                                                                        if (!strSubstring15.equals("code")) {
                                                                            bundleA022 = C83593uQ.A02(strSubstring15, strSubstring6, bundle9);
                                                                            if (bundleA022 == null) {
                                                                                z5 = true;
                                                                                break;
                                                                            } else {
                                                                                bundle9 = bundleA022;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            i26 |= 2;
                                                                            bundleA0E = A0E(bundleA0E);
                                                                            bundleA0E.putString("code", strSubstring6);
                                                                            break;
                                                                        }
                                                                    case 96784904:
                                                                        if (strSubstring15.equals("error")) {
                                                                            i26 |= 1;
                                                                            bundleA0E = A0E(bundleA0E);
                                                                            bundleA0E.putString("error", strSubstring6);
                                                                            break;
                                                                        } else {
                                                                            bundleA022 = C83593uQ.A02(strSubstring15, strSubstring6, bundle9);
                                                                            if (bundleA022 == null) {
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 109757585:
                                                                        if (strSubstring15.equals("state")) {
                                                                            i26 |= 4;
                                                                            bundleA0E = A0E(bundleA0E);
                                                                            bundleA0E.putString("state", strSubstring6);
                                                                            break;
                                                                        } else {
                                                                            bundleA022 = C83593uQ.A02(strSubstring15, strSubstring6, bundle9);
                                                                            if (bundleA022 == null) {
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2009646040:
                                                                        if (strSubstring15.equals("savetocart")) {
                                                                            i26 |= 8;
                                                                            bundleA0E = A0E(bundleA0E);
                                                                            bundleA0E.putString("savetocart", strSubstring6);
                                                                            break;
                                                                        } else {
                                                                            bundleA022 = C83593uQ.A02(strSubstring15, strSubstring6, bundle9);
                                                                            if (bundleA022 == null) {
                                                                            }
                                                                        }
                                                                        break;
                                                                    default:
                                                                        bundleA022 = C83593uQ.A02(strSubstring15, strSubstring6, bundle9);
                                                                        if (bundleA022 == null) {
                                                                        }
                                                                        break;
                                                                }
                                                            }
                                                        } else {
                                                            Integer num = C0RG.A0C;
                                                            if (C83593uQ.A07(num, i26, 0, 14, z5)) {
                                                                intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.fboauthaccountlinking.FbOAuthAccountLinkingActivity", str);
                                                                if (intentA00 != null) {
                                                                    str9 = "https://www.facebook.com/oauth_account_linking_mobile/login_redirect?state={?state}&code={?code}&savetocart={?savetocart}";
                                                                }
                                                            } else if (C83593uQ.A07(num, i26, 0, 6, z5)) {
                                                                intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.fboauthaccountlinking.FbOAuthAccountLinkingActivity", str);
                                                                if (intentA00 != null) {
                                                                    str9 = "https://www.facebook.com/oauth_account_linking_mobile/login_redirect?code={?code}&state={?state}";
                                                                }
                                                            } else if (C83593uQ.A07(num, i26, 0, 1, z5) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.fboauthaccountlinking.FbOAuthAccountLinkingActivity", str)) != null) {
                                                                str9 = "https://www.facebook.com/oauth_account_linking_mobile/login_redirect?error={?error}";
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (61 < i && cArr[61] == '?') {
                                                i25 = 62;
                                                i4 = i - i25;
                                                String strA0J52 = AbstractC76803hP.A0J(cArr, i25, i4);
                                                Bundle bundle92 = null;
                                                length2 = 0;
                                                int i262 = 0;
                                                boolean z52 = false;
                                                while (true) {
                                                    if (length2 >= i4) {
                                                    }
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("obile_center", cArr, 18)) {
                                        intentA00 = 30 < i ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.zero.settings.MobileCenterURLHandler", str, cArr, 30) : C83593uQ.A00(context, null, c4uo, "com.facebook.zero.settings.MobileCenterURLHandler", str);
                                        if (intentA00 != null) {
                                            str9 = "https://www.facebook.com/mobile_center";
                                            intentA00.putExtra("matched_pattern", str9);
                                        }
                                    }
                                }
                                intentA00.putExtra("access_scope", str11);
                                intentA00.putExtra("enforce_scope", true);
                                intentA00.putExtra("access_domains", "[]");
                            }
                        } else if (C83593uQ.A08("b.facebook.com/preferred_businesses/link_account/", cArr, 2) && (iArrA094 = C83593uQ.A09((bundle4 = new Bundle(2)), "consent_flow_name", cArr, 51)) != null) {
                            int length7 = 0;
                            int i28 = iArrA094[0];
                            int i29 = iArrA094[1];
                            if (i29 < 1 || i29 > 3) {
                                throw C18O.A0V("Unexpected templateType: ", i29);
                            }
                            bundle4.putString("consent_flow_name", AbstractC76803hP.A0J(cArr, 51, i28 - 51));
                            if (i > i28) {
                                int i30 = i28 + 1;
                                char c11 = cArr[i28];
                                if (c11 == '/') {
                                    c11 = cArr[i30];
                                    i30++;
                                }
                                if (c11 == '?') {
                                    int i31 = i - i30;
                                    String strA0J6 = AbstractC76803hP.A0J(cArr, i30, i31);
                                    int i32 = 0;
                                    boolean z6 = false;
                                    while (true) {
                                        if (length7 < i31) {
                                            int iA016 = A01(strA0J6, length7);
                                            if (iA016 < 0) {
                                                break;
                                            }
                                            String strSubstring16 = strA0J6.substring(length7, iA016);
                                            int iA006 = A00(strA0J6, iA016);
                                            int i33 = iA016 + 1;
                                            if (iA006 > 0) {
                                                strSubstring5 = strA0J6.substring(i33, iA006);
                                                length7 = iA006 + 1;
                                            } else {
                                                strSubstring5 = strA0J6.substring(i33);
                                                length7 = strA0J6.length();
                                            }
                                            if (strSubstring16.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                                i32 |= 2;
                                                str8 = "partnership_name";
                                            } else {
                                                str8 = "extra_params";
                                                if (strSubstring16.equals("extra_params")) {
                                                    i32 |= 1;
                                                } else {
                                                    Bundle bundleA027 = C83593uQ.A02(strSubstring16, strSubstring5, bundleA0E);
                                                    if (bundleA027 != null) {
                                                        bundleA0E = bundleA027;
                                                    } else {
                                                        z6 = true;
                                                    }
                                                }
                                            }
                                            bundle4.putString(str8, strSubstring5);
                                        } else if (A0L(i32, 2, 3, z6) && (intentA00 = C83593uQ.A00(context, bundle4, c4uo, "com.facebook.bwpclientauthmanager.SingleEntryPointAuthenticationActivity", str)) != null) {
                                            str3 = "https://web.facebook.com/preferred_businesses/link_account/{consent_flow_name}?source={partnership_name}&extra_params={?extra_params}";
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (1 < i) {
                    char c12 = cArr[1];
                    if (c12 != '.') {
                        if (c12 == 'o' && C83593uQ.A08("bile.facebook.com/preferred_businesses/link_account/", cArr, 2) && (iArrA093 = C83593uQ.A09((bundle3 = new Bundle(2)), "consent_flow_name", cArr, 54)) != null) {
                            int length8 = 0;
                            int i34 = iArrA093[0];
                            int i35 = iArrA093[1];
                            if (i35 < 1 || i35 > 3) {
                                throw C18O.A0V("Unexpected templateType: ", i35);
                            }
                            bundle3.putString("consent_flow_name", AbstractC76803hP.A0J(cArr, 54, i34 - 54));
                            if (i > i34) {
                                int i36 = i34 + 1;
                                char c13 = cArr[i34];
                                if (c13 == '/') {
                                    c13 = cArr[i36];
                                    i36++;
                                }
                                if (c13 == '?') {
                                    int i37 = i - i36;
                                    String strA0J7 = AbstractC76803hP.A0J(cArr, i36, i37);
                                    int i38 = 0;
                                    boolean z7 = false;
                                    while (true) {
                                        if (length8 < i37) {
                                            int iA017 = A01(strA0J7, length8);
                                            if (iA017 < 0) {
                                                break;
                                            }
                                            String strSubstring17 = strA0J7.substring(length8, iA017);
                                            int iA007 = A00(strA0J7, iA017);
                                            int i39 = iA017 + 1;
                                            if (iA007 > 0) {
                                                strSubstring4 = strA0J7.substring(i39, iA007);
                                                length8 = iA007 + 1;
                                            } else {
                                                strSubstring4 = strA0J7.substring(i39);
                                                length8 = strA0J7.length();
                                            }
                                            if (strSubstring17.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                                i38 |= 2;
                                                str7 = "partnership_name";
                                            } else {
                                                str7 = "extra_params";
                                                if (strSubstring17.equals("extra_params")) {
                                                    i38 |= 1;
                                                } else {
                                                    Bundle bundleA028 = C83593uQ.A02(strSubstring17, strSubstring4, bundleA0E);
                                                    if (bundleA028 != null) {
                                                        bundleA0E = bundleA028;
                                                    } else {
                                                        z7 = true;
                                                    }
                                                }
                                            }
                                            bundle3.putString(str7, strSubstring4);
                                        } else if (A0L(i38, 2, 3, z7) && (intentA00 = C83593uQ.A00(context, bundle3, c4uo, "com.facebook.bwpclientauthmanager.SingleEntryPointAuthenticationActivity", str)) != null) {
                                            str3 = "https://mobile.facebook.com/preferred_businesses/link_account/{consent_flow_name}?source={partnership_name}&extra_params={?extra_params}";
                                        }
                                    }
                                }
                            }
                        }
                    } else if (C83593uQ.A08("facebook.com/preferred_businesses/link_account/", cArr, 2) && (iArrA092 = C83593uQ.A09((bundle2 = new Bundle(2)), "consent_flow_name", cArr, 49)) != null) {
                        int length9 = 0;
                        int i40 = iArrA092[0];
                        int i41 = iArrA092[1];
                        if (i41 < 1 || i41 > 3) {
                            throw C18O.A0V("Unexpected templateType: ", i41);
                        }
                        bundle2.putString("consent_flow_name", AbstractC76803hP.A0J(cArr, 49, i40 - 49));
                        if (i > i40) {
                            int i42 = i40 + 1;
                            char c14 = cArr[i40];
                            if (c14 == '/') {
                                c14 = cArr[i42];
                                i42++;
                            }
                            if (c14 == '?') {
                                int i43 = i - i42;
                                String strA0J8 = AbstractC76803hP.A0J(cArr, i42, i43);
                                int i44 = 0;
                                boolean z8 = false;
                                while (true) {
                                    if (length9 < i43) {
                                        int iA018 = A01(strA0J8, length9);
                                        if (iA018 < 0) {
                                            break;
                                        }
                                        String strSubstring18 = strA0J8.substring(length9, iA018);
                                        int iA008 = A00(strA0J8, iA018);
                                        int i45 = iA018 + 1;
                                        if (iA008 > 0) {
                                            strSubstring3 = strA0J8.substring(i45, iA008);
                                            length9 = iA008 + 1;
                                        } else {
                                            strSubstring3 = strA0J8.substring(i45);
                                            length9 = strA0J8.length();
                                        }
                                        if (strSubstring18.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                            i44 |= 2;
                                            str6 = "partnership_name";
                                        } else {
                                            str6 = "extra_params";
                                            if (strSubstring18.equals("extra_params")) {
                                                i44 |= 1;
                                            } else {
                                                Bundle bundleA029 = C83593uQ.A02(strSubstring18, strSubstring3, bundleA0E);
                                                if (bundleA029 != null) {
                                                    bundleA0E = bundleA029;
                                                } else {
                                                    z8 = true;
                                                }
                                            }
                                        }
                                        bundle2.putString(str6, strSubstring3);
                                    } else if (A0L(i44, 2, 3, z8) && (intentA00 = C83593uQ.A00(context, bundle2, c4uo, "com.facebook.bwpclientauthmanager.SingleEntryPointAuthenticationActivity", str)) != null) {
                                        str3 = "https://m.facebook.com/preferred_businesses/link_account/{consent_flow_name}?source={partnership_name}&extra_params={?extra_params}";
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (1 < i && cArr[1] == 'a' && 2 < i) {
                char c15 = cArr[2];
                if (c15 != 'c') {
                    if (c15 == 'm' && C83593uQ.A08("ilycenter.messenger.com", cArr, 3)) {
                        if (26 < i) {
                            Intent intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.familycenter.intent.FamilyCenterIntentHandler", str, cArr, 26);
                            if (intentA01 != null) {
                                intentA01.putExtra("matched_pattern", "https://familycenter.messenger.com");
                                intentA01.putExtra("access_scope", "PUBLIC");
                                intentA01.putExtra("enforce_scope", true);
                                intentA01.putExtra("access_domains", "[]");
                                A0G(intentA01);
                                return intentA01;
                            }
                        } else {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.familycenter.intent.FamilyCenterIntentHandler", str);
                            if (intentA00 != null) {
                                intentA00.putExtra("matched_pattern", str5);
                                intentA00.putExtra("access_scope", "PUBLIC");
                                intentA00.putExtra("enforce_scope", true);
                                intentA00.putExtra("access_domains", "[]");
                                i3 = 1166;
                            }
                        }
                    }
                } else if (C83593uQ.A08("ebook.com/", cArr, 3) && 13 < i) {
                    char c16 = cArr[13];
                    if (c16 != 'o') {
                        if (c16 == 'p' && C83593uQ.A08("referred_businesses/link_account/", cArr, 14) && (iArrA09 = C83593uQ.A09((bundle = new Bundle(2)), "consent_flow_name", cArr, 47)) != null) {
                            int length10 = 0;
                            int i46 = iArrA09[0];
                            int i47 = iArrA09[1];
                            if (i47 < 1 || i47 > 3) {
                                throw C18O.A0V("Unexpected templateType: ", i47);
                            }
                            bundle.putString("consent_flow_name", AbstractC76803hP.A0J(cArr, 47, i46 - 47));
                            if (i > i46) {
                                int i48 = i46 + 1;
                                char c17 = cArr[i46];
                                if (c17 == '/') {
                                    c17 = cArr[i48];
                                    i48++;
                                }
                                if (c17 == '?') {
                                    int i49 = i - i48;
                                    String strA0J9 = AbstractC76803hP.A0J(cArr, i48, i49);
                                    int i50 = 0;
                                    boolean z9 = false;
                                    while (true) {
                                        if (length10 < i49) {
                                            int iA019 = A01(strA0J9, length10);
                                            if (iA019 < 0) {
                                                break;
                                            }
                                            String strSubstring19 = strA0J9.substring(length10, iA019);
                                            int iA009 = A00(strA0J9, iA019);
                                            int i51 = iA019 + 1;
                                            if (iA009 > 0) {
                                                strSubstring2 = strA0J9.substring(i51, iA009);
                                                length10 = iA009 + 1;
                                            } else {
                                                strSubstring2 = strA0J9.substring(i51);
                                                length10 = strA0J9.length();
                                            }
                                            if (strSubstring19.equals(Property.SYMBOL_Z_ORDER_SOURCE)) {
                                                i50 |= 2;
                                                str4 = "partnership_name";
                                            } else {
                                                str4 = "extra_params";
                                                if (strSubstring19.equals("extra_params")) {
                                                    i50 |= 1;
                                                } else {
                                                    Bundle bundleA0210 = C83593uQ.A02(strSubstring19, strSubstring2, bundleA0E);
                                                    if (bundleA0210 != null) {
                                                        bundleA0E = bundleA0210;
                                                    } else {
                                                        z9 = true;
                                                    }
                                                }
                                            }
                                            bundle.putString(str4, strSubstring2);
                                        } else if (A0L(i50, 2, 3, z9) && (intentA00 = C83593uQ.A00(context, bundle, c4uo, "com.facebook.bwpclientauthmanager.SingleEntryPointAuthenticationActivity", str)) != null) {
                                            str3 = "https://facebook.com/preferred_businesses/link_account/{consent_flow_name}?source={partnership_name}&extra_params={?extra_params}";
                                        }
                                    }
                                }
                            }
                        }
                    } else if (C83593uQ.A08("auth_account_linking_mobile/login_redirect", cArr, 14) && 56 < i) {
                        int i52 = 57;
                        char c18 = cArr[56];
                        if (c18 != '/') {
                            if (c18 == '?') {
                                i2 = i - i52;
                                String strA0J10 = AbstractC76803hP.A0J(cArr, i52, i2);
                                Bundle bundle10 = null;
                                length = 0;
                                int i53 = 0;
                                boolean z10 = false;
                                while (true) {
                                    if (length >= i2) {
                                        int iA0110 = A01(strA0J10, length);
                                        if (iA0110 >= 0) {
                                            String strSubstring20 = strA0J10.substring(length, iA0110);
                                            int iA0010 = A00(strA0J10, iA0110);
                                            int i54 = iA0110 + 1;
                                            if (iA0010 > 0) {
                                                strSubstring = strA0J10.substring(i54, iA0010);
                                                length = iA0010 + 1;
                                            } else {
                                                strSubstring = strA0J10.substring(i54);
                                                length = strA0J10.length();
                                            }
                                            String str13 = "code";
                                            switch (strSubstring20.hashCode()) {
                                                case 3059181:
                                                    if (!strSubstring20.equals("code")) {
                                                        bundleA02 = C83593uQ.A02(strSubstring20, strSubstring, bundle10);
                                                        if (bundleA02 == null) {
                                                            z10 = true;
                                                            break;
                                                        } else {
                                                            bundle10 = bundleA02;
                                                            break;
                                                        }
                                                    } else {
                                                        i53 |= 2;
                                                        bundleA0E = A0E(bundleA0E);
                                                        bundleA0E.putString(str13, strSubstring);
                                                        break;
                                                    }
                                                case 96784904:
                                                    if (strSubstring20.equals("error")) {
                                                        i53 |= 1;
                                                        bundleA0E = A0E(bundleA0E);
                                                        bundleA0E.putString("error", strSubstring);
                                                        break;
                                                    } else {
                                                        bundleA02 = C83593uQ.A02(strSubstring20, strSubstring, bundle10);
                                                        if (bundleA02 == null) {
                                                        }
                                                    }
                                                    break;
                                                case 109757585:
                                                    if (strSubstring20.equals("state")) {
                                                        i53 |= 4;
                                                        bundleA0E = A0E(bundleA0E);
                                                        bundleA0E.putString("state", strSubstring);
                                                        break;
                                                    } else {
                                                        bundleA02 = C83593uQ.A02(strSubstring20, strSubstring, bundle10);
                                                        if (bundleA02 == null) {
                                                        }
                                                    }
                                                    break;
                                                case 2009646040:
                                                    if (strSubstring20.equals("savetocart")) {
                                                        i53 |= 8;
                                                        bundleA0E = A0E(bundleA0E);
                                                        str13 = "savetocart";
                                                        bundleA0E.putString(str13, strSubstring);
                                                        break;
                                                    } else {
                                                        bundleA02 = C83593uQ.A02(strSubstring20, strSubstring, bundle10);
                                                        if (bundleA02 == null) {
                                                        }
                                                    }
                                                    break;
                                                default:
                                                    bundleA02 = C83593uQ.A02(strSubstring20, strSubstring, bundle10);
                                                    if (bundleA02 == null) {
                                                    }
                                                    break;
                                            }
                                        }
                                    } else {
                                        Integer num2 = C0RG.A0C;
                                        if (C83593uQ.A07(num2, i53, 0, 14, z10)) {
                                            intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.fboauthaccountlinking.FbOAuthAccountLinkingActivity", str);
                                            if (intentA00 != null) {
                                                str3 = "https://facebook.com/oauth_account_linking_mobile/login_redirect?state={?state}&code={?code}&savetocart={?savetocart}";
                                            }
                                        } else if (C83593uQ.A07(num2, i53, 0, 6, z10)) {
                                            intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.fboauthaccountlinking.FbOAuthAccountLinkingActivity", str);
                                            if (intentA00 != null) {
                                                str3 = "https://facebook.com/oauth_account_linking_mobile/login_redirect?code={?code}&state={?state}";
                                            }
                                        } else if (C83593uQ.A07(num2, i53, 0, 1, z10) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.fboauthaccountlinking.FbOAuthAccountLinkingActivity", str)) != null) {
                                            str3 = "https://facebook.com/oauth_account_linking_mobile/login_redirect?error={?error}";
                                        }
                                    }
                                }
                            }
                        } else if (57 < i && cArr[57] == '?') {
                            i52 = 58;
                            i2 = i - i52;
                            String strA0J102 = AbstractC76803hP.A0J(cArr, i52, i2);
                            Bundle bundle102 = null;
                            length = 0;
                            int i532 = 0;
                            boolean z102 = false;
                            while (true) {
                                if (length >= i2) {
                                }
                            }
                        }
                    }
                }
            }
            intentA00.putExtra("fragment_type", i3);
            intentA00.putExtra("access_fbpermissions", "[]");
            intentA00.putExtra("app_set", "[]");
            return intentA00;
        }
        return A07(context, c4uo, str, str2, cArr, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:1394:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:1522:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:1710:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:2148:0x0ca0  */
    /* JADX WARN: Removed duplicated region for block: B:2403:0x10a1  */
    /* JADX WARN: Removed duplicated region for block: B:2594:0x13cc  */
    /* JADX WARN: Removed duplicated region for block: B:2628:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2630:0x00be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2632:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2655:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2665:0x0605 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2678:0x0cdc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2688:0x1110 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2690:0x10d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2694:0x10d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2708:0x1449 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2710:0x13fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2715:0x13fb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A07(Context context, C4UO c4uo, String str, String str2, char[] cArr, int i) {
        int length;
        String str3;
        int i2;
        int length2;
        Intent intentA00;
        String str4;
        String strSubstring;
        Bundle bundleA02;
        String str5;
        String str6;
        String str7;
        String strA00;
        int i3;
        int length3;
        String str8;
        String strSubstring2;
        Bundle bundleA022;
        String str9;
        int i4;
        int length4;
        String strSubstring3;
        String str10;
        boolean z;
        int i5;
        int i6;
        int length5;
        String strSubstring4;
        String str11;
        boolean z2;
        String str12;
        String str13;
        int i7;
        int length6;
        String strSubstring5;
        int i8;
        int length7;
        Intent intentA002;
        String strSubstring6;
        Bundle bundleA023;
        Bundle bundleA0E = null;
        if ("instagram".equals(str2) && C83593uQ.A08("shop_pay_did_finish", cArr, 0)) {
            if (19 < i) {
                int i9 = 20;
                char c = cArr[19];
                if (c != '/') {
                    if (c == '?') {
                        i8 = i - i9;
                        String strA0J = AbstractC76803hP.A0J(cArr, i9, i8);
                        Bundle bundleA0E2 = null;
                        Bundle bundle = null;
                        length7 = 0;
                        int i10 = 0;
                        boolean z3 = false;
                        while (true) {
                            if (length7 >= i8) {
                                int iA01 = A01(strA0J, length7);
                                if (iA01 >= 0) {
                                    String strSubstring7 = strA0J.substring(length7, iA01);
                                    int iA00 = A00(strA0J, iA01);
                                    int i11 = iA01 + 1;
                                    if (iA00 > 0) {
                                        strSubstring6 = strA0J.substring(i11, iA00);
                                        length7 = iA00 + 1;
                                    } else {
                                        strSubstring6 = strA0J.substring(i11);
                                        length7 = strA0J.length();
                                    }
                                    switch (strSubstring7.hashCode()) {
                                        case -892481550:
                                            if (!strSubstring7.equals("status")) {
                                                bundleA023 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                                if (bundleA023 == null) {
                                                    z3 = true;
                                                    break;
                                                } else {
                                                    bundle = bundleA023;
                                                    break;
                                                }
                                            } else {
                                                i10 |= 32;
                                                bundleA0E2 = A0E(bundleA0E2);
                                                bundleA0E2.putString("status", strSubstring6);
                                                break;
                                            }
                                        case 3059181:
                                            if (strSubstring7.equals("code")) {
                                                i10 |= 1;
                                                bundleA0E2 = A0E(bundleA0E2);
                                                bundleA0E2.putString("code", strSubstring6);
                                                break;
                                            } else {
                                                bundleA023 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                                if (bundleA023 == null) {
                                                }
                                            }
                                            break;
                                        case 109757585:
                                            if (strSubstring7.equals("state")) {
                                                i10 |= 16;
                                                bundleA0E2 = A0E(bundleA0E2);
                                                bundleA0E2.putString("state", strSubstring6);
                                                break;
                                            } else {
                                                bundleA023 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                                if (bundleA023 == null) {
                                                }
                                            }
                                            break;
                                        case 395622962:
                                            if (strSubstring7.equals("error_source")) {
                                                i10 |= 4;
                                                bundleA0E2 = A0E(bundleA0E2);
                                                bundleA0E2.putString("error_source", strSubstring6);
                                                break;
                                            } else {
                                                bundleA023 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                                if (bundleA023 == null) {
                                                }
                                            }
                                            break;
                                        case 1635686852:
                                            if (strSubstring7.equals(TraceFieldType.ErrorCode)) {
                                                i10 |= 2;
                                                bundleA0E2 = A0E(bundleA0E2);
                                                bundleA0E2.putString(TraceFieldType.ErrorCode, strSubstring6);
                                                break;
                                            } else {
                                                bundleA023 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                                if (bundleA023 == null) {
                                                }
                                            }
                                            break;
                                        case 1661853540:
                                            if (strSubstring7.equals("session_id")) {
                                                i10 |= 8;
                                                bundleA0E2 = A0E(bundleA0E2);
                                                bundleA0E2.putString("session_id", strSubstring6);
                                                break;
                                            } else {
                                                bundleA023 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                                if (bundleA023 == null) {
                                                }
                                            }
                                            break;
                                        default:
                                            bundleA023 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                            if (bundleA023 == null) {
                                            }
                                            break;
                                    }
                                }
                            } else if (A0L(i10, 0, 63, z3) && (intentA002 = C83593uQ.A00(context, bundleA0E2, c4uo, "com.instagram.fbpay.shoppay.IGShopPayCustomTabsActivity", str)) != null) {
                                intentA002.putExtra("matched_pattern", "instagram://shop_pay_did_finish?status={?status}&error_code={?error_code}&error_source={?error_source}&session_id={?session_id}&state={?state}&code={?code}");
                                A0J(intentA002, "PUBLIC");
                                return intentA002;
                            }
                        }
                    }
                } else if (20 < i && cArr[20] == '?') {
                    i9 = 21;
                    i8 = i - i9;
                    String strA0J2 = AbstractC76803hP.A0J(cArr, i9, i8);
                    Bundle bundleA0E22 = null;
                    Bundle bundle2 = null;
                    length7 = 0;
                    int i102 = 0;
                    boolean z32 = false;
                    while (true) {
                        if (length7 >= i8) {
                        }
                    }
                }
            } else {
                Intent intentA003 = C83593uQ.A00(context, null, c4uo, "com.instagram.fbpay.shoppay.IGShopPayCustomTabsActivity", str);
                if (intentA003 != null) {
                    intentA003.putExtra("matched_pattern", "instagram://shop_pay_did_finish");
                    A0J(intentA003, "PUBLIC");
                    return intentA003;
                }
            }
        }
        if ("fb-messenger".equals(str2) && (length = cArr.length) > 0) {
            char c2 = cArr[0];
            String str14 = "PUBLIC";
            String str15 = "SAME_KEY";
            switch (c2) {
                case 'a':
                    if (1 < length) {
                        char c3 = cArr[1];
                        if (c3 != 'c') {
                            if (c3 != 'd') {
                                if (c3 != 'i') {
                                    if (c3 != 'n') {
                                        if (c3 != 'r') {
                                            if (c3 != 'u') {
                                                if (c3 == 'v' && C83593uQ.A08("atar", cArr, 2)) {
                                                    if (6 >= length) {
                                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.avatar.deeplink.AvatarEditorDeeplinkHandler", str);
                                                        if (intentA00 != null) {
                                                            str11 = "fb-messenger://avatar";
                                                            intentA00.putExtra("matched_pattern", str11);
                                                            intentA00.putExtra("access_scope", "SAME_APP");
                                                            z2 = true;
                                                            intentA00.putExtra("enforce_scope", z2);
                                                            intentA00.putExtra("access_domains", "[]");
                                                            i5 = 1166;
                                                        }
                                                    } else if (cArr[6] == '_' && C83593uQ.A08("privacy_settings", cArr, 7)) {
                                                        if (23 < length) {
                                                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.avatar.socialstickers.deeplink.AvatarPrivacySettingsDeeplinkHandler", str, cArr, 23);
                                                            if (intentA00 != null) {
                                                                str7 = "fb-messenger://avatar_privacy_settings";
                                                                intentA00.putExtra("matched_pattern", str7);
                                                                intentA00.putExtra("access_scope", str15);
                                                            }
                                                        } else {
                                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.avatar.socialstickers.deeplink.AvatarPrivacySettingsDeeplinkHandler", str);
                                                            if (intentA00 != null) {
                                                                intentA00.putExtra("matched_pattern", "fb-messenger://avatar_privacy_settings");
                                                                intentA00.putExtra("access_scope", "SAME_KEY");
                                                                z2 = true;
                                                                intentA00.putExtra("enforce_scope", z2);
                                                                intentA00.putExtra("access_domains", "[]");
                                                                i5 = 1166;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (C83593uQ.A08("tocompose", cArr, 2)) {
                                                intentA00 = 11 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.autocompose.AutoComposeAuthorityIntentHandler", str, cArr, 11) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.autocompose.AutoComposeAuthorityIntentHandler", str);
                                                if (intentA00 != null) {
                                                    str7 = "fb-messenger://autocompose";
                                                    intentA00.putExtra("matched_pattern", str7);
                                                    intentA00.putExtra("access_scope", str15);
                                                }
                                            }
                                        } else if (C83593uQ.A08("madillo_", cArr, 2) && 10 < length) {
                                            char c4 = cArr[10];
                                            if (c4 != 'g') {
                                                if (c4 == 'o' && C83593uQ.A08("ne_to_one_thread_jid", cArr, 11)) {
                                                    intentA00 = 31 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.intentskt.ArmadilloOneToOneJidIntentHandler", str, cArr, 31) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.ArmadilloOneToOneJidIntentHandler", str);
                                                    if (intentA00 != null) {
                                                        str7 = "fb-messenger://armadillo_one_to_one_thread_jid";
                                                        intentA00.putExtra("matched_pattern", str7);
                                                        intentA00.putExtra("access_scope", str15);
                                                    }
                                                }
                                            } else if (C83593uQ.A08("roup_thread", cArr, 11) && 22 < length) {
                                                char c5 = cArr[22];
                                                if (c5 != '/') {
                                                    if (c5 == '_' && C83593uQ.A08("jid", cArr, 23)) {
                                                        intentA00 = 26 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.intentskt.ArmadilloGroupJidIntentHandler", str, cArr, 26) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.ArmadilloGroupJidIntentHandler", str);
                                                        if (intentA00 != null) {
                                                            str7 = "fb-messenger://armadillo_group_thread_jid";
                                                            intentA00.putExtra("matched_pattern", str7);
                                                            intentA00.putExtra("access_scope", str15);
                                                        }
                                                    }
                                                } else if ((23 >= length || cArr[23] != '?') && C83593uQ.A08("thread", cArr, 23) && 29 < length) {
                                                    int i12 = 30;
                                                    char c6 = cArr[29];
                                                    if (c6 != '/') {
                                                        if (c6 == '?') {
                                                            i7 = length - i12;
                                                            String strA0J3 = AbstractC76803hP.A0J(cArr, i12, i7);
                                                            length6 = 0;
                                                            Bundle bundle3 = null;
                                                            int i13 = 0;
                                                            boolean z4 = false;
                                                            while (true) {
                                                                if (length6 < i7) {
                                                                    int iA012 = A01(strA0J3, length6);
                                                                    if (iA012 < 0) {
                                                                        break;
                                                                    } else {
                                                                        String strSubstring8 = strA0J3.substring(length6, iA012);
                                                                        int iA002 = A00(strA0J3, iA012);
                                                                        int i14 = iA012 + 1;
                                                                        if (iA002 > 0) {
                                                                            strSubstring5 = strA0J3.substring(i14, iA002);
                                                                            length6 = iA002 + 1;
                                                                        } else {
                                                                            strSubstring5 = strA0J3.substring(i14);
                                                                            length6 = strA0J3.length();
                                                                        }
                                                                        String strA002 = AbstractC44809L6o.A00(70);
                                                                        if (strSubstring8.equals(strA002)) {
                                                                            i13 = 1;
                                                                            bundleA0E = A0E(bundleA0E);
                                                                            bundleA0E.putString(strA002, strSubstring5);
                                                                        } else {
                                                                            Bundle bundleA024 = C83593uQ.A02(strSubstring8, strSubstring5, bundle3);
                                                                            if (bundleA024 != null) {
                                                                                bundle3 = bundleA024;
                                                                            } else {
                                                                                z4 = true;
                                                                            }
                                                                        }
                                                                    }
                                                                } else if (C83593uQ.A07(C0RG.A0C, i13, 1, 1, z4) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.threads.intents.intentskt.ArmadilloGroupThreadFamilyDeeplinkActivity", str)) != null) {
                                                                    strA00 = "fb-messenger://armadillo_group_thread/thread?target_user_ids={target_user_ids}";
                                                                }
                                                            }
                                                        }
                                                    } else if (30 < length && cArr[30] == '?') {
                                                        i12 = 31;
                                                        i7 = length - i12;
                                                        String strA0J32 = AbstractC76803hP.A0J(cArr, i12, i7);
                                                        length6 = 0;
                                                        Bundle bundle32 = null;
                                                        int i132 = 0;
                                                        boolean z42 = false;
                                                        while (true) {
                                                            if (length6 < i7) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("droid_", cArr, 2) && 8 < length) {
                                        char c7 = cArr[8];
                                        if (c7 != 'd') {
                                            if (c7 == 's' && C83593uQ.A08("torage", cArr, 9)) {
                                                intentA00 = 15 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.systemsettings.StorageSettingsIntentHandler", str, cArr, 15) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.systemsettings.StorageSettingsIntentHandler", str);
                                                if (intentA00 != null) {
                                                    str7 = "fb-messenger://android_storage";
                                                    intentA00.putExtra("matched_pattern", str7);
                                                    intentA00.putExtra("access_scope", str15);
                                                }
                                            }
                                        } else if (C83593uQ.A08("ate_time", cArr, 9)) {
                                            intentA00 = 17 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.systemsettings.DateTimeSettingsIntentHandler", str, cArr, 17) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.systemsettings.DateTimeSettingsIntentHandler", str);
                                            if (intentA00 != null) {
                                                str7 = "fb-messenger://android_date_time";
                                                intentA00.putExtra("matched_pattern", str7);
                                                intentA00.putExtra("access_scope", str15);
                                            }
                                        }
                                    }
                                } else if (2 < length && cArr[2] == '_' && 3 < length) {
                                    char c8 = cArr[3];
                                    if (c8 != 'a') {
                                        if (c8 != 'g') {
                                            if (c8 != 'm') {
                                                if (c8 != 'p') {
                                                    if (c8 != 's') {
                                                        if (c8 == 't' && C83593uQ.A08("ext_customization", cArr, 4)) {
                                                            intentA00 = 21 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.aibot.customization.deeplink.AiTextCustomizationIntentHandler", str, cArr, 21) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.aibot.customization.deeplink.AiTextCustomizationIntentHandler", str);
                                                            if (intentA00 != null) {
                                                                str4 = "fb-messenger://ai_text_customization";
                                                                intentA00.putExtra("matched_pattern", str4);
                                                                intentA00.putExtra("access_scope", "SAME_APP");
                                                            }
                                                        }
                                                    } else if (C83593uQ.A08("tudio_edit_character", cArr, 4)) {
                                                        intentA00 = 24 < length ? C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.aibot.botpicker.ugcbot.profile.deeplink.messenger.AIStudioEditCharacterIntentHandler", str, cArr, 24) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.aibot.botpicker.ugcbot.profile.deeplink.messenger.AIStudioEditCharacterIntentHandler", str);
                                                        if (intentA00 != null) {
                                                            str4 = "fb-messenger://ai_studio_edit_character";
                                                            intentA00.putExtra("matched_pattern", str4);
                                                            intentA00.putExtra("access_scope", "SAME_APP");
                                                        }
                                                    }
                                                } else if (C83593uQ.A08("lugin_search_sources", cArr, 4)) {
                                                    intentA00 = 24 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.aibot.aiplugins.search.intent.AISearchSourceBottomSheetIntentHandler", str, cArr, 24) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.aibot.aiplugins.search.intent.AISearchSourceBottomSheetIntentHandler", str);
                                                    if (intentA00 != null) {
                                                        str4 = "fb-messenger://ai_plugin_search_sources";
                                                        intentA00.putExtra("matched_pattern", str4);
                                                        intentA00.putExtra("access_scope", "SAME_APP");
                                                    }
                                                }
                                            } else if (C83593uQ.A08("anage_memory", cArr, 4)) {
                                                intentA00 = 16 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.aibot.memory.deeplink.ManageAiMemoryDeeplinkHandler", str, cArr, 16) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.aibot.memory.deeplink.ManageAiMemoryDeeplinkHandler", str);
                                                if (intentA00 != null) {
                                                    str4 = "fb-messenger://ai_manage_memory";
                                                    intentA00.putExtra("matched_pattern", str4);
                                                    intentA00.putExtra("access_scope", "SAME_APP");
                                                }
                                            }
                                        } else if (C83593uQ.A08("roup_activity", cArr, 4)) {
                                            intentA00 = 17 < length ? C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.aibot.links.AiGroupActivityIntentHandler", str, cArr, 17) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.aibot.links.AiGroupActivityIntentHandler", str);
                                            if (intentA00 != null) {
                                                str7 = "fb-messenger://ai_group_activity";
                                                intentA00.putExtra("matched_pattern", str7);
                                                intentA00.putExtra("access_scope", str15);
                                            }
                                        }
                                    } else if (C83593uQ.A08("gents/prompt_gallery_bottom_sheet", cArr, 4)) {
                                        intentA00 = 37 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.msys.thread.composer.discover.MessengerMetaAiPromptGalleryDeeplinkHandler", str, cArr, 37) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.msys.thread.composer.discover.MessengerMetaAiPromptGalleryDeeplinkHandler", str);
                                        if (intentA00 != null) {
                                            str4 = "fb-messenger://ai_agents/prompt_gallery_bottom_sheet";
                                            intentA00.putExtra("matched_pattern", str4);
                                            intentA00.putExtra("access_scope", "SAME_APP");
                                        }
                                    }
                                }
                                str10 = "enforce_scope";
                                z = true;
                                intentA00.putExtra(str10, z);
                                intentA00.putExtra("access_domains", "[]");
                                i5 = 1166;
                            } else if (C83593uQ.A08("vanced_crypto_", cArr, 2) && 16 < length) {
                                char c9 = cArr[16];
                                if (c9 != 'g') {
                                    if (c9 == 'o' && C83593uQ.A08("ne_to_one", cArr, 17)) {
                                        if (26 < length) {
                                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.msys.advancedcrypto.intents.MsysAdvancedCryptoOneToOneThreadIntentHandler", str, cArr, 26);
                                            if (intentA00 != null) {
                                                str13 = "fb-messenger://advanced_crypto_one_to_one";
                                                intentA00.putExtra("matched_pattern", str13);
                                                intentA00.putExtra("access_scope", "SAME_KEY");
                                                str10 = "enforce_scope";
                                                z = false;
                                                intentA00.putExtra(str10, z);
                                                intentA00.putExtra("access_domains", "[]");
                                                i5 = 1166;
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.msys.advancedcrypto.intents.MsysAdvancedCryptoOneToOneThreadIntentHandler", str);
                                            if (intentA00 != null) {
                                                str12 = "fb-messenger://advanced_crypto_one_to_one";
                                                intentA00.putExtra("matched_pattern", str12);
                                                intentA00.putExtra("access_scope", "SAME_KEY");
                                                z2 = false;
                                                intentA00.putExtra("enforce_scope", z2);
                                                intentA00.putExtra("access_domains", "[]");
                                                i5 = 1166;
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("roup", cArr, 17)) {
                                    if (21 < length) {
                                        intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.msys.advancedcrypto.intents.MsysAdvancedCryptoGroupThreadIntentHandler", str, cArr, 21);
                                        if (intentA00 != null) {
                                            str13 = "fb-messenger://advanced_crypto_group";
                                            intentA00.putExtra("matched_pattern", str13);
                                            intentA00.putExtra("access_scope", "SAME_KEY");
                                            str10 = "enforce_scope";
                                            z = false;
                                            intentA00.putExtra(str10, z);
                                            intentA00.putExtra("access_domains", "[]");
                                            i5 = 1166;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.msys.advancedcrypto.intents.MsysAdvancedCryptoGroupThreadIntentHandler", str);
                                        if (intentA00 != null) {
                                            str12 = "fb-messenger://advanced_crypto_group";
                                            intentA00.putExtra("matched_pattern", str12);
                                            intentA00.putExtra("access_scope", "SAME_KEY");
                                            z2 = false;
                                            intentA00.putExtra("enforce_scope", z2);
                                            intentA00.putExtra("access_domains", "[]");
                                            i5 = 1166;
                                        }
                                    }
                                }
                            }
                        } else if (2 < length) {
                            char c10 = cArr[2];
                            if (c10 != 'c') {
                                if (c10 == 't' && C83593uQ.A08("ive_now", cArr, 3)) {
                                    if (10 < length) {
                                        intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.inbox2.activenow.tab.ActiveNowTabIntentHandler", str, cArr, 10);
                                        if (intentA00 != null) {
                                            str4 = "fb-messenger://active_now";
                                            intentA00.putExtra("matched_pattern", str4);
                                            intentA00.putExtra("access_scope", "SAME_APP");
                                            str10 = "enforce_scope";
                                            z = true;
                                            intentA00.putExtra(str10, z);
                                            intentA00.putExtra("access_domains", "[]");
                                            i5 = 1166;
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.inbox2.activenow.tab.ActiveNowTabIntentHandler", str);
                                        if (intentA00 != null) {
                                            str11 = "fb-messenger://active_now";
                                            intentA00.putExtra("matched_pattern", str11);
                                            intentA00.putExtra("access_scope", "SAME_APP");
                                            z2 = true;
                                            intentA00.putExtra("enforce_scope", z2);
                                            intentA00.putExtra("access_domains", "[]");
                                            i5 = 1166;
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("ount_", cArr, 3) && 8 < length) {
                                char c11 = cArr[8];
                                if (c11 != 'l') {
                                    if (c11 == 't' && C83593uQ.A08("heme_picker", cArr, 9)) {
                                        if (20 < length) {
                                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.accounttheme.deeplink.MessengerAccountThemePickerDeeplinkHandler", str, cArr, 20);
                                            if (intentA00 != null) {
                                                strA00 = "fb-messenger://account_theme_picker";
                                                intentA00.putExtra("matched_pattern", strA00);
                                                intentA00.putExtra("access_scope", "ALL_FAMILY");
                                                str10 = "enforce_scope";
                                                z = true;
                                                intentA00.putExtra(str10, z);
                                                intentA00.putExtra("access_domains", "[]");
                                                i5 = 1166;
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.accounttheme.deeplink.MessengerAccountThemePickerDeeplinkHandler", str);
                                            if (intentA00 != null) {
                                                intentA00.putExtra("matched_pattern", "fb-messenger://account_theme_picker");
                                                intentA00.putExtra("access_scope", "ALL_FAMILY");
                                                z2 = true;
                                                intentA00.putExtra("enforce_scope", z2);
                                                intentA00.putExtra("access_domains", "[]");
                                                i5 = 1166;
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("ink_auth", cArr, 9) && 17 < length) {
                                    int i15 = 18;
                                    char c12 = cArr[17];
                                    if (c12 != '/') {
                                        if (c12 == '?') {
                                            i6 = length - i15;
                                            String strA0J4 = AbstractC76803hP.A0J(cArr, i15, i6);
                                            Bundle bundle4 = null;
                                            length5 = 0;
                                            int i16 = 0;
                                            boolean z5 = false;
                                            while (true) {
                                                if (length5 < i6) {
                                                    int iA013 = A01(strA0J4, length5);
                                                    if (iA013 < 0) {
                                                        break;
                                                    } else {
                                                        String strSubstring9 = strA0J4.substring(length5, iA013);
                                                        int iA003 = A00(strA0J4, iA013);
                                                        int i17 = iA013 + 1;
                                                        if (iA003 > 0) {
                                                            strSubstring4 = strA0J4.substring(i17, iA003);
                                                            length5 = iA003 + 1;
                                                        } else {
                                                            strSubstring4 = strA0J4.substring(i17);
                                                            length5 = strA0J4.length();
                                                        }
                                                        if (strSubstring9.equals("blob")) {
                                                            i16 |= 1;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("blob", strSubstring4);
                                                        } else if (strSubstring9.equals("token")) {
                                                            i16 |= 2;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("token", strSubstring4);
                                                        } else {
                                                            Bundle bundleA025 = C83593uQ.A02(strSubstring9, strSubstring4, bundle4);
                                                            if (bundleA025 != null) {
                                                                bundle4 = bundleA025;
                                                            } else {
                                                                z5 = true;
                                                            }
                                                        }
                                                    }
                                                } else if (A0L(i16, 0, 3, z5) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.fx.fetchwebauthdata.FxMsgrFetchWebAuthDataActivity", str)) != null) {
                                                    intentA00.putExtra("matched_pattern", "fb-messenger://account_link_auth?token={?token}&blob={?blob}");
                                                    intentA00.putExtra("access_scope", "SAME_APP");
                                                    intentA00.putExtra("enforce_scope", true);
                                                    intentA00.putExtra("access_domains", "[]");
                                                    i5 = 248;
                                                }
                                            }
                                        }
                                    } else if (18 < length && cArr[18] == '?') {
                                        i15 = 19;
                                        i6 = length - i15;
                                        String strA0J42 = AbstractC76803hP.A0J(cArr, i15, i6);
                                        Bundle bundle42 = null;
                                        length5 = 0;
                                        int i162 = 0;
                                        boolean z52 = false;
                                        while (true) {
                                            if (length5 < i6) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        intentA00.putExtra("fragment_type", i5);
                        intentA00.putExtra("access_fbpermissions", "[]");
                        intentA00.putExtra("app_set", "[]");
                        return intentA00;
                    }
                    break;
                case 'b':
                    if (1 < length) {
                        char c13 = cArr[1];
                        if (c13 != 'e') {
                            if (c13 != 'i') {
                                if (c13 != 'l') {
                                    if (c13 != 'r') {
                                        if (c13 == 'u' && 2 < length) {
                                            char c14 = cArr[2];
                                            if (c14 != 'r') {
                                                if (c14 == 's' && C83593uQ.A08("iness_", cArr, 3) && 9 < length) {
                                                    char c15 = cArr[9];
                                                    if (c15 != 'c') {
                                                        if (c15 == 'i' && C83593uQ.A08("nitiated_calling", cArr, 10)) {
                                                            intentA00 = 26 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.leadgen.intents.autoleadsetting.BusinessInitiatedCallingIntentHandler", str, cArr, 26) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.leadgen.intents.autoleadsetting.BusinessInitiatedCallingIntentHandler", str);
                                                            if (intentA00 != null) {
                                                                str7 = "fb-messenger://business_initiated_calling";
                                                                intentA00.putExtra("matched_pattern", str7);
                                                                intentA00.putExtra("access_scope", str15);
                                                            }
                                                        }
                                                    } else if (C83593uQ.A08("alling", cArr, 10)) {
                                                        intentA00 = 16 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.business.bizrtc.intenthandler.BizRtcIntentHandler", str, cArr, 16) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.bizrtc.intenthandler.BizRtcIntentHandler", str);
                                                        if (intentA00 != null) {
                                                            strA00 = "fb-messenger://business_calling";
                                                            intentA00.putExtra("matched_pattern", strA00);
                                                            intentA00.putExtra("access_scope", "ALL_FAMILY");
                                                        }
                                                    }
                                                }
                                            } else if (C83593uQ.A08("ner", cArr, 3)) {
                                                intentA00 = 6 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.msys.thread.perftest.burner.BurnerIntentHandler", str, cArr, 6) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.msys.thread.perftest.burner.BurnerIntentHandler", str);
                                                if (intentA00 != null) {
                                                    str9 = "fb-messenger://burner";
                                                    intentA00.putExtra("matched_pattern", str9);
                                                    intentA00.putExtra("access_scope", "PUBLIC");
                                                    str10 = "enforce_scope";
                                                    z = false;
                                                    intentA00.putExtra(str10, z);
                                                    intentA00.putExtra("access_domains", "[]");
                                                    i5 = 1166;
                                                    intentA00.putExtra("fragment_type", i5);
                                                    intentA00.putExtra("access_fbpermissions", "[]");
                                                    intentA00.putExtra("app_set", "[]");
                                                    return intentA00;
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("oadcast_channel", cArr, 2)) {
                                        if (17 >= length) {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.GroupThreadIntentHandler", str);
                                            if (intentA00 != null) {
                                                strA00 = "fb-messenger://broadcast_channel";
                                                intentA00.putExtra("matched_pattern", strA00);
                                                intentA00.putExtra("access_scope", "ALL_FAMILY");
                                            }
                                        } else if (cArr[17] == '_' && 18 < length) {
                                            char c16 = cArr[18];
                                            if (c16 != 'b') {
                                                if (c16 == 'p' && C83593uQ.A08("ersonal_inbox_opt_in", cArr, 19)) {
                                                    intentA00 = 39 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.publicchats.quickpromotion.showchannelinpersonalinbox.ShowChannelInPersonalInboxIntentHandler", str, cArr, 39) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.publicchats.quickpromotion.showchannelinpersonalinbox.ShowChannelInPersonalInboxIntentHandler", str);
                                                    if (intentA00 != null) {
                                                        str4 = "fb-messenger://broadcast_channel_personal_inbox_opt_in";
                                                        intentA00.putExtra("matched_pattern", str4);
                                                        intentA00.putExtra("access_scope", "SAME_APP");
                                                    }
                                                }
                                            } else if (C83593uQ.A08("iim_", cArr, 19) && 23 < length) {
                                                char c17 = cArr[23];
                                                if (c17 != 'm') {
                                                    if (c17 == 'n' && C83593uQ.A08("ewly_created_auto_pinned_channel_unpin", cArr, 24)) {
                                                        intentA00 = 62 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.publicchats.quickpromotion.biimautopin.BiimAutoPinQPUnpinIntentHandler", str, cArr, 62) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.publicchats.quickpromotion.biimautopin.BiimAutoPinQPUnpinIntentHandler", str);
                                                        if (intentA00 != null) {
                                                            str4 = "fb-messenger://broadcast_channel_biim_newly_created_auto_pinned_channel_unpin";
                                                            intentA00.putExtra("matched_pattern", str4);
                                                            intentA00.putExtra("access_scope", "SAME_APP");
                                                        }
                                                    }
                                                } else if (C83593uQ.A08("anual_channel_pin", cArr, 24)) {
                                                    intentA00 = 41 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.publicchats.quickpromotion.biimmanualpin.BiiMManualPinQPPinIntentHandler", str, cArr, 41) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.publicchats.quickpromotion.biimmanualpin.BiiMManualPinQPPinIntentHandler", str);
                                                    if (intentA00 != null) {
                                                        str4 = "fb-messenger://broadcast_channel_biim_manual_channel_pin";
                                                        intentA00.putExtra("matched_pattern", str4);
                                                        intentA00.putExtra("access_scope", "SAME_APP");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("oks_screen", cArr, 2)) {
                                    if (12 >= length) {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.bloks.messenger.internal.BloksScreenIntentHandler", str);
                                        if (intentA00 != null) {
                                            str4 = "fb-messenger://bloks_screen";
                                            intentA00.putExtra("matched_pattern", str4);
                                            intentA00.putExtra("access_scope", "SAME_APP");
                                        }
                                    } else if (cArr[12] == '_' && C83593uQ.A08("query", cArr, 13)) {
                                        intentA00 = 18 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.bloks.messenger.internal.screenqueries.MsgBloksScreenQueryDeeplink", str, cArr, 18) : C83593uQ.A00(context, null, c4uo, "com.facebook.bloks.messenger.internal.screenqueries.MsgBloksScreenQueryDeeplink", str);
                                        if (intentA00 != null) {
                                            str4 = "fb-messenger://bloks_screen_query";
                                            intentA00.putExtra("matched_pattern", str4);
                                            intentA00.putExtra("access_scope", "SAME_APP");
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("im_", cArr, 2) && 5 < length) {
                                char c18 = cArr[5];
                                if (c18 != 's') {
                                    if (c18 == 't' && C83593uQ.A08("o_bizapp_inbox_upsell", cArr, 6)) {
                                        intentA00 = 27 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.business.upsell.BizAppInboxUpsellIntentHandler", str, cArr, 27) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.upsell.BizAppInboxUpsellIntentHandler", str);
                                        if (intentA00 != null) {
                                            str4 = "fb-messenger://biim_to_bizapp_inbox_upsell";
                                            intentA00.putExtra("matched_pattern", str4);
                                            intentA00.putExtra("access_scope", "SAME_APP");
                                        }
                                    }
                                } else if (C83593uQ.A08("aved_replies", cArr, 6)) {
                                    intentA00 = 18 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.intentskt.SavedReplyIntentHandler", str, cArr, 18) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.SavedReplyIntentHandler", str);
                                    if (intentA00 != null) {
                                        str8 = "fb-messenger://biim_saved_replies";
                                        intentA00.putExtra("matched_pattern", str8);
                                        intentA00.putExtra("access_scope", str14);
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("st_practices", cArr, 2)) {
                            intentA00 = 14 < length ? C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.publicchats.quickpromotion.bestpractices.BestPracticesQPIntentHandler", str, cArr, 14) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.publicchats.quickpromotion.bestpractices.BestPracticesQPIntentHandler", str);
                            if (intentA00 != null) {
                                str4 = "fb-messenger://best_practices";
                                intentA00.putExtra("matched_pattern", str4);
                                intentA00.putExtra("access_scope", "SAME_APP");
                            }
                        }
                        str10 = "enforce_scope";
                        z = true;
                        intentA00.putExtra(str10, z);
                        intentA00.putExtra("access_domains", "[]");
                        i5 = 1166;
                        intentA00.putExtra("fragment_type", i5);
                        intentA00.putExtra("access_fbpermissions", "[]");
                        intentA00.putExtra("app_set", "[]");
                        return intentA00;
                    }
                    break;
                case 'c':
                    if (1 < length) {
                        char c19 = cArr[1];
                        if (c19 != 'o') {
                            if (c19 != 'r') {
                                if (c19 == 'u' && C83593uQ.A08("stomer_information", cArr, 2)) {
                                    intentA00 = 20 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.CustomerInformationTemplateIntentHandler", str, cArr, 20) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.CustomerInformationTemplateIntentHandler", str);
                                    if (intentA00 != null) {
                                        str4 = "fb-messenger://customer_information";
                                        intentA00.putExtra("matched_pattern", str4);
                                        intentA00.putExtra("access_scope", "SAME_APP");
                                    }
                                }
                            } else if (C83593uQ.A08("isis_support_over_messenger", cArr, 2)) {
                                intentA00 = 29 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.integrity.csom.CSOMIntentHandler", str, cArr, 29) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.integrity.csom.CSOMIntentHandler", str);
                                if (intentA00 != null) {
                                    str7 = "fb-messenger://crisis_support_over_messenger";
                                    intentA00.putExtra("matched_pattern", str7);
                                    intentA00.putExtra("access_scope", str15);
                                }
                            }
                        } else if (2 < length) {
                            char c20 = cArr[2];
                            if (c20 != 'm') {
                                if (c20 == 'n' && 3 < length) {
                                    char c21 = cArr[3];
                                    if (c21 != 's') {
                                        if (c21 != 't') {
                                            if (c21 == 'v' && C83593uQ.A08("ersation_feedback", cArr, 4)) {
                                                if (21 >= length) {
                                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.deeplink.ConversationQualityFeedbackDeeplinkIntentHandler", str);
                                                    if (intentA00 != null) {
                                                        strA00 = "fb-messenger://conversation_feedback";
                                                        intentA00.putExtra("matched_pattern", strA00);
                                                        intentA00.putExtra("access_scope", "ALL_FAMILY");
                                                    }
                                                } else if (cArr[21] == '_' && 22 < length) {
                                                    char c22 = cArr[22];
                                                    if (c22 != 'a') {
                                                        if (c22 == 'b' && C83593uQ.A08("loks_controller", cArr, 23)) {
                                                            intentA00 = 38 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.deeplink.ConversationFeedbackBloksControllerDeeplinkHandler", str, cArr, 38) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.deeplink.ConversationFeedbackBloksControllerDeeplinkHandler", str);
                                                            if (intentA00 != null) {
                                                                str8 = "fb-messenger://conversation_feedback_bloks_controller";
                                                                intentA00.putExtra("matched_pattern", str8);
                                                                intentA00.putExtra("access_scope", str14);
                                                            }
                                                        }
                                                    } else if (C83593uQ.A08("sync_controller", cArr, 23)) {
                                                        intentA00 = 38 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.deeplink.ConversationFeedbackAsyncControllerDeeplinkHandler", str, cArr, 38) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.bmcconsiderationgrowth.conversationfeedback.deeplink.ConversationFeedbackAsyncControllerDeeplinkHandler", str);
                                                        if (intentA00 != null) {
                                                            str8 = "fb-messenger://conversation_feedback_async_controller";
                                                            intentA00.putExtra("matched_pattern", str8);
                                                            intentA00.putExtra("access_scope", str14);
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("actuploadoptin", cArr, 4)) {
                                            intentA00 = 18 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.neue.nux.ContactUploadOptInIntentHandler", str, cArr, 18) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.neue.nux.ContactUploadOptInIntentHandler", str);
                                            if (intentA00 != null) {
                                                str7 = "fb-messenger://contactuploadoptin";
                                                intentA00.putExtra("matched_pattern", str7);
                                                intentA00.putExtra("access_scope", str15);
                                            }
                                        }
                                    } else if (4 < length) {
                                        char c23 = cArr[4];
                                        if (c23 != 'e') {
                                            if (c23 == 'u' && C83593uQ.A08("mer_inbox_order_history", cArr, 5)) {
                                                intentA00 = 28 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.business.ads.orderhistory.intents.InboxOrderHistoryDeeplinkIntentHandler", str, cArr, 28) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.ads.orderhistory.intents.InboxOrderHistoryDeeplinkIntentHandler", str);
                                                if (intentA00 != null) {
                                                    str7 = "fb-messenger://consumer_inbox_order_history";
                                                    intentA00.putExtra("matched_pattern", str7);
                                                    intentA00.putExtra("access_scope", str15);
                                                }
                                            }
                                        } else if (C83593uQ.A08("nt-launcher", cArr, 5)) {
                                            intentA00 = 16 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.privacy.consent.bloks.messenger.MessengerPrivacyFlowDeeplinkHandler", str, cArr, 16) : C83593uQ.A00(context, null, c4uo, "com.facebook.privacy.consent.bloks.messenger.MessengerPrivacyFlowDeeplinkHandler", str);
                                            if (intentA00 != null) {
                                                str4 = "fb-messenger://consent-launcher";
                                                intentA00.putExtra("matched_pattern", str4);
                                                intentA00.putExtra("access_scope", "SAME_APP");
                                            }
                                        }
                                    }
                                }
                            } else if (3 < length) {
                                char c24 = cArr[3];
                                if (c24 != 'm') {
                                    if (c24 == 'p' && C83593uQ.A08("ose", cArr, 4)) {
                                        intentA00 = 7 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.omnipicker.ThirdPartyComposeIntentHandler", str, cArr, 7) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.omnipicker.ThirdPartyComposeIntentHandler", str);
                                        if (intentA00 != null) {
                                            str7 = "fb-messenger://compose";
                                            intentA00.putExtra("matched_pattern", str7);
                                            intentA00.putExtra("access_scope", str15);
                                        }
                                    }
                                } else if (C83593uQ.A08("unity", cArr, 4)) {
                                    if (9 >= length) {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.intent.CommunityTabIntentHandler", str);
                                        if (intentA00 != null) {
                                            strA00 = AbstractC93724aA.A00(MapboxConstants.ANIMATION_DURATION_SHORT);
                                            intentA00.putExtra("matched_pattern", strA00);
                                            intentA00.putExtra("access_scope", "ALL_FAMILY");
                                        }
                                    } else if (cArr[9] == '_' && 10 < length) {
                                        char c25 = cArr[10];
                                        if (c25 != 'a') {
                                            if (c25 != 'c') {
                                                if (c25 != 'm') {
                                                    if (c25 == 's' && C83593uQ.A08("ubthread", cArr, 11)) {
                                                        intentA00 = 19 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.intent.CommunitySubThreadIntentHandler", str, cArr, 19) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.intent.CommunitySubThreadIntentHandler", str);
                                                        if (intentA00 != null) {
                                                            str4 = "fb-messenger://community_subthread";
                                                            intentA00.putExtra("matched_pattern", str4);
                                                            intentA00.putExtra("access_scope", "SAME_APP");
                                                        }
                                                    }
                                                } else if (C83593uQ.A08("essaging_", cArr, 11) && 20 < length) {
                                                    char c26 = cArr[20];
                                                    if (c26 != 'j') {
                                                        if (c26 == 's' && C83593uQ.A08("idechats_nux", cArr, 21)) {
                                                            intentA00 = 33 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.threadedreplies.qp.SidechatsQpIntentHandler", str, cArr, 33) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.threadedreplies.qp.SidechatsQpIntentHandler", str);
                                                            if (intentA00 != null) {
                                                                str7 = "fb-messenger://community_messaging_sidechats_nux";
                                                                intentA00.putExtra("matched_pattern", str7);
                                                                intentA00.putExtra("access_scope", str15);
                                                            }
                                                        }
                                                    } else if (C83593uQ.A08("oin_community", cArr, 21)) {
                                                        intentA00 = 34 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityMessagingJoinCommunityIntentHandler", str, cArr, 34) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityMessagingJoinCommunityIntentHandler", str);
                                                        if (intentA00 != null) {
                                                            str7 = "fb-messenger://community_messaging_join_community";
                                                            intentA00.putExtra("matched_pattern", str7);
                                                            intentA00.putExtra("access_scope", str15);
                                                        }
                                                    }
                                                }
                                            } else if (C83593uQ.A08("hannel", cArr, 11)) {
                                                intentA00 = 17 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.intent.CommunityChannelIntentHandler", str, cArr, 17) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.intent.CommunityChannelIntentHandler", str);
                                                if (intentA00 != null) {
                                                    str4 = "fb-messenger://community_channel";
                                                    intentA00.putExtra("matched_pattern", str4);
                                                    intentA00.putExtra("access_scope", "SAME_APP");
                                                }
                                            }
                                        } else if (C83593uQ.A08("dmin_setup_general_chat", cArr, 11)) {
                                            intentA00 = 34 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityAdminSetupGeneralChatIntentHandler", str, cArr, 34) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityAdminSetupGeneralChatIntentHandler", str);
                                            if (intentA00 != null) {
                                                str7 = "fb-messenger://community_admin_setup_general_chat";
                                                intentA00.putExtra("matched_pattern", str7);
                                                intentA00.putExtra("access_scope", str15);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        str10 = "enforce_scope";
                        z = true;
                        intentA00.putExtra(str10, z);
                        intentA00.putExtra("access_domains", "[]");
                        i5 = 1166;
                        intentA00.putExtra("fragment_type", i5);
                        intentA00.putExtra("access_fbpermissions", "[]");
                        intentA00.putExtra("app_set", "[]");
                        return intentA00;
                    }
                    break;
                case 'd':
                    if (1 < length) {
                        char c27 = cArr[1];
                        if (c27 != 'e') {
                            if (c27 != 'm') {
                                if (c27 != 'o') {
                                    if (c27 == 'r' && C83593uQ.A08("awoverotherapps", cArr, 2)) {
                                        intentA00 = 17 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.systemsettings.DrawOverOtherAppsSettingsIntentHandler", str, cArr, 17) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.systemsettings.DrawOverOtherAppsSettingsIntentHandler", str);
                                        if (intentA00 != null) {
                                            str7 = "fb-messenger://drawoverotherapps";
                                            intentA00.putExtra("matched_pattern", str7);
                                            intentA00.putExtra("access_scope", str15);
                                            str10 = "enforce_scope";
                                            z = true;
                                            intentA00.putExtra(str10, z);
                                            intentA00.putExtra("access_domains", "[]");
                                            i5 = 1166;
                                            intentA00.putExtra("fragment_type", i5);
                                            intentA00.putExtra("access_fbpermissions", "[]");
                                            intentA00.putExtra("app_set", "[]");
                                            return intentA00;
                                        }
                                    }
                                } else if (C83593uQ.A08("gfooding_assistant", cArr, 2)) {
                                    intentA00 = 20 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.dogfooding.ui.intent.DogfoodingAssistantBottomSheetIntentHandler", str, cArr, 20) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.dogfooding.ui.intent.DogfoodingAssistantBottomSheetIntentHandler", str);
                                    if (intentA00 != null) {
                                        str9 = "fb-messenger://dogfooding_assistant";
                                        intentA00.putExtra("matched_pattern", str9);
                                        intentA00.putExtra("access_scope", "PUBLIC");
                                        str10 = "enforce_scope";
                                        z = false;
                                        intentA00.putExtra(str10, z);
                                        intentA00.putExtra("access_domains", "[]");
                                        i5 = 1166;
                                        intentA00.putExtra("fragment_type", i5);
                                        intentA00.putExtra("access_fbpermissions", "[]");
                                        intentA00.putExtra("app_set", "[]");
                                        return intentA00;
                                    }
                                }
                            } else if (C83593uQ.A08("a_interop_", cArr, 2) && 12 < length) {
                                char c28 = cArr[12];
                                if (c28 != 'a') {
                                    if (c28 == 'o' && C83593uQ.A08("nboarding_nux", cArr, 13)) {
                                        intentA00 = 26 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.cuckoo.thirdpartychats.intents.ThirdPartyChatsOnboardingFlowDeepLinkHandler", str, cArr, 26) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.cuckoo.thirdpartychats.intents.ThirdPartyChatsOnboardingFlowDeepLinkHandler", str);
                                        if (intentA00 != null) {
                                            str4 = "fb-messenger://dma_interop_onboarding_nux";
                                            intentA00.putExtra("matched_pattern", str4);
                                            intentA00.putExtra("access_scope", "SAME_APP");
                                        }
                                    }
                                } else if (C83593uQ.A08("pp_selection", cArr, 13)) {
                                    intentA00 = 25 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.cuckoo.thirdpartychats.intents.ThirdPartyChatsAppSelectionDeepLinkHandler", str, cArr, 25) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.cuckoo.thirdpartychats.intents.ThirdPartyChatsAppSelectionDeepLinkHandler", str);
                                    if (intentA00 != null) {
                                        str4 = "fb-messenger://dma_interop_app_selection";
                                        intentA00.putExtra("matched_pattern", str4);
                                        intentA00.putExtra("access_scope", "SAME_APP");
                                    }
                                }
                                str10 = "enforce_scope";
                                z = true;
                                intentA00.putExtra(str10, z);
                                intentA00.putExtra("access_domains", "[]");
                                i5 = 1166;
                                intentA00.putExtra("fragment_type", i5);
                                intentA00.putExtra("access_fbpermissions", "[]");
                                intentA00.putExtra("app_set", "[]");
                                return intentA00;
                            }
                        } else if (C83593uQ.A08("stination_ads", cArr, 2)) {
                            intentA00 = 15 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.business.ads.destinationads.DestinationAdsAuthorityIntentHandler", str, cArr, 15) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.ads.destinationads.DestinationAdsAuthorityIntentHandler", str);
                            if (intentA00 != null) {
                                str8 = "fb-messenger://destination_ads";
                                intentA00.putExtra("matched_pattern", str8);
                                intentA00.putExtra("access_scope", str14);
                                str10 = "enforce_scope";
                                z = true;
                                intentA00.putExtra(str10, z);
                                intentA00.putExtra("access_domains", "[]");
                                i5 = 1166;
                                intentA00.putExtra("fragment_type", i5);
                                intentA00.putExtra("access_fbpermissions", "[]");
                                intentA00.putExtra("app_set", "[]");
                                return intentA00;
                            }
                        }
                    }
                    break;
                case 'e':
                case 'j':
                case 'k':
                default:
                    Intent intentA09 = A09(context, c4uo, str, cArr, c2, length);
                    if (intentA09 != null) {
                        return intentA09;
                    }
                    break;
                case 'f':
                    str3 = "SAME_KEY";
                    if (1 < length) {
                        char c29 = cArr[1];
                        if (c29 != 'a') {
                            if (c29 != 'r') {
                                if (c29 == 'x' && 2 < length) {
                                    char c30 = cArr[2];
                                    if (c30 != '_') {
                                        if (c30 == 'c' && C83593uQ.A08("al", cArr, 3)) {
                                            intentA00 = 5 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.fxcal.settings.FxCalSettingsIntentHandler", str, cArr, 5) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.fxcal.settings.FxCalSettingsIntentHandler", str);
                                            if (intentA00 != null) {
                                                str4 = "fb-messenger://fxcal";
                                                intentA00.putExtra("matched_pattern", str4);
                                                intentA00.putExtra("access_scope", "SAME_APP");
                                            }
                                        }
                                    } else if (C83593uQ.A08("feta_tos_sheet", cArr, 3)) {
                                        intentA00 = 17 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.quickpromotion.feta.FxFetaTosSheetIntentHandler", str, cArr, 17) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.quickpromotion.feta.FxFetaTosSheetIntentHandler", str);
                                        if (intentA00 != null) {
                                            str4 = "fb-messenger://fx_feta_tos_sheet";
                                            intentA00.putExtra("matched_pattern", str4);
                                            intentA00.putExtra("access_scope", "SAME_APP");
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("iend_request_folder", cArr, 2)) {
                                if (21 < length) {
                                    int i18 = 22;
                                    char c31 = cArr[21];
                                    if (c31 != '/') {
                                        if (c31 == '?') {
                                            i4 = length - i18;
                                            String strA0J5 = AbstractC76803hP.A0J(cArr, i18, i4);
                                            length4 = 0;
                                            Bundle bundle5 = null;
                                            int i19 = 0;
                                            boolean z6 = false;
                                            while (true) {
                                                if (length4 < i4) {
                                                    int iA014 = A01(strA0J5, length4);
                                                    if (iA014 < 0) {
                                                        break;
                                                    } else {
                                                        String strSubstring10 = strA0J5.substring(length4, iA014);
                                                        int iA004 = A00(strA0J5, iA014);
                                                        int i20 = iA014 + 1;
                                                        if (iA004 > 0) {
                                                            strSubstring3 = strA0J5.substring(i20, iA004);
                                                            length4 = iA004 + 1;
                                                        } else {
                                                            strSubstring3 = strA0J5.substring(i20);
                                                            length4 = strA0J5.length();
                                                        }
                                                        if (strSubstring10.equals("user_id")) {
                                                            i19 = 1;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("user_id", strSubstring3);
                                                        } else {
                                                            Bundle bundleA026 = C83593uQ.A02(strSubstring10, strSubstring3, bundle5);
                                                            if (bundleA026 != null) {
                                                                bundle5 = bundleA026;
                                                            } else {
                                                                z6 = true;
                                                            }
                                                        }
                                                    }
                                                } else if (C83593uQ.A07(C0RG.A0C, i19, 1, 1, z6) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.friending.intent.FriendRequestHomeIntentHandler", str)) != null) {
                                                    str4 = "fb-messenger://friend_request_folder?user_id={user_id}";
                                                }
                                            }
                                        }
                                    } else if (22 < length && cArr[22] == '?') {
                                        i18 = 23;
                                        i4 = length - i18;
                                        String strA0J52 = AbstractC76803hP.A0J(cArr, i18, i4);
                                        length4 = 0;
                                        Bundle bundle52 = null;
                                        int i192 = 0;
                                        boolean z62 = false;
                                        while (true) {
                                            if (length4 < i4) {
                                            }
                                        }
                                    }
                                } else {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.friending.intent.FriendRequestHomeIntentHandler", str);
                                    if (intentA00 != null) {
                                        str4 = "fb-messenger://friend_request_folder";
                                        intentA00.putExtra("matched_pattern", str4);
                                        intentA00.putExtra("access_scope", "SAME_APP");
                                    }
                                }
                            }
                            str10 = "enforce_scope";
                            z = true;
                            intentA00.putExtra(str10, z);
                            intentA00.putExtra("access_domains", "[]");
                            i5 = 1166;
                            intentA00.putExtra("fragment_type", i5);
                            intentA00.putExtra("access_fbpermissions", "[]");
                            intentA00.putExtra("app_set", "[]");
                            return intentA00;
                        }
                        if (C83593uQ.A08("q_settings", cArr, 2)) {
                            if (12 < length) {
                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.nativepagereply.faq.intent.BusinessInboxFAQIntentHandler", str, cArr, 12);
                                if (intentA00 != null) {
                                    str7 = "fb-messenger://faq_settings";
                                    intentA00.putExtra("matched_pattern", str7);
                                    intentA00.putExtra("access_scope", str15);
                                    str10 = "enforce_scope";
                                    z = true;
                                    intentA00.putExtra(str10, z);
                                    intentA00.putExtra("access_domains", "[]");
                                    i5 = 1166;
                                    intentA00.putExtra("fragment_type", i5);
                                    intentA00.putExtra("access_fbpermissions", "[]");
                                    intentA00.putExtra("app_set", "[]");
                                    return intentA00;
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.nativepagereply.faq.intent.BusinessInboxFAQIntentHandler", str);
                                if (intentA00 != null) {
                                    str5 = "fb-messenger://faq_settings";
                                    intentA00.putExtra("matched_pattern", str5);
                                    intentA00.putExtra("access_scope", str3);
                                    str10 = "enforce_scope";
                                    z = true;
                                    intentA00.putExtra(str10, z);
                                    intentA00.putExtra("access_domains", "[]");
                                    i5 = 1166;
                                    intentA00.putExtra("fragment_type", i5);
                                    intentA00.putExtra("access_fbpermissions", "[]");
                                    intentA00.putExtra("app_set", "[]");
                                    return intentA00;
                                }
                            }
                        }
                    }
                    break;
                case 'g':
                    str3 = "ALL_FAMILY";
                    if (1 < length) {
                        char c32 = cArr[1];
                        if (c32 != 'm') {
                            if (c32 == 'r' && C83593uQ.A08("oup", cArr, 2) && 5 < length) {
                                char c33 = cArr[5];
                                if (c33 != '-') {
                                    if (c33 != 'c') {
                                        if (c33 != 's') {
                                            if (c33 == 't' && C83593uQ.A08("hreadfbid", cArr, 6)) {
                                                if (15 < length) {
                                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.GroupThreadIntentHandler", str, cArr, 15);
                                                    if (intentA00 != null) {
                                                        strA00 = "fb-messenger://groupthreadfbid";
                                                        intentA00.putExtra("matched_pattern", strA00);
                                                        intentA00.putExtra("access_scope", "ALL_FAMILY");
                                                    }
                                                } else {
                                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.GroupThreadIntentHandler", str);
                                                    if (intentA00 != null) {
                                                        str5 = "fb-messenger://groupthreadfbid";
                                                        intentA00.putExtra("matched_pattern", str5);
                                                        intentA00.putExtra("access_scope", str3);
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("tab", cArr, 6)) {
                                            intentA00 = 9 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.groups.tab.GroupsTabIntentHandler", str, cArr, 9) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.groups.tab.GroupsTabIntentHandler", str);
                                            if (intentA00 != null) {
                                                str7 = "fb-messenger://groupstab";
                                                intentA00.putExtra("matched_pattern", str7);
                                                intentA00.putExtra("access_scope", str15);
                                            }
                                        }
                                    } else if (C83593uQ.A08("ompose", cArr, 6)) {
                                        intentA00 = 12 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.groups.create.GroupComposeIntentHandler", str, cArr, 12) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.groups.create.GroupComposeIntentHandler", str);
                                        if (intentA00 != null) {
                                            str7 = "fb-messenger://groupcompose";
                                            intentA00.putExtra("matched_pattern", str7);
                                            intentA00.putExtra("access_scope", str15);
                                        }
                                    }
                                } else if (C83593uQ.A08("thread", cArr, 6)) {
                                    intentA00 = 12 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.GroupThreadIntentHandler", str, cArr, 12) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.GroupThreadIntentHandler", str);
                                    if (intentA00 != null) {
                                        strA00 = "fb-messenger://group-thread";
                                        intentA00.putExtra("matched_pattern", strA00);
                                        intentA00.putExtra("access_scope", "ALL_FAMILY");
                                    }
                                }
                                str10 = "enforce_scope";
                                z = true;
                                intentA00.putExtra(str10, z);
                                intentA00.putExtra("access_domains", "[]");
                                i5 = 1166;
                                intentA00.putExtra("fragment_type", i5);
                                intentA00.putExtra("access_fbpermissions", "[]");
                                intentA00.putExtra("app_set", "[]");
                                return intentA00;
                            }
                        } else if (C83593uQ.A08("ail_confirmation", cArr, 2)) {
                            intentA00 = 18 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.contactacquisition.GmailAcquisitionIntentHandler", str, cArr, 18) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.contactacquisition.GmailAcquisitionIntentHandler", str);
                            if (intentA00 != null) {
                                str4 = "fb-messenger://gmail_confirmation";
                                intentA00.putExtra("matched_pattern", str4);
                                intentA00.putExtra("access_scope", "SAME_APP");
                                str10 = "enforce_scope";
                                z = true;
                                intentA00.putExtra(str10, z);
                                intentA00.putExtra("access_domains", "[]");
                                i5 = 1166;
                                intentA00.putExtra("fragment_type", i5);
                                intentA00.putExtra("access_fbpermissions", "[]");
                                intentA00.putExtra("app_set", "[]");
                                return intentA00;
                            }
                        }
                    }
                    break;
                case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                    str3 = "SAME_APP";
                    if (C83593uQ.A08("zw_launcher", cArr, 1)) {
                        if (12 < length) {
                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.horizonaccountlinkdeeplink.HorizonAccountLinkDeepLinkHandler", str, cArr, 12);
                            if (intentA00 != null) {
                                str4 = "fb-messenger://hzw_launcher";
                                intentA00.putExtra("matched_pattern", str4);
                                intentA00.putExtra("access_scope", "SAME_APP");
                                str10 = "enforce_scope";
                                z = true;
                                intentA00.putExtra(str10, z);
                                intentA00.putExtra("access_domains", "[]");
                                i5 = 1166;
                                intentA00.putExtra("fragment_type", i5);
                                intentA00.putExtra("access_fbpermissions", "[]");
                                intentA00.putExtra("app_set", "[]");
                                return intentA00;
                            }
                        } else {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.horizonaccountlinkdeeplink.HorizonAccountLinkDeepLinkHandler", str);
                            if (intentA00 != null) {
                                str5 = "fb-messenger://hzw_launcher";
                                intentA00.putExtra("matched_pattern", str5);
                                intentA00.putExtra("access_scope", str3);
                                str10 = "enforce_scope";
                                z = true;
                                intentA00.putExtra(str10, z);
                                intentA00.putExtra("access_domains", "[]");
                                i5 = 1166;
                                intentA00.putExtra("fragment_type", i5);
                                intentA00.putExtra("access_fbpermissions", "[]");
                                intentA00.putExtra("app_set", "[]");
                                return intentA00;
                            }
                        }
                    }
                    break;
                case 'i':
                    str14 = "SAME_KEY";
                    str3 = "SAME_APP";
                    if (1 < length && cArr[1] == 'n' && 2 < length) {
                        char c34 = cArr[2];
                        if (c34 != '_') {
                            if (c34 != 'b') {
                                if (c34 != 's') {
                                    if (c34 == 't' && C83593uQ.A08("erop_", cArr, 3) && 8 < length) {
                                        char c35 = cArr[8];
                                        if (c35 != 'g') {
                                            if (c35 == 'o' && C83593uQ.A08("ne_to_one", cArr, 9)) {
                                                if (18 < length) {
                                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.cuckoo.intents.InteropOneToOneThreadIntentHandler", str, cArr, 18);
                                                    if (intentA00 != null) {
                                                        str7 = "fb-messenger://interop_one_to_one";
                                                        intentA00.putExtra("matched_pattern", str7);
                                                        intentA00.putExtra("access_scope", str15);
                                                    }
                                                } else {
                                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.cuckoo.intents.InteropOneToOneThreadIntentHandler", str);
                                                    if (intentA00 != null) {
                                                        str8 = "fb-messenger://interop_one_to_one";
                                                        intentA00.putExtra("matched_pattern", str8);
                                                        intentA00.putExtra("access_scope", str14);
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("roup", cArr, 9)) {
                                            intentA00 = 13 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.cuckoo.intents.InteropGroupThreadIntentHandler", str, cArr, 13) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.cuckoo.intents.InteropGroupThreadIntentHandler", str);
                                            if (intentA00 != null) {
                                                str4 = "fb-messenger://interop_group";
                                                intentA00.putExtra("matched_pattern", str4);
                                                intentA00.putExtra("access_scope", "SAME_APP");
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("tant_", cArr, 3) && 8 < length) {
                                    char c36 = cArr[8];
                                    if (c36 != 'g') {
                                        if (c36 == 'r' && C83593uQ.A08("eply", cArr, 9)) {
                                            if (13 < length) {
                                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.nativepagereply.plugins.autoreply.deeplink.BiiMAutoReplyIntentHandler", str, cArr, 13);
                                                if (intentA00 != null) {
                                                    str4 = "fb-messenger://instant_reply";
                                                    intentA00.putExtra("matched_pattern", str4);
                                                    intentA00.putExtra("access_scope", "SAME_APP");
                                                }
                                            } else {
                                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.nativepagereply.plugins.autoreply.deeplink.BiiMAutoReplyIntentHandler", str);
                                                if (intentA00 != null) {
                                                    str5 = "fb-messenger://instant_reply";
                                                    intentA00.putExtra("matched_pattern", str5);
                                                    intentA00.putExtra("access_scope", str3);
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("ames", cArr, 9)) {
                                        if (13 < length) {
                                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.quicksilver.InstantGamePlayIntentHandler", str, cArr, 13);
                                            if (intentA00 != null) {
                                                str4 = "fb-messenger://instant_games";
                                                intentA00.putExtra("matched_pattern", str4);
                                                intentA00.putExtra("access_scope", "SAME_APP");
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.quicksilver.InstantGamePlayIntentHandler", str);
                                            if (intentA00 != null) {
                                                str5 = "fb-messenger://instant_games";
                                                intentA00.putExtra("matched_pattern", str5);
                                                intentA00.putExtra("access_scope", str3);
                                            }
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("ox_bulk_thread_deletion", cArr, 3)) {
                                if (26 >= length) {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.history.intent.ChatHistoryDeletionIntentHandler", str);
                                    if (intentA00 != null) {
                                        str5 = "fb-messenger://inbox_bulk_thread_deletion";
                                        intentA00.putExtra("matched_pattern", str5);
                                        intentA00.putExtra("access_scope", str3);
                                    }
                                } else if (cArr[26] == '_' && C83593uQ.A08("with_nux", cArr, 27)) {
                                    if (35 < length) {
                                        intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.history.nux.handler.ChatHistoryDeletionNuxDeeplinkHandler", str, cArr, 35);
                                        if (intentA00 != null) {
                                            str7 = "fb-messenger://inbox_bulk_thread_deletion_with_nux";
                                            intentA00.putExtra("matched_pattern", str7);
                                            intentA00.putExtra("access_scope", str15);
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.history.nux.handler.ChatHistoryDeletionNuxDeeplinkHandler", str);
                                        if (intentA00 != null) {
                                            str8 = "fb-messenger://inbox_bulk_thread_deletion_with_nux";
                                            intentA00.putExtra("matched_pattern", str8);
                                            intentA00.putExtra("access_scope", str14);
                                        }
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("thread_event_creation", cArr, 3)) {
                            if (24 < length) {
                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.events.creation.intent.LegacyCommunityMessagingEventCreationIntentHandler", str, cArr, 24);
                                if (intentA00 != null) {
                                    str7 = "fb-messenger://in_thread_event_creation";
                                    intentA00.putExtra("matched_pattern", str7);
                                    intentA00.putExtra("access_scope", str15);
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.events.creation.intent.LegacyCommunityMessagingEventCreationIntentHandler", str);
                                if (intentA00 != null) {
                                    str8 = "fb-messenger://in_thread_event_creation";
                                    intentA00.putExtra("matched_pattern", str8);
                                    intentA00.putExtra("access_scope", str14);
                                }
                            }
                        }
                        str10 = "enforce_scope";
                        z = true;
                        intentA00.putExtra(str10, z);
                        intentA00.putExtra("access_domains", "[]");
                        i5 = 1166;
                        intentA00.putExtra("fragment_type", i5);
                        intentA00.putExtra("access_fbpermissions", "[]");
                        intentA00.putExtra("app_set", "[]");
                        return intentA00;
                    }
                    break;
                case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                    if (1 < length) {
                        char c37 = cArr[1];
                        if (c37 != 'e') {
                            if (c37 != 'o') {
                                if (c37 == 's') {
                                    intentA00 = 2 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.locationsharing.LocationSharingUriIntentHandler", str, cArr, 2) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.locationsharing.LocationSharingUriIntentHandler", str);
                                    if (intentA00 != null) {
                                        str7 = "fb-messenger://ls";
                                        intentA00.putExtra("matched_pattern", str7);
                                        intentA00.putExtra("access_scope", str15);
                                    }
                                }
                            } else if (C83593uQ.A08("gin", cArr, 2)) {
                                intentA00 = 5 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.mreg.MSiteRegNonceIntentHandler", str, cArr, 5) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.mreg.MSiteRegNonceIntentHandler", str);
                                if (intentA00 != null) {
                                    str9 = "fb-messenger://login";
                                    intentA00.putExtra("matched_pattern", str9);
                                    intentA00.putExtra("access_scope", "PUBLIC");
                                    str10 = "enforce_scope";
                                    z = false;
                                    intentA00.putExtra(str10, z);
                                    intentA00.putExtra("access_domains", "[]");
                                    i5 = 1166;
                                    intentA00.putExtra("fragment_type", i5);
                                    intentA00.putExtra("access_fbpermissions", "[]");
                                    intentA00.putExtra("app_set", "[]");
                                    return intentA00;
                                }
                            }
                        } else if (C83593uQ.A08("ad_gen_bulk_outreach", cArr, 2)) {
                            intentA00 = 22 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.intentskt.LeadGenBulkOutreachIntentHandler", str, cArr, 22) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.LeadGenBulkOutreachIntentHandler", str);
                            if (intentA00 != null) {
                                str7 = "fb-messenger://lead_gen_bulk_outreach";
                                intentA00.putExtra("matched_pattern", str7);
                                intentA00.putExtra("access_scope", str15);
                            }
                        }
                        str10 = "enforce_scope";
                        z = true;
                        intentA00.putExtra(str10, z);
                        intentA00.putExtra("access_domains", "[]");
                        i5 = 1166;
                        intentA00.putExtra("fragment_type", i5);
                        intentA00.putExtra("access_fbpermissions", "[]");
                        intentA00.putExtra("app_set", "[]");
                        return intentA00;
                    }
                    break;
                case 'm':
                    str15 = "ALL_FAMILY";
                    if (1 < length) {
                        char c38 = cArr[1];
                        if (c38 == 'a') {
                            str3 = "SAME_KEY";
                            if (2 < length) {
                                char c39 = cArr[2];
                                if (c39 != 'g') {
                                    if (c39 != 'n') {
                                        if (c39 == 'r' && C83593uQ.A08("ketplace", cArr, 3)) {
                                            if (11 < length) {
                                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.GroupThreadIntentHandler", str, cArr, 11);
                                                if (intentA00 != null) {
                                                    strA00 = "fb-messenger://marketplace";
                                                    intentA00.putExtra("matched_pattern", strA00);
                                                    intentA00.putExtra("access_scope", "ALL_FAMILY");
                                                }
                                            } else {
                                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.GroupThreadIntentHandler", str);
                                                if (intentA00 != null) {
                                                    str7 = "fb-messenger://marketplace";
                                                    intentA00.putExtra("matched_pattern", str7);
                                                    intentA00.putExtra("access_scope", str15);
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("age_qa_private_reply", cArr, 3)) {
                                        if (23 < length) {
                                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.commerce.qa.manageprivatereply.intent.QAManagePrivateReplyIntentHandler", str, cArr, 23);
                                            if (intentA00 != null) {
                                                str6 = "fb-messenger://manage_qa_private_reply";
                                                intentA00.putExtra("matched_pattern", str6);
                                                intentA00.putExtra("access_scope", "SAME_KEY");
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.commerce.qa.manageprivatereply.intent.QAManagePrivateReplyIntentHandler", str);
                                            if (intentA00 != null) {
                                                str5 = "fb-messenger://manage_qa_private_reply";
                                                intentA00.putExtra("matched_pattern", str5);
                                                intentA00.putExtra("access_scope", str3);
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("ical/response", cArr, 3) && 16 < length) {
                                    int i21 = 17;
                                    char c40 = cArr[16];
                                    if (c40 != '/') {
                                        if (c40 == '?') {
                                            i2 = length - i21;
                                            String strA0J6 = AbstractC76803hP.A0J(cArr, i21, i2);
                                            Bundle bundle6 = null;
                                            length2 = 0;
                                            int i22 = 0;
                                            boolean z7 = false;
                                            while (true) {
                                                if (length2 < i2) {
                                                    int iA015 = A01(strA0J6, length2);
                                                    if (iA015 < 0) {
                                                        break;
                                                    } else {
                                                        String strSubstring11 = strA0J6.substring(length2, iA015);
                                                        int iA005 = A00(strA0J6, iA015);
                                                        int i23 = iA015 + 1;
                                                        if (iA005 > 0) {
                                                            strSubstring = strA0J6.substring(i23, iA005);
                                                            length2 = iA005 + 1;
                                                        } else {
                                                            strSubstring = strA0J6.substring(i23);
                                                            length2 = strA0J6.length();
                                                        }
                                                        switch (strSubstring11.hashCode()) {
                                                            case -1562235024:
                                                                if (!strSubstring11.equals("thread_id")) {
                                                                    bundleA02 = C83593uQ.A02(strSubstring11, strSubstring, bundle6);
                                                                    if (bundleA02 == null) {
                                                                        z7 = true;
                                                                        break;
                                                                    } else {
                                                                        bundle6 = bundleA02;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    i22 |= 4;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    bundleA0E.putString("thread_id", strSubstring);
                                                                    break;
                                                                }
                                                            case 180726021:
                                                                if (strSubstring11.equals("task_name")) {
                                                                    i22 |= 2;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    bundleA0E.putString("task_name", strSubstring);
                                                                    break;
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring11, strSubstring, bundle6);
                                                                    if (bundleA02 == null) {
                                                                    }
                                                                }
                                                                break;
                                                            case 1847552473:
                                                                if (strSubstring11.equals("response_id")) {
                                                                    i22 |= 1;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    bundleA0E.putString("response_id", strSubstring);
                                                                    break;
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring11, strSubstring, bundle6);
                                                                    if (bundleA02 == null) {
                                                                    }
                                                                }
                                                                break;
                                                            case 1931046991:
                                                                if (strSubstring11.equals("thread_type")) {
                                                                    i22 |= 8;
                                                                    bundleA0E = A0E(bundleA0E);
                                                                    bundleA0E.putString("thread_type", strSubstring);
                                                                    break;
                                                                } else {
                                                                    bundleA02 = C83593uQ.A02(strSubstring11, strSubstring, bundle6);
                                                                    if (bundleA02 == null) {
                                                                    }
                                                                }
                                                                break;
                                                            default:
                                                                bundleA02 = C83593uQ.A02(strSubstring11, strSubstring, bundle6);
                                                                if (bundleA02 == null) {
                                                                }
                                                                break;
                                                        }
                                                    }
                                                } else if (C83593uQ.A07(C0RG.A0C, i22, 15, 15, z7) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.magicmessenger.deeplinks.MetaAiTaskResponseIntentHandler", str)) != null) {
                                                    str4 = "fb-messenger://magical/response?task_name={task_name}&response_id={response_id}&thread_id={thread_id}&thread_type={thread_type}";
                                                }
                                            }
                                        }
                                    } else if (17 < length && cArr[17] == '?') {
                                        i21 = 18;
                                        i2 = length - i21;
                                        String strA0J62 = AbstractC76803hP.A0J(cArr, i21, i2);
                                        Bundle bundle62 = null;
                                        length2 = 0;
                                        int i222 = 0;
                                        boolean z72 = false;
                                        while (true) {
                                            if (length2 < i2) {
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (c38 == 'e') {
                            str3 = "SAME_APP";
                            if (2 < length) {
                                char c41 = cArr[2];
                                if (c41 != 'm') {
                                    if (c41 == 's' && 3 < length && cArr[3] == 's' && 4 < length) {
                                        char c42 = cArr[4];
                                        if (c42 == 'a') {
                                            str15 = "SAME_KEY";
                                            if (C83593uQ.A08("ging_commerce", cArr, 5)) {
                                                if (18 < length) {
                                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.payments.p2m.intents.P2mIntentHandler", str, cArr, 18);
                                                    if (intentA00 != null) {
                                                        str6 = "fb-messenger://messaging_commerce";
                                                        intentA00.putExtra("matched_pattern", str6);
                                                        intentA00.putExtra("access_scope", "SAME_KEY");
                                                    }
                                                } else {
                                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.payments.p2m.intents.P2mIntentHandler", str);
                                                    if (intentA00 != null) {
                                                        str7 = "fb-messenger://messaging_commerce";
                                                        intentA00.putExtra("matched_pattern", str7);
                                                        intentA00.putExtra("access_scope", str15);
                                                    }
                                                }
                                            }
                                        } else if (c42 == 'e' && C83593uQ.A08("nger_kids", cArr, 5)) {
                                            if (14 < length) {
                                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.invites.messengerkids.MessengerKidsIntentHandler", str, cArr, 14);
                                                if (intentA00 != null) {
                                                    str6 = "fb-messenger://messenger_kids";
                                                    intentA00.putExtra("matched_pattern", str6);
                                                    intentA00.putExtra("access_scope", "SAME_KEY");
                                                }
                                            } else {
                                                str15 = "SAME_KEY";
                                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.invites.messengerkids.MessengerKidsIntentHandler", str);
                                                if (intentA00 != null) {
                                                    str7 = "fb-messenger://messenger_kids";
                                                    intentA00.putExtra("matched_pattern", str7);
                                                    intentA00.putExtra("access_scope", str15);
                                                }
                                            }
                                        }
                                    }
                                } else if (3 < length) {
                                    char c43 = cArr[3];
                                    if (c43 != 'b') {
                                        if (c43 == 'o' && C83593uQ.A08("ries/", cArr, 4) && 9 < length) {
                                            char c44 = cArr[9];
                                            if (c44 != 'c') {
                                                if (c44 != 's') {
                                                    if (c44 == 'v' && C83593uQ.A08("iewer", cArr, 10) && 15 < length) {
                                                        int i24 = 16;
                                                        char c45 = cArr[15];
                                                        if (c45 != '/') {
                                                            if (c45 == '?') {
                                                                i3 = length - i24;
                                                                String strA0J7 = AbstractC76803hP.A0J(cArr, i24, i3);
                                                                Bundle bundle7 = null;
                                                                length3 = 0;
                                                                int i25 = 0;
                                                                boolean z8 = false;
                                                                while (true) {
                                                                    if (length3 < i3) {
                                                                        int iA016 = A01(strA0J7, length3);
                                                                        if (iA016 < 0) {
                                                                            break;
                                                                        } else {
                                                                            String strSubstring12 = strA0J7.substring(length3, iA016);
                                                                            int iA006 = A00(strA0J7, iA016);
                                                                            int i26 = iA016 + 1;
                                                                            if (iA006 > 0) {
                                                                                strSubstring2 = strA0J7.substring(i26, iA006);
                                                                                length3 = iA006 + 1;
                                                                            } else {
                                                                                strSubstring2 = strA0J7.substring(i26);
                                                                                length3 = strA0J7.length();
                                                                            }
                                                                            int iHashCode = strSubstring12.hashCode();
                                                                            String strA003 = AbstractC22351AkC.A00(24);
                                                                            switch (iHashCode) {
                                                                                case -1690722221:
                                                                                    if (!strSubstring12.equals("message_id")) {
                                                                                        bundleA022 = C83593uQ.A02(strSubstring12, strSubstring2, bundle7);
                                                                                        if (bundleA022 != null) {
                                                                                            z8 = true;
                                                                                            break;
                                                                                        } else {
                                                                                            bundle7 = bundleA022;
                                                                                            break;
                                                                                        }
                                                                                    } else {
                                                                                        i25 |= 1;
                                                                                        bundleA0E = A0E(bundleA0E);
                                                                                        bundleA0E.putString("message_id", strSubstring2);
                                                                                        break;
                                                                                    }
                                                                                case -1393914245:
                                                                                    if (strSubstring12.equals(strA003)) {
                                                                                        i25 |= 2;
                                                                                        bundleA0E = A0E(bundleA0E);
                                                                                        bundleA0E.putString(strA003, strSubstring2);
                                                                                        break;
                                                                                    } else {
                                                                                        bundleA022 = C83593uQ.A02(strSubstring12, strSubstring2, bundle7);
                                                                                        if (bundleA022 != null) {
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                case 1726613785:
                                                                                    if (strSubstring12.equals("memory_id")) {
                                                                                        i25 |= 4;
                                                                                        bundleA0E = A0E(bundleA0E);
                                                                                        bundleA0E.putString("memory_id", strSubstring2);
                                                                                        break;
                                                                                    } else {
                                                                                        bundleA022 = C83593uQ.A02(strSubstring12, strSubstring2, bundle7);
                                                                                        if (bundleA022 != null) {
                                                                                        }
                                                                                    }
                                                                                    break;
                                                                                default:
                                                                                    bundleA022 = C83593uQ.A02(strSubstring12, strSubstring2, bundle7);
                                                                                    if (bundleA022 != null) {
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        Integer num = C0RG.A0C;
                                                                        if (!C83593uQ.A07(num, i25, 6, 6, z8)) {
                                                                            if (C83593uQ.A07(num, i25, 1, 1, z8) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.memories.intent.MemoriesViewerIntentHandler", str)) != null) {
                                                                                str8 = "fb-messenger://memories/viewer?message_id={message_id}";
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.memories.intent.MemoriesViewerIntentHandler", str);
                                                                            if (intentA00 != null) {
                                                                                str8 = "fb-messenger://memories/viewer?memory_id={memory_id}&entrypoint_type={entrypoint_type}";
                                                                                break;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else if (16 < length && cArr[16] == '?') {
                                                            i24 = 17;
                                                            i3 = length - i24;
                                                            String strA0J72 = AbstractC76803hP.A0J(cArr, i24, i3);
                                                            Bundle bundle72 = null;
                                                            length3 = 0;
                                                            int i252 = 0;
                                                            boolean z82 = false;
                                                            while (true) {
                                                                if (length3 < i3) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (C83593uQ.A08("ettings", cArr, 10)) {
                                                    if (17 < length) {
                                                        intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.memories.intent.MemoriesSettingsIntentHandler", str, cArr, 17);
                                                        if (intentA00 != null) {
                                                            str4 = "fb-messenger://memories/settings";
                                                            intentA00.putExtra("matched_pattern", str4);
                                                            intentA00.putExtra("access_scope", "SAME_APP");
                                                        }
                                                    } else {
                                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.memories.intent.MemoriesSettingsIntentHandler", str);
                                                        if (intentA00 != null) {
                                                            str5 = "fb-messenger://memories/settings";
                                                            intentA00.putExtra("matched_pattern", str5);
                                                            intentA00.putExtra("access_scope", str3);
                                                        }
                                                    }
                                                }
                                            } else if (C83593uQ.A08("onsent", cArr, 10)) {
                                                if (16 < length) {
                                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.memories.intent.MemoriesConsentIntentHandler", str, cArr, 16);
                                                    if (intentA00 != null) {
                                                        str4 = "fb-messenger://memories/consent";
                                                        intentA00.putExtra("matched_pattern", str4);
                                                        intentA00.putExtra("access_scope", "SAME_APP");
                                                    }
                                                } else {
                                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.memories.intent.MemoriesConsentIntentHandler", str);
                                                    if (intentA00 != null) {
                                                        str5 = "fb-messenger://memories/consent";
                                                        intentA00.putExtra("matched_pattern", str5);
                                                        intentA00.putExtra("access_scope", str3);
                                                    }
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("er_chat_suggestion", cArr, 4)) {
                                        intentA00 = 22 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.intent.CommunitySuggestChatIntentHandler", str, cArr, 22) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.intent.CommunitySuggestChatIntentHandler", str);
                                        if (intentA00 != null) {
                                            str6 = "fb-messenger://member_chat_suggestion";
                                            intentA00.putExtra("matched_pattern", str6);
                                            intentA00.putExtra("access_scope", "SAME_KEY");
                                        }
                                    }
                                }
                            }
                        } else if (c38 != 'o') {
                            if (c38 == 'p' && C83593uQ.A08("_door_exchange", cArr, 2)) {
                                if (16 < length) {
                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.marketplace.meetingplan.deeplink.MeetingPlanIntentHandler", str, cArr, 16);
                                    if (intentA00 != null) {
                                        str4 = "fb-messenger://mp_door_exchange";
                                        intentA00.putExtra("matched_pattern", str4);
                                        intentA00.putExtra("access_scope", "SAME_APP");
                                    }
                                } else {
                                    str15 = "SAME_APP";
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.marketplace.meetingplan.deeplink.MeetingPlanIntentHandler", str);
                                    if (intentA00 != null) {
                                        str7 = "fb-messenger://mp_door_exchange";
                                        intentA00.putExtra("matched_pattern", str7);
                                        intentA00.putExtra("access_scope", str15);
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("ntage", cArr, 2)) {
                            if (7 < length) {
                                char c46 = cArr[7];
                                if (c46 != '_') {
                                    if (c46 == 'a' && C83593uQ.A08("udiencepicker", cArr, 8)) {
                                        intentA00 = 21 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.montage.audience.picker.MontageAudiencePickerIntentHandler", str, cArr, 21) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.montage.audience.picker.MontageAudiencePickerIntentHandler", str);
                                        if (intentA00 != null) {
                                            str6 = "fb-messenger://montageaudiencepicker";
                                            intentA00.putExtra("matched_pattern", str6);
                                            intentA00.putExtra("access_scope", "SAME_KEY");
                                        }
                                    }
                                } else if (C83593uQ.A08("mediapicker", cArr, 8)) {
                                    intentA00 = 19 < length ? C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.montage.composer.MontageMediaPickerIntentHandler", str, cArr, 19) : C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.montage.composer.MontageMediaPickerIntentHandler", str);
                                    if (intentA00 != null) {
                                        str4 = "fb-messenger://montage_mediapicker";
                                        intentA00.putExtra("matched_pattern", str4);
                                        intentA00.putExtra("access_scope", "SAME_APP");
                                    }
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.montage.viewer.MontageViewerIntenHandler", str);
                                if (intentA00 != null) {
                                    str4 = "fb-messenger://montage";
                                    intentA00.putExtra("matched_pattern", str4);
                                    intentA00.putExtra("access_scope", "SAME_APP");
                                }
                            }
                        }
                        str10 = "enforce_scope";
                        z = true;
                        intentA00.putExtra(str10, z);
                        intentA00.putExtra("access_domains", "[]");
                        i5 = 1166;
                        intentA00.putExtra("fragment_type", i5);
                        intentA00.putExtra("access_fbpermissions", "[]");
                        intentA00.putExtra("app_set", "[]");
                        return intentA00;
                    }
                    break;
            }
        }
        return A08(context, c4uo, str, str2, cArr, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:1047:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:1062:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:1068:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:1072:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:1290:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:1354:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:1392:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:1839:0x0d6f  */
    /* JADX WARN: Removed duplicated region for block: B:1964:0x04d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1977:0x05d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1990:0x0677 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2003:0x0dc1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A08(Context context, C4UO c4uo, String str, String str2, char[] cArr, int i) {
        Intent intentA00;
        Intent intentA002;
        String str3;
        Intent intentA01;
        String strA00;
        String strA002;
        String str4;
        String str5;
        int i2;
        int i3;
        String strA003;
        int i4;
        int length;
        String strSubstring;
        int i5;
        int length2;
        String strSubstring2;
        int i6;
        int length3;
        String strSubstring3;
        int i7;
        int length4;
        String strSubstring4;
        String str6;
        int i8;
        String str7;
        String str8;
        Integer num;
        String str9;
        Intent intentA003;
        Intent intentA012;
        int i9;
        String strA004;
        String str10;
        Integer num2;
        String str11;
        Intent intentA013;
        if ("fb-messenger-sametask".equals(str2) && i > 0) {
            char c = cArr[0];
            if (c != 'g') {
                String str12 = "SAME_APP";
                if (c != 'm') {
                    if (c != 'r') {
                        if (c == 't' && C83593uQ.A08("hreadsettings", cArr, 1)) {
                            strA004 = AbstractC165597oP.A00(38);
                            if (14 < i) {
                                Intent intentA014 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.neue.threadsettings.ThreadSettingsIntentHandler", str, cArr, 14);
                                if (intentA014 != null) {
                                    intentA014.putExtra("matched_pattern", strA004);
                                    intentA014.putExtra("access_scope", "SAME_APP");
                                    intentA014.putExtra("enforce_scope", true);
                                    intentA014.putExtra("access_domains", "[]");
                                    A0G(intentA014);
                                    return intentA014;
                                }
                            } else {
                                str10 = "com.facebook.messaging.neue.threadsettings.ThreadSettingsIntentHandler";
                                intentA003 = C83593uQ.A00(context, null, c4uo, str10, str);
                                if (intentA003 != null) {
                                    intentA003.putExtra("matched_pattern", strA004);
                                    intentA003.putExtra("access_scope", str12);
                                    intentA003.putExtra("enforce_scope", true);
                                    intentA003.putExtra("access_domains", "[]");
                                    A0G(intentA003);
                                    return intentA003;
                                }
                            }
                        }
                    } else if (C83593uQ.A08("tccall", cArr, 1)) {
                        i8 = 7;
                        str7 = "fb-messenger-sametask://rtccall";
                        if (7 < i) {
                            num = C0RG.A0C;
                            str9 = "com.facebook.rtc.intent.StartCallIntentHandler";
                            intentA012 = C83593uQ.A01(context, c4uo, num, str9, str, cArr, i8);
                            if (intentA012 != null) {
                                intentA012.putExtra("matched_pattern", str7);
                                intentA012.putExtra("access_scope", "SAME_KEY");
                                intentA012.putExtra("enforce_scope", true);
                                intentA012.putExtra("access_domains", "[]");
                                A0G(intentA012);
                                return intentA012;
                            }
                        } else {
                            str8 = "com.facebook.rtc.intent.StartCallIntentHandler";
                            intentA003 = C83593uQ.A00(context, null, c4uo, str8, str);
                            if (intentA003 != null) {
                                intentA003.putExtra("matched_pattern", str7);
                                intentA003.putExtra("access_scope", "SAME_KEY");
                                intentA003.putExtra("enforce_scope", true);
                                intentA003.putExtra("access_domains", "[]");
                                A0G(intentA003);
                                return intentA003;
                            }
                        }
                    }
                } else if (1 < i) {
                    char c2 = cArr[1];
                    if (c2 != 'a') {
                        if (c2 == 'o' && C83593uQ.A08("ntage_mediapicker", cArr, 2)) {
                            i9 = 19;
                            strA004 = "fb-messenger-sametask://montage_mediapicker";
                            if (19 < i) {
                                num2 = C0RG.A0C;
                                str11 = "com.facebook.messaging.montage.composer.MontageMediaPickerIntentHandler";
                                intentA013 = C83593uQ.A01(context, c4uo, num2, str11, str, cArr, i9);
                                if (intentA013 != null) {
                                    intentA013.putExtra("matched_pattern", strA004);
                                    intentA013.putExtra("access_scope", str12);
                                    intentA013.putExtra("enforce_scope", true);
                                    intentA013.putExtra("access_domains", "[]");
                                    A0G(intentA013);
                                    return intentA013;
                                }
                            } else {
                                str10 = "com.facebook.messaging.montage.composer.MontageMediaPickerIntentHandler";
                                intentA003 = C83593uQ.A00(context, null, c4uo, str10, str);
                                if (intentA003 != null) {
                                }
                            }
                        }
                    } else if (C83593uQ.A08("rketplace", cArr, 2)) {
                        i9 = 11;
                        str12 = "ALL_FAMILY";
                        strA004 = "fb-messenger-sametask://marketplace";
                        if (11 < i) {
                            num2 = C0RG.A0C;
                            str11 = "com.facebook.messaging.threads.intents.GroupThreadIntentHandler";
                            intentA013 = C83593uQ.A01(context, c4uo, num2, str11, str, cArr, i9);
                            if (intentA013 != null) {
                            }
                        } else {
                            str10 = "com.facebook.messaging.threads.intents.GroupThreadIntentHandler";
                            intentA003 = C83593uQ.A00(context, null, c4uo, str10, str);
                            if (intentA003 != null) {
                            }
                        }
                    }
                }
            } else if (C83593uQ.A08("roupcompose", cArr, 1)) {
                i8 = 12;
                str7 = "fb-messenger-sametask://groupcompose";
                if (12 < i) {
                    num = C0RG.A0C;
                    str9 = "com.facebook.messaging.groups.create.GroupComposeIntentHandler";
                    intentA012 = C83593uQ.A01(context, c4uo, num, str9, str, cArr, i8);
                    if (intentA012 != null) {
                    }
                } else {
                    str8 = "com.facebook.messaging.groups.create.GroupComposeIntentHandler";
                    intentA003 = C83593uQ.A00(context, null, c4uo, str8, str);
                    if (intentA003 != null) {
                    }
                }
            }
        }
        if ("fb-messenger-secure".equals(str2) && i > 0) {
            boolean z = false;
            char c3 = cArr[0];
            String str13 = "SAME_KEY";
            switch (c3) {
                case 'a':
                    if (1 < i) {
                        char c4 = cArr[1];
                        if (c4 != 'c') {
                            if (c4 != 'd') {
                                if (c4 != 'i') {
                                    if (c4 != 'n') {
                                        if (c4 != 'p') {
                                            if (c4 != 'r') {
                                                if (c4 != 'u') {
                                                    if (c4 == 'v' && C83593uQ.A08("atar", cArr, 2)) {
                                                        if (6 >= i) {
                                                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.avatar.deeplink.AvatarEditorDeeplinkHandler", str);
                                                            if (intentA002 != null) {
                                                                str6 = "fb-messenger-secure://avatar";
                                                                intentA002.putExtra("matched_pattern", str6);
                                                                intentA002.putExtra("access_scope", "SAME_APP");
                                                                z = true;
                                                                intentA002.putExtra("enforce_scope", z);
                                                                intentA002.putExtra("access_domains", "[]");
                                                                i2 = 1166;
                                                            }
                                                        } else if (cArr[6] == '_' && C83593uQ.A08("privacy_settings", cArr, 7)) {
                                                            if (23 < i) {
                                                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.avatar.socialstickers.deeplink.AvatarPrivacySettingsDeeplinkHandler", str, cArr, 23);
                                                                if (intentA01 != null) {
                                                                    strA00 = "fb-messenger-secure://avatar_privacy_settings";
                                                                    intentA01.putExtra("matched_pattern", strA00);
                                                                    intentA01.putExtra("access_scope", "SAME_KEY");
                                                                    intentA01.putExtra("enforce_scope", true);
                                                                    intentA01.putExtra("access_domains", "[]");
                                                                    i3 = 1166;
                                                                    intentA01.putExtra("fragment_type", i3);
                                                                    intentA01.putExtra("access_fbpermissions", "[]");
                                                                    intentA01.putExtra("app_set", "[]");
                                                                    return intentA01;
                                                                }
                                                            } else {
                                                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.avatar.socialstickers.deeplink.AvatarPrivacySettingsDeeplinkHandler", str);
                                                                if (intentA002 != null) {
                                                                    str3 = "fb-messenger-secure://avatar_privacy_settings";
                                                                    intentA002.putExtra("matched_pattern", str3);
                                                                    intentA002.putExtra("access_scope", "SAME_KEY");
                                                                    z = true;
                                                                    intentA002.putExtra("enforce_scope", z);
                                                                    intentA002.putExtra("access_domains", "[]");
                                                                    i2 = 1166;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else if (C83593uQ.A08("tocompose", cArr, 2)) {
                                                    if (11 < i) {
                                                        intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.autocompose.AutoComposeAuthorityIntentHandler", str, cArr, 11);
                                                        if (intentA01 != null) {
                                                            strA00 = "fb-messenger-secure://autocompose";
                                                            intentA01.putExtra("matched_pattern", strA00);
                                                            intentA01.putExtra("access_scope", "SAME_KEY");
                                                            intentA01.putExtra("enforce_scope", true);
                                                            intentA01.putExtra("access_domains", "[]");
                                                            i3 = 1166;
                                                            intentA01.putExtra("fragment_type", i3);
                                                            intentA01.putExtra("access_fbpermissions", "[]");
                                                            intentA01.putExtra("app_set", "[]");
                                                            return intentA01;
                                                        }
                                                    } else {
                                                        intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.autocompose.AutoComposeAuthorityIntentHandler", str);
                                                        if (intentA002 != null) {
                                                            str3 = "fb-messenger-secure://autocompose";
                                                            intentA002.putExtra("matched_pattern", str3);
                                                            intentA002.putExtra("access_scope", "SAME_KEY");
                                                            z = true;
                                                            intentA002.putExtra("enforce_scope", z);
                                                            intentA002.putExtra("access_domains", "[]");
                                                            i2 = 1166;
                                                        }
                                                    }
                                                }
                                            } else if (2 < i) {
                                                char c5 = cArr[2];
                                                if (c5 != '_') {
                                                    if (c5 == 'm' && C83593uQ.A08("adillo_", cArr, 3) && 10 < i) {
                                                        char c6 = cArr[10];
                                                        if (c6 != 'g') {
                                                            if (c6 == 'o' && C83593uQ.A08("ne_to_one_thread_jid", cArr, 11)) {
                                                                if (31 < i) {
                                                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.intentskt.ArmadilloOneToOneJidIntentHandler", str, cArr, 31);
                                                                    if (intentA01 != null) {
                                                                        strA00 = "fb-messenger-secure://armadillo_one_to_one_thread_jid";
                                                                        intentA01.putExtra("matched_pattern", strA00);
                                                                        intentA01.putExtra("access_scope", "SAME_KEY");
                                                                        intentA01.putExtra("enforce_scope", true);
                                                                        intentA01.putExtra("access_domains", "[]");
                                                                        i3 = 1166;
                                                                        intentA01.putExtra("fragment_type", i3);
                                                                        intentA01.putExtra("access_fbpermissions", "[]");
                                                                        intentA01.putExtra("app_set", "[]");
                                                                        return intentA01;
                                                                    }
                                                                } else {
                                                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.ArmadilloOneToOneJidIntentHandler", str);
                                                                    if (intentA002 != null) {
                                                                        str3 = "fb-messenger-secure://armadillo_one_to_one_thread_jid";
                                                                        intentA002.putExtra("matched_pattern", str3);
                                                                        intentA002.putExtra("access_scope", "SAME_KEY");
                                                                        z = true;
                                                                        intentA002.putExtra("enforce_scope", z);
                                                                        intentA002.putExtra("access_domains", "[]");
                                                                        i2 = 1166;
                                                                    }
                                                                }
                                                            }
                                                        } else if (C83593uQ.A08("roup_thread", cArr, 11)) {
                                                            if (22 >= i) {
                                                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.ArmadilloGroupThreadIntentHandler", str);
                                                                if (intentA002 != null) {
                                                                    str3 = "fb-messenger-secure://armadillo_group_thread";
                                                                    intentA002.putExtra("matched_pattern", str3);
                                                                    intentA002.putExtra("access_scope", "SAME_KEY");
                                                                }
                                                            } else if (cArr[22] == '_' && C83593uQ.A08("jid", cArr, 23)) {
                                                                if (26 < i) {
                                                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.intentskt.ArmadilloGroupJidIntentHandler", str, cArr, 26);
                                                                    if (intentA01 != null) {
                                                                        strA00 = "fb-messenger-secure://armadillo_group_thread_jid";
                                                                        intentA01.putExtra("matched_pattern", strA00);
                                                                        intentA01.putExtra("access_scope", "SAME_KEY");
                                                                        intentA01.putExtra("enforce_scope", true);
                                                                        intentA01.putExtra("access_domains", "[]");
                                                                        i3 = 1166;
                                                                        intentA01.putExtra("fragment_type", i3);
                                                                        intentA01.putExtra("access_fbpermissions", "[]");
                                                                        intentA01.putExtra("app_set", "[]");
                                                                        return intentA01;
                                                                    }
                                                                } else {
                                                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.ArmadilloGroupJidIntentHandler", str);
                                                                    if (intentA002 != null) {
                                                                        str3 = "fb-messenger-secure://armadillo_group_thread_jid";
                                                                        intentA002.putExtra("matched_pattern", str3);
                                                                        intentA002.putExtra("access_scope", "SAME_KEY");
                                                                    }
                                                                }
                                                            }
                                                            z = true;
                                                            intentA002.putExtra("enforce_scope", z);
                                                            intentA002.putExtra("access_domains", "[]");
                                                            i2 = 1166;
                                                        }
                                                    }
                                                } else if (C83593uQ.A08("push_to_session", cArr, 3)) {
                                                    if (18 < i) {
                                                        intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.accountrecovery.deeplink.PushToSessionDeepLink", str, cArr, 18);
                                                        if (intentA01 != null) {
                                                            str5 = "fb-messenger-secure://ar_push_to_session";
                                                            intentA01.putExtra("matched_pattern", str5);
                                                            intentA01.putExtra("access_scope", "SAME_APP");
                                                            intentA01.putExtra("enforce_scope", true);
                                                            intentA01.putExtra("access_domains", "[]");
                                                            i3 = 1166;
                                                            intentA01.putExtra("fragment_type", i3);
                                                            intentA01.putExtra("access_fbpermissions", "[]");
                                                            intentA01.putExtra("app_set", "[]");
                                                            return intentA01;
                                                        }
                                                    } else {
                                                        intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.accountrecovery.deeplink.PushToSessionDeepLink", str);
                                                        if (intentA002 != null) {
                                                            str4 = "fb-messenger-secure://ar_push_to_session";
                                                            intentA002.putExtra("matched_pattern", str4);
                                                            intentA002.putExtra("access_scope", "SAME_APP");
                                                            intentA002.putExtra("enforce_scope", true);
                                                            intentA002.putExtra("access_domains", "[]");
                                                            i2 = 1166;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("p_redirect_account_switch", cArr, 2)) {
                                            if (27 < i) {
                                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.nativepagereply.accountswitch.appredirect.AppRedirectAccountSwitchIntentHandler", str, cArr, 27);
                                                if (intentA01 != null) {
                                                    strA003 = "fb-messenger-secure://app_redirect_account_switch";
                                                    intentA01.putExtra("matched_pattern", strA003);
                                                    intentA01.putExtra("access_scope", "SAME_KEY");
                                                    intentA01.putExtra("enforce_scope", false);
                                                    intentA01.putExtra("access_domains", "[]");
                                                    i3 = 1166;
                                                    intentA01.putExtra("fragment_type", i3);
                                                    intentA01.putExtra("access_fbpermissions", "[]");
                                                    intentA01.putExtra("app_set", "[]");
                                                    return intentA01;
                                                }
                                            } else {
                                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.nativepagereply.accountswitch.appredirect.AppRedirectAccountSwitchIntentHandler", str);
                                                if (intentA002 != null) {
                                                    intentA002.putExtra("matched_pattern", "fb-messenger-secure://app_redirect_account_switch");
                                                    intentA002.putExtra("access_scope", "SAME_KEY");
                                                    intentA002.putExtra("enforce_scope", false);
                                                    intentA002.putExtra("access_domains", "[]");
                                                    i2 = 1166;
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("droid_", cArr, 2) && 8 < i) {
                                        char c7 = cArr[8];
                                        if (c7 != 'd') {
                                            if (c7 == 's' && C83593uQ.A08("torage", cArr, 9)) {
                                                if (15 < i) {
                                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.systemsettings.StorageSettingsIntentHandler", str, cArr, 15);
                                                    if (intentA01 != null) {
                                                        strA00 = "fb-messenger-secure://android_storage";
                                                        intentA01.putExtra("matched_pattern", strA00);
                                                        intentA01.putExtra("access_scope", "SAME_KEY");
                                                        intentA01.putExtra("enforce_scope", true);
                                                        intentA01.putExtra("access_domains", "[]");
                                                        i3 = 1166;
                                                        intentA01.putExtra("fragment_type", i3);
                                                        intentA01.putExtra("access_fbpermissions", "[]");
                                                        intentA01.putExtra("app_set", "[]");
                                                        return intentA01;
                                                    }
                                                } else {
                                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.systemsettings.StorageSettingsIntentHandler", str);
                                                    if (intentA002 != null) {
                                                        str3 = "fb-messenger-secure://android_storage";
                                                        intentA002.putExtra("matched_pattern", str3);
                                                        intentA002.putExtra("access_scope", "SAME_KEY");
                                                        z = true;
                                                        intentA002.putExtra("enforce_scope", z);
                                                        intentA002.putExtra("access_domains", "[]");
                                                        i2 = 1166;
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("ate_time", cArr, 9)) {
                                            if (17 < i) {
                                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.systemsettings.DateTimeSettingsIntentHandler", str, cArr, 17);
                                                if (intentA01 != null) {
                                                    strA00 = "fb-messenger-secure://android_date_time";
                                                    intentA01.putExtra("matched_pattern", strA00);
                                                    intentA01.putExtra("access_scope", "SAME_KEY");
                                                    intentA01.putExtra("enforce_scope", true);
                                                    intentA01.putExtra("access_domains", "[]");
                                                    i3 = 1166;
                                                    intentA01.putExtra("fragment_type", i3);
                                                    intentA01.putExtra("access_fbpermissions", "[]");
                                                    intentA01.putExtra("app_set", "[]");
                                                    return intentA01;
                                                }
                                            } else {
                                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.systemsettings.DateTimeSettingsIntentHandler", str);
                                                if (intentA002 != null) {
                                                    str3 = "fb-messenger-secure://android_date_time";
                                                    intentA002.putExtra("matched_pattern", str3);
                                                    intentA002.putExtra("access_scope", "SAME_KEY");
                                                    z = true;
                                                    intentA002.putExtra("enforce_scope", z);
                                                    intentA002.putExtra("access_domains", "[]");
                                                    i2 = 1166;
                                                }
                                            }
                                        }
                                    }
                                } else if (2 < i && cArr[2] == '_' && 3 < i) {
                                    char c8 = cArr[3];
                                    if (c8 != 'a') {
                                        if (c8 != 'c') {
                                            if (c8 == 's' && C83593uQ.A08("tudio_edit_character", cArr, 4)) {
                                                if (24 < i) {
                                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.aibot.botpicker.ugcbot.profile.deeplink.messenger.AIStudioEditCharacterIntentHandler", str, cArr, 24);
                                                    if (intentA01 != null) {
                                                        str5 = "fb-messenger-secure://ai_studio_edit_character";
                                                        intentA01.putExtra("matched_pattern", str5);
                                                        intentA01.putExtra("access_scope", "SAME_APP");
                                                        intentA01.putExtra("enforce_scope", true);
                                                        intentA01.putExtra("access_domains", "[]");
                                                        i3 = 1166;
                                                        intentA01.putExtra("fragment_type", i3);
                                                        intentA01.putExtra("access_fbpermissions", "[]");
                                                        intentA01.putExtra("app_set", "[]");
                                                        return intentA01;
                                                    }
                                                } else {
                                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.aibot.botpicker.ugcbot.profile.deeplink.messenger.AIStudioEditCharacterIntentHandler", str);
                                                    if (intentA002 != null) {
                                                        str6 = "fb-messenger-secure://ai_studio_edit_character";
                                                        intentA002.putExtra("matched_pattern", str6);
                                                        intentA002.putExtra("access_scope", "SAME_APP");
                                                        z = true;
                                                        intentA002.putExtra("enforce_scope", z);
                                                        intentA002.putExtra("access_domains", "[]");
                                                        i2 = 1166;
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("haracter_create_profile", cArr, 4)) {
                                            if (27 < i) {
                                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.aibot.botpicker.ugcbot.profile.deeplink.messenger.AICharacterCreateProfileIntentHandler", str, cArr, 27);
                                                if (intentA01 != null) {
                                                    str5 = "fb-messenger-secure://ai_character_create_profile";
                                                    intentA01.putExtra("matched_pattern", str5);
                                                    intentA01.putExtra("access_scope", "SAME_APP");
                                                    intentA01.putExtra("enforce_scope", true);
                                                    intentA01.putExtra("access_domains", "[]");
                                                    i3 = 1166;
                                                    intentA01.putExtra("fragment_type", i3);
                                                    intentA01.putExtra("access_fbpermissions", "[]");
                                                    intentA01.putExtra("app_set", "[]");
                                                    return intentA01;
                                                }
                                            } else {
                                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.aibot.botpicker.ugcbot.profile.deeplink.messenger.AICharacterCreateProfileIntentHandler", str);
                                                if (intentA002 != null) {
                                                    str6 = "fb-messenger-secure://ai_character_create_profile";
                                                    intentA002.putExtra("matched_pattern", str6);
                                                    intentA002.putExtra("access_scope", "SAME_APP");
                                                    z = true;
                                                    intentA002.putExtra("enforce_scope", z);
                                                    intentA002.putExtra("access_domains", "[]");
                                                    i2 = 1166;
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("gents", cArr, 4)) {
                                        if (9 < i) {
                                            intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.aibot.quickpromotion.AiBotQPIntentHandler", str, cArr, 9);
                                            if (intentA01 != null) {
                                                str5 = "fb-messenger-secure://ai_agents";
                                                intentA01.putExtra("matched_pattern", str5);
                                                intentA01.putExtra("access_scope", "SAME_APP");
                                                intentA01.putExtra("enforce_scope", true);
                                                intentA01.putExtra("access_domains", "[]");
                                                i3 = 1166;
                                                intentA01.putExtra("fragment_type", i3);
                                                intentA01.putExtra("access_fbpermissions", "[]");
                                                intentA01.putExtra("app_set", "[]");
                                                return intentA01;
                                            }
                                        } else {
                                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.aibot.quickpromotion.AiBotQPIntentHandler", str);
                                            if (intentA002 != null) {
                                                str6 = "fb-messenger-secure://ai_agents";
                                                intentA002.putExtra("matched_pattern", str6);
                                                intentA002.putExtra("access_scope", "SAME_APP");
                                                z = true;
                                                intentA002.putExtra("enforce_scope", z);
                                                intentA002.putExtra("access_domains", "[]");
                                                i2 = 1166;
                                            }
                                        }
                                    }
                                }
                                intentA002.putExtra("fragment_type", i2);
                                intentA002.putExtra("access_fbpermissions", "[]");
                                intentA002.putExtra("app_set", "[]");
                                return intentA002;
                            }
                            if (C83593uQ.A08("d_", cArr, 2) && 4 < i) {
                                char c9 = cArr[4];
                                if (c9 != 'f') {
                                    if (c9 == 'p' && C83593uQ.A08("hone_number_account_center", cArr, 5)) {
                                        if (31 < i) {
                                            intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.upsell.AddPhoneNumberNuxIntentHandler", str, cArr, 31);
                                            if (intentA01 != null) {
                                                str5 = "fb-messenger-secure://add_phone_number_account_center";
                                                intentA01.putExtra("matched_pattern", str5);
                                                intentA01.putExtra("access_scope", "SAME_APP");
                                                intentA01.putExtra("enforce_scope", true);
                                                intentA01.putExtra("access_domains", "[]");
                                                i3 = 1166;
                                                intentA01.putExtra("fragment_type", i3);
                                                intentA01.putExtra("access_fbpermissions", "[]");
                                                intentA01.putExtra("app_set", "[]");
                                                return intentA01;
                                            }
                                        } else {
                                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.upsell.AddPhoneNumberNuxIntentHandler", str);
                                            if (intentA002 != null) {
                                                str4 = "fb-messenger-secure://add_phone_number_account_center";
                                                intentA002.putExtra("matched_pattern", str4);
                                                intentA002.putExtra("access_scope", "SAME_APP");
                                                intentA002.putExtra("enforce_scope", true);
                                                intentA002.putExtra("access_domains", "[]");
                                                i2 = 1166;
                                                intentA002.putExtra("fragment_type", i2);
                                                intentA002.putExtra("access_fbpermissions", "[]");
                                                intentA002.putExtra("app_set", "[]");
                                                return intentA002;
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("riend_in_small_group_request", cArr, 5)) {
                                    if (33 < i) {
                                        int i10 = 34;
                                        char c10 = cArr[33];
                                        if (c10 != '/') {
                                            if (c10 == '?') {
                                                i7 = i - i10;
                                                String strA0J = AbstractC76803hP.A0J(cArr, i10, i7);
                                                length4 = 0;
                                                Bundle bundleA0E = null;
                                                Bundle bundle = null;
                                                int i11 = 0;
                                                boolean z2 = false;
                                                while (true) {
                                                    if (length4 < i7) {
                                                        int iA01 = A01(strA0J, length4);
                                                        if (iA01 < 0) {
                                                            break;
                                                        } else {
                                                            String strSubstring5 = strA0J.substring(length4, iA01);
                                                            int iA00 = A00(strA0J, iA01);
                                                            int i12 = iA01 + 1;
                                                            if (iA00 > 0) {
                                                                strSubstring4 = strA0J.substring(i12, iA00);
                                                                length4 = iA00 + 1;
                                                            } else {
                                                                strSubstring4 = strA0J.substring(i12);
                                                                length4 = strA0J.length();
                                                            }
                                                            if (strSubstring5.equals("user_id")) {
                                                                i11 |= 2;
                                                                bundleA0E = A0E(bundleA0E);
                                                                bundleA0E.putString("user_id", strSubstring4);
                                                            } else if (strSubstring5.equals("target_user_id")) {
                                                                i11 |= 1;
                                                                bundleA0E = A0E(bundleA0E);
                                                                bundleA0E.putString("target_user_id", strSubstring4);
                                                            } else {
                                                                Bundle bundleA02 = C83593uQ.A02(strSubstring5, strSubstring4, bundle);
                                                                if (bundleA02 != null) {
                                                                    bundle = bundleA02;
                                                                } else {
                                                                    z2 = true;
                                                                }
                                                            }
                                                        }
                                                    } else if (C83593uQ.A07(C0RG.A0C, i11, 3, 3, z2) && (intentA002 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.friending.intent.AddFriendInSmallGroupRequestIntentHandler", str)) != null) {
                                                        strA002 = "fb-messenger-secure://add_friend_in_small_group_request?target_user_id={target_user_id}&user_id={user_id}";
                                                    }
                                                }
                                            }
                                        } else if (34 < i && cArr[34] == '?') {
                                            i10 = 35;
                                            i7 = i - i10;
                                            String strA0J2 = AbstractC76803hP.A0J(cArr, i10, i7);
                                            length4 = 0;
                                            Bundle bundleA0E2 = null;
                                            Bundle bundle2 = null;
                                            int i112 = 0;
                                            boolean z22 = false;
                                            while (true) {
                                                if (length4 < i7) {
                                                }
                                            }
                                        }
                                    } else {
                                        intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.friending.intent.AddFriendInSmallGroupRequestIntentHandler", str);
                                        if (intentA002 != null) {
                                            strA002 = "fb-messenger-secure://add_friend_in_small_group_request";
                                            intentA002.putExtra("matched_pattern", strA002);
                                            intentA002.putExtra("access_scope", str13);
                                        }
                                    }
                                    intentA002.putExtra("enforce_scope", true);
                                    intentA002.putExtra("access_domains", "[]");
                                    i2 = 1166;
                                    intentA002.putExtra("fragment_type", i2);
                                    intentA002.putExtra("access_fbpermissions", "[]");
                                    intentA002.putExtra("app_set", "[]");
                                    return intentA002;
                                }
                            }
                        } else if (2 < i && cArr[2] == 'c' && 3 < i) {
                            char c11 = cArr[3];
                            if (c11 != 'e') {
                                if (c11 == 'o' && C83593uQ.A08("unts", cArr, 4)) {
                                    if (8 < i) {
                                        intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.accountswitch.SwitchAccountIntentHandler", str, cArr, 8);
                                        if (intentA01 != null) {
                                            strA00 = AbstractC93724aA.A00(79);
                                            intentA01.putExtra("matched_pattern", strA00);
                                            intentA01.putExtra("access_scope", "SAME_KEY");
                                            intentA01.putExtra("enforce_scope", true);
                                            intentA01.putExtra("access_domains", "[]");
                                            i3 = 1166;
                                            intentA01.putExtra("fragment_type", i3);
                                            intentA01.putExtra("access_fbpermissions", "[]");
                                            intentA01.putExtra("app_set", "[]");
                                            return intentA01;
                                        }
                                    } else {
                                        intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.accountswitch.SwitchAccountIntentHandler", str);
                                        if (intentA002 != null) {
                                            strA002 = AbstractC93724aA.A00(79);
                                            intentA002.putExtra("matched_pattern", strA002);
                                            intentA002.putExtra("access_scope", str13);
                                            intentA002.putExtra("enforce_scope", true);
                                            intentA002.putExtra("access_domains", "[]");
                                            i2 = 1166;
                                            intentA002.putExtra("fragment_type", i2);
                                            intentA002.putExtra("access_fbpermissions", "[]");
                                            intentA002.putExtra("app_set", "[]");
                                            return intentA002;
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("pt_friend_", cArr, 4) && 14 < i) {
                                char c12 = cArr[14];
                                if (c12 != 'i') {
                                    if (c12 == 'r' && C83593uQ.A08("equest", cArr, 15)) {
                                        if (21 < i) {
                                            int i13 = 22;
                                            char c13 = cArr[21];
                                            if (c13 != '/') {
                                                if (c13 == '?') {
                                                    i6 = i - i13;
                                                    String strA0J3 = AbstractC76803hP.A0J(cArr, i13, i6);
                                                    length3 = 0;
                                                    Bundle bundleA0E3 = null;
                                                    Bundle bundle3 = null;
                                                    int i14 = 0;
                                                    boolean z3 = false;
                                                    while (true) {
                                                        if (length3 < i6) {
                                                            int iA012 = A01(strA0J3, length3);
                                                            if (iA012 < 0) {
                                                                break;
                                                            } else {
                                                                String strSubstring6 = strA0J3.substring(length3, iA012);
                                                                int iA002 = A00(strA0J3, iA012);
                                                                int i15 = iA012 + 1;
                                                                if (iA002 > 0) {
                                                                    strSubstring3 = strA0J3.substring(i15, iA002);
                                                                    length3 = iA002 + 1;
                                                                } else {
                                                                    strSubstring3 = strA0J3.substring(i15);
                                                                    length3 = strA0J3.length();
                                                                }
                                                                if (strSubstring6.equals("user_id")) {
                                                                    i14 |= 2;
                                                                    bundleA0E3 = A0E(bundleA0E3);
                                                                    bundleA0E3.putString("user_id", strSubstring3);
                                                                } else if (strSubstring6.equals("target_user_id")) {
                                                                    i14 |= 1;
                                                                    bundleA0E3 = A0E(bundleA0E3);
                                                                    bundleA0E3.putString("target_user_id", strSubstring3);
                                                                } else {
                                                                    Bundle bundleA022 = C83593uQ.A02(strSubstring6, strSubstring3, bundle3);
                                                                    if (bundleA022 != null) {
                                                                        bundle3 = bundleA022;
                                                                    } else {
                                                                        z3 = true;
                                                                    }
                                                                }
                                                            }
                                                        } else if (C83593uQ.A07(C0RG.A0C, i14, 3, 3, z3) && (intentA01 = C83593uQ.A00(context, bundleA0E3, c4uo, "com.facebook.messaging.friending.intent.AcceptFriendRequestIntentHandler", str)) != null) {
                                                            strA00 = "fb-messenger-secure://accept_friend_request?target_user_id={target_user_id}&user_id={user_id}";
                                                        }
                                                    }
                                                }
                                            } else if (22 < i && cArr[22] == '?') {
                                                i13 = 23;
                                                i6 = i - i13;
                                                String strA0J32 = AbstractC76803hP.A0J(cArr, i13, i6);
                                                length3 = 0;
                                                Bundle bundleA0E32 = null;
                                                Bundle bundle32 = null;
                                                int i142 = 0;
                                                boolean z32 = false;
                                                while (true) {
                                                    if (length3 < i6) {
                                                    }
                                                }
                                            }
                                            intentA01.putExtra("enforce_scope", true);
                                            intentA01.putExtra("access_domains", "[]");
                                            i3 = 1166;
                                            intentA01.putExtra("fragment_type", i3);
                                            intentA01.putExtra("access_fbpermissions", "[]");
                                            intentA01.putExtra("app_set", "[]");
                                            return intentA01;
                                        }
                                        intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.friending.intent.AcceptFriendRequestIntentHandler", str);
                                        if (intentA002 != null) {
                                            strA002 = "fb-messenger-secure://accept_friend_request";
                                            intentA002.putExtra("matched_pattern", strA002);
                                            intentA002.putExtra("access_scope", str13);
                                            intentA002.putExtra("enforce_scope", true);
                                            intentA002.putExtra("access_domains", "[]");
                                            i2 = 1166;
                                            intentA002.putExtra("fragment_type", i2);
                                            intentA002.putExtra("access_fbpermissions", "[]");
                                            intentA002.putExtra("app_set", "[]");
                                            return intentA002;
                                        }
                                    }
                                } else if (C83593uQ.A08("n_small_group_request", cArr, 15)) {
                                    if (36 < i) {
                                        int i16 = 37;
                                        char c14 = cArr[36];
                                        if (c14 != '/') {
                                            if (c14 == '?') {
                                                i5 = i - i16;
                                                String strA0J4 = AbstractC76803hP.A0J(cArr, i16, i5);
                                                length2 = 0;
                                                Bundle bundleA0E4 = null;
                                                Bundle bundle4 = null;
                                                int i17 = 0;
                                                boolean z4 = false;
                                                while (true) {
                                                    if (length2 < i5) {
                                                        int iA013 = A01(strA0J4, length2);
                                                        if (iA013 < 0) {
                                                            break;
                                                        } else {
                                                            String strSubstring7 = strA0J4.substring(length2, iA013);
                                                            int iA003 = A00(strA0J4, iA013);
                                                            int i18 = iA013 + 1;
                                                            if (iA003 > 0) {
                                                                strSubstring2 = strA0J4.substring(i18, iA003);
                                                                length2 = iA003 + 1;
                                                            } else {
                                                                strSubstring2 = strA0J4.substring(i18);
                                                                length2 = strA0J4.length();
                                                            }
                                                            if (strSubstring7.equals("user_id")) {
                                                                i17 |= 2;
                                                                bundleA0E4 = A0E(bundleA0E4);
                                                                bundleA0E4.putString("user_id", strSubstring2);
                                                            } else if (strSubstring7.equals("target_user_id")) {
                                                                i17 |= 1;
                                                                bundleA0E4 = A0E(bundleA0E4);
                                                                bundleA0E4.putString("target_user_id", strSubstring2);
                                                            } else {
                                                                Bundle bundleA023 = C83593uQ.A02(strSubstring7, strSubstring2, bundle4);
                                                                if (bundleA023 != null) {
                                                                    bundle4 = bundleA023;
                                                                } else {
                                                                    z4 = true;
                                                                }
                                                            }
                                                        }
                                                    } else if (C83593uQ.A07(C0RG.A0C, i17, 3, 3, z4) && (intentA01 = C83593uQ.A00(context, bundleA0E4, c4uo, "com.facebook.messaging.friending.intent.AcceptFriendInSmallGroupRequestIntentHandler", str)) != null) {
                                                        strA00 = "fb-messenger-secure://accept_friend_in_small_group_request?target_user_id={target_user_id}&user_id={user_id}";
                                                    }
                                                }
                                            }
                                        } else if (37 < i && cArr[37] == '?') {
                                            i16 = 38;
                                            i5 = i - i16;
                                            String strA0J42 = AbstractC76803hP.A0J(cArr, i16, i5);
                                            length2 = 0;
                                            Bundle bundleA0E42 = null;
                                            Bundle bundle42 = null;
                                            int i172 = 0;
                                            boolean z42 = false;
                                            while (true) {
                                                if (length2 < i5) {
                                                }
                                            }
                                        }
                                        intentA01.putExtra("enforce_scope", true);
                                        intentA01.putExtra("access_domains", "[]");
                                        i3 = 1166;
                                        intentA01.putExtra("fragment_type", i3);
                                        intentA01.putExtra("access_fbpermissions", "[]");
                                        intentA01.putExtra("app_set", "[]");
                                        return intentA01;
                                    }
                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.friending.intent.AcceptFriendInSmallGroupRequestIntentHandler", str);
                                    if (intentA002 != null) {
                                        strA002 = "fb-messenger-secure://accept_friend_in_small_group_request";
                                        intentA002.putExtra("matched_pattern", strA002);
                                        intentA002.putExtra("access_scope", str13);
                                        intentA002.putExtra("enforce_scope", true);
                                        intentA002.putExtra("access_domains", "[]");
                                        i2 = 1166;
                                        intentA002.putExtra("fragment_type", i2);
                                        intentA002.putExtra("access_fbpermissions", "[]");
                                        intentA002.putExtra("app_set", "[]");
                                        return intentA002;
                                    }
                                }
                            }
                        }
                    }
                    break;
                case 'b':
                    if (1 < i && cArr[1] == 'u' && 2 < i) {
                        char c15 = cArr[2];
                        if (c15 == 'b') {
                            str13 = "SAME_APP";
                            if (C83593uQ.A08("bles_app_notification_settings", cArr, 3)) {
                                if (33 < i) {
                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.bubbles.intent.BubblesAppNotificationSettingsIntentHandler", str, cArr, 33);
                                    if (intentA01 != null) {
                                        str5 = "fb-messenger-secure://bubbles_app_notification_settings";
                                        intentA01.putExtra("matched_pattern", str5);
                                        intentA01.putExtra("access_scope", "SAME_APP");
                                        intentA01.putExtra("enforce_scope", true);
                                        intentA01.putExtra("access_domains", "[]");
                                        i3 = 1166;
                                        intentA01.putExtra("fragment_type", i3);
                                        intentA01.putExtra("access_fbpermissions", "[]");
                                        intentA01.putExtra("app_set", "[]");
                                        return intentA01;
                                    }
                                } else {
                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.bubbles.intent.BubblesAppNotificationSettingsIntentHandler", str);
                                    if (intentA002 != null) {
                                        strA002 = "fb-messenger-secure://bubbles_app_notification_settings";
                                        intentA002.putExtra("matched_pattern", strA002);
                                        intentA002.putExtra("access_scope", str13);
                                        intentA002.putExtra("enforce_scope", true);
                                        intentA002.putExtra("access_domains", "[]");
                                        i2 = 1166;
                                        intentA002.putExtra("fragment_type", i2);
                                        intentA002.putExtra("access_fbpermissions", "[]");
                                        intentA002.putExtra("app_set", "[]");
                                        return intentA002;
                                    }
                                }
                            }
                        } else if (c15 == 's' && C83593uQ.A08("iness_", cArr, 3) && 9 < i) {
                            char c16 = cArr[9];
                            if (c16 != 'c') {
                                if (c16 != 'e') {
                                    if (c16 != 'i') {
                                        if (c16 == 't' && C83593uQ.A08("ools_tab", cArr, 10)) {
                                            if (18 < i) {
                                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.nativepagereply.toolstab.intent.BusinessToolsTabIntentHandler", str, cArr, 18);
                                                if (intentA01 != null) {
                                                    str5 = "fb-messenger-secure://business_tools_tab";
                                                    intentA01.putExtra("matched_pattern", str5);
                                                    intentA01.putExtra("access_scope", "SAME_APP");
                                                    intentA01.putExtra("enforce_scope", true);
                                                    intentA01.putExtra("access_domains", "[]");
                                                    i3 = 1166;
                                                    intentA01.putExtra("fragment_type", i3);
                                                    intentA01.putExtra("access_fbpermissions", "[]");
                                                    intentA01.putExtra("app_set", "[]");
                                                    return intentA01;
                                                }
                                            } else {
                                                str13 = "SAME_APP";
                                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.nativepagereply.toolstab.intent.BusinessToolsTabIntentHandler", str);
                                                if (intentA002 != null) {
                                                    strA002 = "fb-messenger-secure://business_tools_tab";
                                                    intentA002.putExtra("matched_pattern", strA002);
                                                    intentA002.putExtra("access_scope", str13);
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("nitiated_calling", cArr, 10)) {
                                        if (26 < i) {
                                            intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.leadgen.intents.autoleadsetting.BusinessInitiatedCallingIntentHandler", str, cArr, 26);
                                            if (intentA01 != null) {
                                                strA00 = "fb-messenger-secure://business_initiated_calling";
                                                intentA01.putExtra("matched_pattern", strA00);
                                                intentA01.putExtra("access_scope", "SAME_KEY");
                                                intentA01.putExtra("enforce_scope", true);
                                                intentA01.putExtra("access_domains", "[]");
                                                i3 = 1166;
                                                intentA01.putExtra("fragment_type", i3);
                                                intentA01.putExtra("access_fbpermissions", "[]");
                                                intentA01.putExtra("app_set", "[]");
                                                return intentA01;
                                            }
                                        } else {
                                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.leadgen.intents.autoleadsetting.BusinessInitiatedCallingIntentHandler", str);
                                            if (intentA002 != null) {
                                                strA002 = "fb-messenger-secure://business_initiated_calling";
                                                intentA002.putExtra("matched_pattern", strA002);
                                                intentA002.putExtra("access_scope", str13);
                                            }
                                        }
                                    }
                                    intentA002.putExtra("enforce_scope", true);
                                    intentA002.putExtra("access_domains", "[]");
                                    i2 = 1166;
                                    intentA002.putExtra("fragment_type", i2);
                                    intentA002.putExtra("access_fbpermissions", "[]");
                                    intentA002.putExtra("app_set", "[]");
                                    return intentA002;
                                }
                                str13 = "SAME_APP";
                                if (C83593uQ.A08("xtensions", cArr, 10)) {
                                    if (19 < i) {
                                        intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.business.messengerextensions.MessengerExtensionsIntentHandler", str, cArr, 19);
                                        if (intentA01 != null) {
                                            str5 = "fb-messenger-secure://business_extensions";
                                            intentA01.putExtra("matched_pattern", str5);
                                            intentA01.putExtra("access_scope", "SAME_APP");
                                            intentA01.putExtra("enforce_scope", true);
                                            intentA01.putExtra("access_domains", "[]");
                                            i3 = 1166;
                                            intentA01.putExtra("fragment_type", i3);
                                            intentA01.putExtra("access_fbpermissions", "[]");
                                            intentA01.putExtra("app_set", "[]");
                                            return intentA01;
                                        }
                                    } else {
                                        intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.messengerextensions.MessengerExtensionsIntentHandler", str);
                                        if (intentA002 != null) {
                                            strA002 = "fb-messenger-secure://business_extensions";
                                            intentA002.putExtra("matched_pattern", strA002);
                                            intentA002.putExtra("access_scope", str13);
                                            intentA002.putExtra("enforce_scope", true);
                                            intentA002.putExtra("access_domains", "[]");
                                            i2 = 1166;
                                            intentA002.putExtra("fragment_type", i2);
                                            intentA002.putExtra("access_fbpermissions", "[]");
                                            intentA002.putExtra("app_set", "[]");
                                            return intentA002;
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("alling", cArr, 10)) {
                                if (16 < i) {
                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.business.bizrtc.intenthandler.BizRtcIntentHandler", str, cArr, 16);
                                    if (intentA01 != null) {
                                        A0H(intentA01, "fb-messenger-secure://business_calling");
                                        intentA01.putExtra("enforce_scope", true);
                                        intentA01.putExtra("access_domains", "[]");
                                        i3 = 1166;
                                        intentA01.putExtra("fragment_type", i3);
                                        intentA01.putExtra("access_fbpermissions", "[]");
                                        intentA01.putExtra("app_set", "[]");
                                        return intentA01;
                                    }
                                } else {
                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.bizrtc.intenthandler.BizRtcIntentHandler", str);
                                    if (intentA002 != null) {
                                        A0H(intentA002, "fb-messenger-secure://business_calling");
                                        intentA002.putExtra("enforce_scope", true);
                                        intentA002.putExtra("access_domains", "[]");
                                        i2 = 1166;
                                        intentA002.putExtra("fragment_type", i2);
                                        intentA002.putExtra("access_fbpermissions", "[]");
                                        intentA002.putExtra("app_set", "[]");
                                        return intentA002;
                                    }
                                }
                            }
                        }
                    }
                    break;
                case 'c':
                    if (1 < i) {
                        char c17 = cArr[1];
                        if (c17 != 'h') {
                            if (c17 != 'o') {
                                if (c17 == 'r' && 2 < i) {
                                    char c18 = cArr[2];
                                    if (c18 != 'i') {
                                        if (c18 == 'o' && C83593uQ.A08("ss_profile_call_notification", cArr, 3)) {
                                            if (31 < i) {
                                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.rtc.crossprofile.handler.CrossProfileIncomingCallNotificationIntentHandler", str, cArr, 31);
                                                if (intentA01 != null) {
                                                    str5 = "fb-messenger-secure://cross_profile_call_notification";
                                                    intentA01.putExtra("matched_pattern", str5);
                                                    intentA01.putExtra("access_scope", "SAME_APP");
                                                    intentA01.putExtra("enforce_scope", true);
                                                    intentA01.putExtra("access_domains", "[]");
                                                    i3 = 1166;
                                                    intentA01.putExtra("fragment_type", i3);
                                                    intentA01.putExtra("access_fbpermissions", "[]");
                                                    intentA01.putExtra("app_set", "[]");
                                                    return intentA01;
                                                }
                                            } else {
                                                str13 = "SAME_APP";
                                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.rtc.crossprofile.handler.CrossProfileIncomingCallNotificationIntentHandler", str);
                                                if (intentA002 != null) {
                                                    strA002 = "fb-messenger-secure://cross_profile_call_notification";
                                                    intentA002.putExtra("matched_pattern", strA002);
                                                    intentA002.putExtra("access_scope", str13);
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("sis_support_over_messenger", cArr, 3)) {
                                        if (29 < i) {
                                            intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.integrity.csom.CSOMIntentHandler", str, cArr, 29);
                                            if (intentA01 != null) {
                                                strA00 = "fb-messenger-secure://crisis_support_over_messenger";
                                                intentA01.putExtra("matched_pattern", strA00);
                                                intentA01.putExtra("access_scope", "SAME_KEY");
                                                intentA01.putExtra("enforce_scope", true);
                                                intentA01.putExtra("access_domains", "[]");
                                                i3 = 1166;
                                                intentA01.putExtra("fragment_type", i3);
                                                intentA01.putExtra("access_fbpermissions", "[]");
                                                intentA01.putExtra("app_set", "[]");
                                                return intentA01;
                                            }
                                        } else {
                                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.integrity.csom.CSOMIntentHandler", str);
                                            if (intentA002 != null) {
                                                strA002 = "fb-messenger-secure://crisis_support_over_messenger";
                                                intentA002.putExtra("matched_pattern", strA002);
                                                intentA002.putExtra("access_scope", str13);
                                            }
                                        }
                                    }
                                    intentA002.putExtra("enforce_scope", true);
                                    intentA002.putExtra("access_domains", "[]");
                                    i2 = 1166;
                                    intentA002.putExtra("fragment_type", i2);
                                    intentA002.putExtra("access_fbpermissions", "[]");
                                    intentA002.putExtra("app_set", "[]");
                                    return intentA002;
                                }
                            } else if (2 < i) {
                                char c19 = cArr[2];
                                if (c19 != 'm') {
                                    if (c19 == 'n' && 3 < i) {
                                        char c20 = cArr[3];
                                        if (c20 != 's') {
                                            if (c20 == 't' && C83593uQ.A08("actuploadoptin", cArr, 4)) {
                                                if (18 < i) {
                                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.neue.nux.ContactUploadOptInIntentHandler", str, cArr, 18);
                                                    if (intentA01 != null) {
                                                        strA00 = "fb-messenger-secure://contactuploadoptin";
                                                        intentA01.putExtra("matched_pattern", strA00);
                                                        intentA01.putExtra("access_scope", "SAME_KEY");
                                                        intentA01.putExtra("enforce_scope", true);
                                                        intentA01.putExtra("access_domains", "[]");
                                                        i3 = 1166;
                                                        intentA01.putExtra("fragment_type", i3);
                                                        intentA01.putExtra("access_fbpermissions", "[]");
                                                        intentA01.putExtra("app_set", "[]");
                                                        return intentA01;
                                                    }
                                                } else {
                                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.neue.nux.ContactUploadOptInIntentHandler", str);
                                                    if (intentA002 != null) {
                                                        str3 = "fb-messenger-secure://contactuploadoptin";
                                                        intentA002.putExtra("matched_pattern", str3);
                                                        intentA002.putExtra("access_scope", "SAME_KEY");
                                                        z = true;
                                                        intentA002.putExtra("enforce_scope", z);
                                                        intentA002.putExtra("access_domains", "[]");
                                                        i2 = 1166;
                                                    }
                                                }
                                            }
                                        } else if (C83593uQ.A08("ent_webview", cArr, 4)) {
                                            if (15 < i) {
                                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.privacyflowtrigger.messenger.MessengerPrivacyFlowIntentHandler", str, cArr, 15);
                                                if (intentA01 != null) {
                                                    strA00 = "fb-messenger-secure://consent_webview";
                                                    intentA01.putExtra("matched_pattern", strA00);
                                                    intentA01.putExtra("access_scope", "SAME_KEY");
                                                    intentA01.putExtra("enforce_scope", true);
                                                    intentA01.putExtra("access_domains", "[]");
                                                    i3 = 1166;
                                                    intentA01.putExtra("fragment_type", i3);
                                                    intentA01.putExtra("access_fbpermissions", "[]");
                                                    intentA01.putExtra("app_set", "[]");
                                                    return intentA01;
                                                }
                                            } else {
                                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.privacyflowtrigger.messenger.MessengerPrivacyFlowIntentHandler", str);
                                                if (intentA002 != null) {
                                                    str3 = "fb-messenger-secure://consent_webview";
                                                    intentA002.putExtra("matched_pattern", str3);
                                                    intentA002.putExtra("access_scope", "SAME_KEY");
                                                    z = true;
                                                    intentA002.putExtra("enforce_scope", z);
                                                    intentA002.putExtra("access_domains", "[]");
                                                    i2 = 1166;
                                                }
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("munity_", cArr, 3) && 10 < i) {
                                    char c21 = cArr[10];
                                    if (c21 != 'a') {
                                        if (c21 != 'c') {
                                            if (c21 == 'm' && C83593uQ.A08("essaging_", cArr, 11) && 20 < i) {
                                                char c22 = cArr[20];
                                                if (c22 != 'j') {
                                                    if (c22 == 's' && C83593uQ.A08("idechats_nux", cArr, 21)) {
                                                        if (33 < i) {
                                                            intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.threadedreplies.qp.SidechatsQpIntentHandler", str, cArr, 33);
                                                            if (intentA01 != null) {
                                                                strA00 = "fb-messenger-secure://community_messaging_sidechats_nux";
                                                                intentA01.putExtra("matched_pattern", strA00);
                                                                intentA01.putExtra("access_scope", "SAME_KEY");
                                                                intentA01.putExtra("enforce_scope", true);
                                                                intentA01.putExtra("access_domains", "[]");
                                                                i3 = 1166;
                                                                intentA01.putExtra("fragment_type", i3);
                                                                intentA01.putExtra("access_fbpermissions", "[]");
                                                                intentA01.putExtra("app_set", "[]");
                                                                return intentA01;
                                                            }
                                                        } else {
                                                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.threadedreplies.qp.SidechatsQpIntentHandler", str);
                                                            if (intentA002 != null) {
                                                                str3 = "fb-messenger-secure://community_messaging_sidechats_nux";
                                                                intentA002.putExtra("matched_pattern", str3);
                                                                intentA002.putExtra("access_scope", "SAME_KEY");
                                                                z = true;
                                                                intentA002.putExtra("enforce_scope", z);
                                                                intentA002.putExtra("access_domains", "[]");
                                                                i2 = 1166;
                                                            }
                                                        }
                                                    }
                                                } else if (C83593uQ.A08("oin_community", cArr, 21)) {
                                                    if (34 < i) {
                                                        intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityMessagingJoinCommunityIntentHandler", str, cArr, 34);
                                                        if (intentA01 != null) {
                                                            strA00 = "fb-messenger-secure://community_messaging_join_community";
                                                            intentA01.putExtra("matched_pattern", strA00);
                                                            intentA01.putExtra("access_scope", "SAME_KEY");
                                                            intentA01.putExtra("enforce_scope", true);
                                                            intentA01.putExtra("access_domains", "[]");
                                                            i3 = 1166;
                                                            intentA01.putExtra("fragment_type", i3);
                                                            intentA01.putExtra("access_fbpermissions", "[]");
                                                            intentA01.putExtra("app_set", "[]");
                                                            return intentA01;
                                                        }
                                                    } else {
                                                        intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityMessagingJoinCommunityIntentHandler", str);
                                                        if (intentA002 != null) {
                                                            str3 = "fb-messenger-secure://community_messaging_join_community";
                                                            intentA002.putExtra("matched_pattern", str3);
                                                            intentA002.putExtra("access_scope", "SAME_KEY");
                                                            z = true;
                                                            intentA002.putExtra("enforce_scope", z);
                                                            intentA002.putExtra("access_domains", "[]");
                                                            i2 = 1166;
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (11 < i) {
                                            char c23 = cArr[11];
                                            if (c23 != 'c') {
                                                if (c23 == 'r' && C83593uQ.A08("eat", cArr, 12) && 15 < i) {
                                                    char c24 = cArr[15];
                                                    if (c24 != 'e') {
                                                        if (c24 == 'i' && C83593uQ.A08("on", cArr, 16)) {
                                                            if (18 < i) {
                                                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.intent.CommunityCreationIntentHandler", str, cArr, 18);
                                                                if (intentA01 != null) {
                                                                    str5 = "fb-messenger-secure://community_creation";
                                                                    intentA01.putExtra("matched_pattern", str5);
                                                                    intentA01.putExtra("access_scope", "SAME_APP");
                                                                }
                                                            } else {
                                                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.intent.CommunityCreationIntentHandler", str);
                                                                if (intentA002 != null) {
                                                                    str4 = "fb-messenger-secure://community_creation";
                                                                    intentA002.putExtra("matched_pattern", str4);
                                                                    intentA002.putExtra("access_scope", "SAME_APP");
                                                                    intentA002.putExtra("enforce_scope", true);
                                                                    intentA002.putExtra("access_domains", "[]");
                                                                    i2 = 1166;
                                                                }
                                                            }
                                                        }
                                                    } else if (C83593uQ.A08("_event_in_chat", cArr, 16)) {
                                                        if (30 < i) {
                                                            intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.mccoreevents.intent.MessengerCommunityCoreEventCreationIntentHandler", str, cArr, 30);
                                                            if (intentA01 != null) {
                                                                strA00 = "fb-messenger-secure://community_create_event_in_chat";
                                                                intentA01.putExtra("matched_pattern", strA00);
                                                                intentA01.putExtra("access_scope", "SAME_KEY");
                                                            }
                                                        } else {
                                                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.mccoreevents.intent.MessengerCommunityCoreEventCreationIntentHandler", str);
                                                            if (intentA002 != null) {
                                                                strA002 = "fb-messenger-secure://community_create_event_in_chat";
                                                                intentA002.putExtra("matched_pattern", strA002);
                                                                intentA002.putExtra("access_scope", str13);
                                                                intentA002.putExtra("enforce_scope", true);
                                                                intentA002.putExtra("access_domains", "[]");
                                                                i2 = 1166;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (C83593uQ.A08("_deprecation_nux", cArr, 12)) {
                                                if (28 < i) {
                                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.communitymessaging.ccdeprecation.intent.MessengerCommunitiesCCDeprecationNUXDeeplinkIntentHandler", str, cArr, 28);
                                                    if (intentA01 != null) {
                                                        strA00 = "fb-messenger-secure://community_cc_deprecation_nux";
                                                        intentA01.putExtra("matched_pattern", strA00);
                                                        intentA01.putExtra("access_scope", "SAME_KEY");
                                                    }
                                                } else {
                                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.ccdeprecation.intent.MessengerCommunitiesCCDeprecationNUXDeeplinkIntentHandler", str);
                                                    if (intentA002 != null) {
                                                        str3 = "fb-messenger-secure://community_cc_deprecation_nux";
                                                        intentA002.putExtra("matched_pattern", str3);
                                                        intentA002.putExtra("access_scope", "SAME_KEY");
                                                        z = true;
                                                        intentA002.putExtra("enforce_scope", z);
                                                        intentA002.putExtra("access_domains", "[]");
                                                        i2 = 1166;
                                                    }
                                                }
                                            }
                                            intentA01.putExtra("enforce_scope", true);
                                            intentA01.putExtra("access_domains", "[]");
                                            i3 = 1166;
                                            intentA01.putExtra("fragment_type", i3);
                                            intentA01.putExtra("access_fbpermissions", "[]");
                                            intentA01.putExtra("app_set", "[]");
                                            return intentA01;
                                        }
                                    } else if (C83593uQ.A08("dmin_setup_general_chat", cArr, 11)) {
                                        if (34 < i) {
                                            intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityAdminSetupGeneralChatIntentHandler", str, cArr, 34);
                                            if (intentA01 != null) {
                                                strA00 = "fb-messenger-secure://community_admin_setup_general_chat";
                                                intentA01.putExtra("matched_pattern", strA00);
                                                intentA01.putExtra("access_scope", "SAME_KEY");
                                                intentA01.putExtra("enforce_scope", true);
                                                intentA01.putExtra("access_domains", "[]");
                                                i3 = 1166;
                                                intentA01.putExtra("fragment_type", i3);
                                                intentA01.putExtra("access_fbpermissions", "[]");
                                                intentA01.putExtra("app_set", "[]");
                                                return intentA01;
                                            }
                                        } else {
                                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.quickpromotion.chatentity.communitymessaging.intent.CommunityAdminSetupGeneralChatIntentHandler", str);
                                            if (intentA002 != null) {
                                                str3 = "fb-messenger-secure://community_admin_setup_general_chat";
                                                intentA002.putExtra("matched_pattern", str3);
                                                intentA002.putExtra("access_scope", "SAME_KEY");
                                                z = true;
                                                intentA002.putExtra("enforce_scope", z);
                                                intentA002.putExtra("access_domains", "[]");
                                                i2 = 1166;
                                            }
                                        }
                                    }
                                }
                                intentA002.putExtra("fragment_type", i2);
                                intentA002.putExtra("access_fbpermissions", "[]");
                                intentA002.putExtra("app_set", "[]");
                                return intentA002;
                            }
                        } else if (C83593uQ.A08("atheads_channel_settings", cArr, 2)) {
                            if (26 < i) {
                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.chatheads.channel.ChatHeadsChannelSettingsIntentHandler", str, cArr, 26);
                                if (intentA01 != null) {
                                    strA00 = "fb-messenger-secure://chatheads_channel_settings";
                                    intentA01.putExtra("matched_pattern", strA00);
                                    intentA01.putExtra("access_scope", "SAME_KEY");
                                    intentA01.putExtra("enforce_scope", true);
                                    intentA01.putExtra("access_domains", "[]");
                                    i3 = 1166;
                                    intentA01.putExtra("fragment_type", i3);
                                    intentA01.putExtra("access_fbpermissions", "[]");
                                    intentA01.putExtra("app_set", "[]");
                                    return intentA01;
                                }
                            } else {
                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.chatheads.channel.ChatHeadsChannelSettingsIntentHandler", str);
                                if (intentA002 != null) {
                                    strA002 = "fb-messenger-secure://chatheads_channel_settings";
                                    intentA002.putExtra("matched_pattern", strA002);
                                    intentA002.putExtra("access_scope", str13);
                                    intentA002.putExtra("enforce_scope", true);
                                    intentA002.putExtra("access_domains", "[]");
                                    i2 = 1166;
                                    intentA002.putExtra("fragment_type", i2);
                                    intentA002.putExtra("access_fbpermissions", "[]");
                                    intentA002.putExtra("app_set", "[]");
                                    return intentA002;
                                }
                            }
                        }
                    }
                    break;
                case 'd':
                    if (1 < i) {
                        char c25 = cArr[1];
                        if (c25 != 'e') {
                            if (c25 == 'r' && C83593uQ.A08("awoverotherapps", cArr, 2)) {
                                if (17 < i) {
                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.systemsettings.DrawOverOtherAppsSettingsIntentHandler", str, cArr, 17);
                                    if (intentA01 != null) {
                                        strA00 = "fb-messenger-secure://drawoverotherapps";
                                        intentA01.putExtra("matched_pattern", strA00);
                                        intentA01.putExtra("access_scope", "SAME_KEY");
                                        intentA01.putExtra("enforce_scope", true);
                                        intentA01.putExtra("access_domains", "[]");
                                        i3 = 1166;
                                        intentA01.putExtra("fragment_type", i3);
                                        intentA01.putExtra("access_fbpermissions", "[]");
                                        intentA01.putExtra("app_set", "[]");
                                        return intentA01;
                                    }
                                } else {
                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.systemsettings.DrawOverOtherAppsSettingsIntentHandler", str);
                                    if (intentA002 != null) {
                                        str3 = "fb-messenger-secure://drawoverotherapps";
                                        intentA002.putExtra("matched_pattern", str3);
                                        intentA002.putExtra("access_scope", "SAME_KEY");
                                        z = true;
                                        intentA002.putExtra("enforce_scope", z);
                                        intentA002.putExtra("access_domains", "[]");
                                        i2 = 1166;
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("lete_friend_request", cArr, 2)) {
                            if (21 < i) {
                                int i19 = 22;
                                char c26 = cArr[21];
                                if (c26 != '/') {
                                    if (c26 == '?') {
                                        i4 = i - i19;
                                        String strA0J5 = AbstractC76803hP.A0J(cArr, i19, i4);
                                        length = 0;
                                        Bundle bundleA0E5 = null;
                                        Bundle bundle5 = null;
                                        int i20 = 0;
                                        boolean z5 = false;
                                        while (true) {
                                            if (length < i4) {
                                                int iA014 = A01(strA0J5, length);
                                                if (iA014 < 0) {
                                                    break;
                                                } else {
                                                    String strSubstring8 = strA0J5.substring(length, iA014);
                                                    int iA004 = A00(strA0J5, iA014);
                                                    int i21 = iA014 + 1;
                                                    if (iA004 > 0) {
                                                        strSubstring = strA0J5.substring(i21, iA004);
                                                        length = iA004 + 1;
                                                    } else {
                                                        strSubstring = strA0J5.substring(i21);
                                                        length = strA0J5.length();
                                                    }
                                                    if (strSubstring8.equals("user_id")) {
                                                        i20 |= 2;
                                                        bundleA0E5 = A0E(bundleA0E5);
                                                        bundleA0E5.putString("user_id", strSubstring);
                                                    } else if (strSubstring8.equals("target_user_id")) {
                                                        i20 |= 1;
                                                        bundleA0E5 = A0E(bundleA0E5);
                                                        bundleA0E5.putString("target_user_id", strSubstring);
                                                    } else {
                                                        Bundle bundleA024 = C83593uQ.A02(strSubstring8, strSubstring, bundle5);
                                                        if (bundleA024 != null) {
                                                            bundle5 = bundleA024;
                                                        } else {
                                                            z5 = true;
                                                        }
                                                    }
                                                }
                                            } else if (C83593uQ.A07(C0RG.A0C, i20, 3, 3, z5) && (intentA01 = C83593uQ.A00(context, bundleA0E5, c4uo, "com.facebook.messaging.friending.intent.DeleteFriendRequestIntentHandler", str)) != null) {
                                                strA00 = "fb-messenger-secure://delete_friend_request?target_user_id={target_user_id}&user_id={user_id}";
                                            }
                                        }
                                    }
                                } else if (22 < i && cArr[22] == '?') {
                                    i19 = 23;
                                    i4 = i - i19;
                                    String strA0J52 = AbstractC76803hP.A0J(cArr, i19, i4);
                                    length = 0;
                                    Bundle bundleA0E52 = null;
                                    Bundle bundle52 = null;
                                    int i202 = 0;
                                    boolean z52 = false;
                                    while (true) {
                                        if (length < i4) {
                                        }
                                    }
                                }
                                intentA01.putExtra("enforce_scope", true);
                                intentA01.putExtra("access_domains", "[]");
                                i3 = 1166;
                                intentA01.putExtra("fragment_type", i3);
                                intentA01.putExtra("access_fbpermissions", "[]");
                                intentA01.putExtra("app_set", "[]");
                                return intentA01;
                            }
                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.friending.intent.DeleteFriendRequestIntentHandler", str);
                            if (intentA002 != null) {
                                str3 = "fb-messenger-secure://delete_friend_request";
                                intentA002.putExtra("matched_pattern", str3);
                                intentA002.putExtra("access_scope", "SAME_KEY");
                                z = true;
                                intentA002.putExtra("enforce_scope", z);
                                intentA002.putExtra("access_domains", "[]");
                                i2 = 1166;
                            }
                        }
                        intentA002.putExtra("fragment_type", i2);
                        intentA002.putExtra("access_fbpermissions", "[]");
                        intentA002.putExtra("app_set", "[]");
                        return intentA002;
                    }
                    break;
                case 'e':
                    if (C83593uQ.A08("ncrypted_backup", cArr, 1)) {
                        if (16 < i) {
                            intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.encryptedbackups.intenthandler.EncryptedBackupDeeplinkIntentHandler", str, cArr, 16);
                            if (intentA01 != null) {
                                strA003 = AbstractC22351AkC.A00(148);
                                intentA01.putExtra("matched_pattern", strA003);
                                intentA01.putExtra("access_scope", "SAME_KEY");
                                intentA01.putExtra("enforce_scope", false);
                                intentA01.putExtra("access_domains", "[]");
                                i3 = 1166;
                                intentA01.putExtra("fragment_type", i3);
                                intentA01.putExtra("access_fbpermissions", "[]");
                                intentA01.putExtra("app_set", "[]");
                                return intentA01;
                            }
                        } else {
                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.encryptedbackups.intenthandler.EncryptedBackupDeeplinkIntentHandler", str);
                            if (intentA002 != null) {
                                intentA002.putExtra("matched_pattern", AbstractC22351AkC.A00(148));
                                intentA002.putExtra("access_scope", "SAME_KEY");
                                intentA002.putExtra("enforce_scope", z);
                                intentA002.putExtra("access_domains", "[]");
                                i2 = 1166;
                                intentA002.putExtra("fragment_type", i2);
                                intentA002.putExtra("access_fbpermissions", "[]");
                                intentA002.putExtra("app_set", "[]");
                                return intentA002;
                            }
                        }
                    }
                    break;
                case 'f':
                    if (1 < i) {
                        char c27 = cArr[1];
                        if (c27 != 'a') {
                            if (c27 != 'o') {
                                if (c27 == 'r' && C83593uQ.A08("iending_banner_more_info", cArr, 2)) {
                                    if (26 < i) {
                                        intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.friending.intent.FriendingBannerMoreInfoIntentHandler", str, cArr, 26);
                                        if (intentA01 != null) {
                                            strA00 = "fb-messenger-secure://friending_banner_more_info";
                                            intentA01.putExtra("matched_pattern", strA00);
                                            intentA01.putExtra("access_scope", "SAME_KEY");
                                        }
                                    } else {
                                        intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.friending.intent.FriendingBannerMoreInfoIntentHandler", str);
                                        if (intentA002 != null) {
                                            str3 = "fb-messenger-secure://friending_banner_more_info";
                                            intentA002.putExtra("matched_pattern", str3);
                                            intentA002.putExtra("access_scope", "SAME_KEY");
                                            z = true;
                                            intentA002.putExtra("enforce_scope", z);
                                            intentA002.putExtra("access_domains", "[]");
                                            i2 = 1166;
                                            intentA002.putExtra("fragment_type", i2);
                                            intentA002.putExtra("access_fbpermissions", "[]");
                                            intentA002.putExtra("app_set", "[]");
                                            return intentA002;
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("a_native_playground", cArr, 2)) {
                                if (21 < i) {
                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.meta.foa.demo.FbCommonFoaPlaygroundDeeplinkActivity", str, cArr, 21);
                                    if (intentA01 != null) {
                                        intentA01.putExtra("matched_pattern", "fb-messenger-secure://foa_native_playground");
                                        intentA01.putExtra("access_scope", "SAME_APP");
                                        intentA01.putExtra("enforce_scope", true);
                                        intentA01.putExtra("access_domains", "[]");
                                        i3 = 248;
                                        intentA01.putExtra("fragment_type", i3);
                                        intentA01.putExtra("access_fbpermissions", "[]");
                                        intentA01.putExtra("app_set", "[]");
                                        return intentA01;
                                    }
                                } else {
                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.meta.foa.demo.FbCommonFoaPlaygroundDeeplinkActivity", str);
                                    if (intentA002 != null) {
                                        intentA002.putExtra("matched_pattern", "fb-messenger-secure://foa_native_playground");
                                        intentA002.putExtra("access_scope", "SAME_APP");
                                        intentA002.putExtra("enforce_scope", true);
                                        intentA002.putExtra("access_domains", "[]");
                                        i2 = 248;
                                        intentA002.putExtra("fragment_type", i2);
                                        intentA002.putExtra("access_fbpermissions", "[]");
                                        intentA002.putExtra("app_set", "[]");
                                        return intentA002;
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("q_settings", cArr, 2)) {
                            if (12 < i) {
                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.nativepagereply.faq.intent.BusinessInboxFAQIntentHandler", str, cArr, 12);
                                if (intentA01 != null) {
                                    strA00 = "fb-messenger-secure://faq_settings";
                                    intentA01.putExtra("matched_pattern", strA00);
                                    intentA01.putExtra("access_scope", "SAME_KEY");
                                }
                            } else {
                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.nativepagereply.faq.intent.BusinessInboxFAQIntentHandler", str);
                                if (intentA002 != null) {
                                    strA002 = "fb-messenger-secure://faq_settings";
                                    intentA002.putExtra("matched_pattern", strA002);
                                    intentA002.putExtra("access_scope", str13);
                                    intentA002.putExtra("enforce_scope", true);
                                    intentA002.putExtra("access_domains", "[]");
                                    i2 = 1166;
                                    intentA002.putExtra("fragment_type", i2);
                                    intentA002.putExtra("access_fbpermissions", "[]");
                                    intentA002.putExtra("app_set", "[]");
                                    return intentA002;
                                }
                            }
                        }
                        intentA01.putExtra("enforce_scope", true);
                        intentA01.putExtra("access_domains", "[]");
                        i3 = 1166;
                        intentA01.putExtra("fragment_type", i3);
                        intentA01.putExtra("access_fbpermissions", "[]");
                        intentA01.putExtra("app_set", "[]");
                        return intentA01;
                    }
                    break;
                case 'g':
                    if (1 < i) {
                        char c28 = cArr[1];
                        if (c28 != 'm') {
                            if (c28 == 'r' && C83593uQ.A08("oup", cArr, 2) && 5 < i) {
                                char c29 = cArr[5];
                                if (c29 != 'c') {
                                    if (c29 == 's' && C83593uQ.A08("tab", cArr, 6)) {
                                        if (9 < i) {
                                            intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.groups.tab.GroupsTabIntentHandler", str, cArr, 9);
                                            if (intentA01 != null) {
                                                strA00 = "fb-messenger-secure://groupstab";
                                                intentA01.putExtra("matched_pattern", strA00);
                                                intentA01.putExtra("access_scope", "SAME_KEY");
                                                intentA01.putExtra("enforce_scope", true);
                                                intentA01.putExtra("access_domains", "[]");
                                                i3 = 1166;
                                                intentA01.putExtra("fragment_type", i3);
                                                intentA01.putExtra("access_fbpermissions", "[]");
                                                intentA01.putExtra("app_set", "[]");
                                                return intentA01;
                                            }
                                        } else {
                                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.groups.tab.GroupsTabIntentHandler", str);
                                            if (intentA002 != null) {
                                                strA002 = "fb-messenger-secure://groupstab";
                                                intentA002.putExtra("matched_pattern", strA002);
                                                intentA002.putExtra("access_scope", str13);
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("ompose", cArr, 6)) {
                                    if (12 < i) {
                                        intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.groups.create.GroupComposeIntentHandler", str, cArr, 12);
                                        if (intentA01 != null) {
                                            strA00 = "fb-messenger-secure://groupcompose";
                                            intentA01.putExtra("matched_pattern", strA00);
                                            intentA01.putExtra("access_scope", "SAME_KEY");
                                            intentA01.putExtra("enforce_scope", true);
                                            intentA01.putExtra("access_domains", "[]");
                                            i3 = 1166;
                                            intentA01.putExtra("fragment_type", i3);
                                            intentA01.putExtra("access_fbpermissions", "[]");
                                            intentA01.putExtra("app_set", "[]");
                                            return intentA01;
                                        }
                                    } else {
                                        intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.groups.create.GroupComposeIntentHandler", str);
                                        if (intentA002 != null) {
                                            strA002 = "fb-messenger-secure://groupcompose";
                                            intentA002.putExtra("matched_pattern", strA002);
                                            intentA002.putExtra("access_scope", str13);
                                        }
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("ail_confirmation", cArr, 2)) {
                            if (18 < i) {
                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.contactacquisition.GmailAcquisitionIntentHandler", str, cArr, 18);
                                if (intentA01 != null) {
                                    str5 = "fb-messenger-secure://gmail_confirmation";
                                    intentA01.putExtra("matched_pattern", str5);
                                    intentA01.putExtra("access_scope", "SAME_APP");
                                    intentA01.putExtra("enforce_scope", true);
                                    intentA01.putExtra("access_domains", "[]");
                                    i3 = 1166;
                                    intentA01.putExtra("fragment_type", i3);
                                    intentA01.putExtra("access_fbpermissions", "[]");
                                    intentA01.putExtra("app_set", "[]");
                                    return intentA01;
                                }
                            } else {
                                str13 = "SAME_APP";
                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.contactacquisition.GmailAcquisitionIntentHandler", str);
                                if (intentA002 != null) {
                                    strA002 = "fb-messenger-secure://gmail_confirmation";
                                    intentA002.putExtra("matched_pattern", strA002);
                                    intentA002.putExtra("access_scope", str13);
                                }
                            }
                        }
                        intentA002.putExtra("enforce_scope", true);
                        intentA002.putExtra("access_domains", "[]");
                        i2 = 1166;
                        intentA002.putExtra("fragment_type", i2);
                        intentA002.putExtra("access_fbpermissions", "[]");
                        intentA002.putExtra("app_set", "[]");
                        return intentA002;
                    }
                    break;
                case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                case 'k':
                default:
                    return A03(context, c4uo, str, str2, cArr, c3, i);
                case 'i':
                    if (1 < i && cArr[1] == 'n' && 2 < i) {
                        char c30 = cArr[2];
                        if (c30 != '_') {
                            if (c30 == 't' && C83593uQ.A08("erop_one_to_one", cArr, 3)) {
                                if (18 < i) {
                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.cuckoo.intents.InteropOneToOneThreadIntentHandler", str, cArr, 18);
                                    if (intentA01 != null) {
                                        strA00 = "fb-messenger-secure://interop_one_to_one";
                                        intentA01.putExtra("matched_pattern", strA00);
                                        intentA01.putExtra("access_scope", "SAME_KEY");
                                        intentA01.putExtra("enforce_scope", true);
                                        intentA01.putExtra("access_domains", "[]");
                                        i3 = 1166;
                                        intentA01.putExtra("fragment_type", i3);
                                        intentA01.putExtra("access_fbpermissions", "[]");
                                        intentA01.putExtra("app_set", "[]");
                                        return intentA01;
                                    }
                                } else {
                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.cuckoo.intents.InteropOneToOneThreadIntentHandler", str);
                                    if (intentA002 != null) {
                                        str3 = "fb-messenger-secure://interop_one_to_one";
                                        intentA002.putExtra("matched_pattern", str3);
                                        intentA002.putExtra("access_scope", "SAME_KEY");
                                        z = true;
                                        intentA002.putExtra("enforce_scope", z);
                                        intentA002.putExtra("access_domains", "[]");
                                        i2 = 1166;
                                    }
                                }
                            }
                        } else if (C83593uQ.A08("thread_", cArr, 3) && 10 < i) {
                            char c31 = cArr[10];
                            if (c31 != 'c') {
                                if (c31 == 'e' && C83593uQ.A08("vent_creation", cArr, 11)) {
                                    if (24 < i) {
                                        intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.events.creation.intent.LegacyCommunityMessagingEventCreationIntentHandler", str, cArr, 24);
                                        if (intentA01 != null) {
                                            strA00 = "fb-messenger-secure://in_thread_event_creation";
                                            intentA01.putExtra("matched_pattern", strA00);
                                            intentA01.putExtra("access_scope", "SAME_KEY");
                                            intentA01.putExtra("enforce_scope", true);
                                            intentA01.putExtra("access_domains", "[]");
                                            i3 = 1166;
                                            intentA01.putExtra("fragment_type", i3);
                                            intentA01.putExtra("access_fbpermissions", "[]");
                                            intentA01.putExtra("app_set", "[]");
                                            return intentA01;
                                        }
                                    } else {
                                        intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.events.creation.intent.LegacyCommunityMessagingEventCreationIntentHandler", str);
                                        if (intentA002 != null) {
                                            str3 = "fb-messenger-secure://in_thread_event_creation";
                                            intentA002.putExtra("matched_pattern", str3);
                                            intentA002.putExtra("access_scope", "SAME_KEY");
                                            z = true;
                                            intentA002.putExtra("enforce_scope", z);
                                            intentA002.putExtra("access_domains", "[]");
                                            i2 = 1166;
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("alling_banner", cArr, 11)) {
                                if (24 < i) {
                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.leadgen.intents.autoleadsetting.InThreadCallingBannerIntentHandler", str, cArr, 24);
                                    if (intentA01 != null) {
                                        strA00 = "fb-messenger-secure://in_thread_calling_banner";
                                        intentA01.putExtra("matched_pattern", strA00);
                                        intentA01.putExtra("access_scope", "SAME_KEY");
                                        intentA01.putExtra("enforce_scope", true);
                                        intentA01.putExtra("access_domains", "[]");
                                        i3 = 1166;
                                        intentA01.putExtra("fragment_type", i3);
                                        intentA01.putExtra("access_fbpermissions", "[]");
                                        intentA01.putExtra("app_set", "[]");
                                        return intentA01;
                                    }
                                } else {
                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.leadgen.intents.autoleadsetting.InThreadCallingBannerIntentHandler", str);
                                    if (intentA002 != null) {
                                        str3 = "fb-messenger-secure://in_thread_calling_banner";
                                        intentA002.putExtra("matched_pattern", str3);
                                        intentA002.putExtra("access_scope", "SAME_KEY");
                                        z = true;
                                        intentA002.putExtra("enforce_scope", z);
                                        intentA002.putExtra("access_domains", "[]");
                                        i2 = 1166;
                                    }
                                }
                            }
                        }
                        intentA002.putExtra("fragment_type", i2);
                        intentA002.putExtra("access_fbpermissions", "[]");
                        intentA002.putExtra("app_set", "[]");
                        return intentA002;
                    }
                    break;
                case 'j':
                    if (C83593uQ.A08("oin_request", cArr, 1)) {
                        if (12 < i) {
                            intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.groups.requests.JoinRequestIntentHandler", str, cArr, 12);
                            if (intentA01 != null) {
                                A0H(intentA01, "fb-messenger-secure://join_request");
                                intentA01.putExtra("enforce_scope", true);
                                intentA01.putExtra("access_domains", "[MESSENGER_JOIN_REQUEST]");
                                i3 = 1166;
                                intentA01.putExtra("fragment_type", i3);
                                intentA01.putExtra("access_fbpermissions", "[]");
                                intentA01.putExtra("app_set", "[]");
                                return intentA01;
                            }
                        } else {
                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.groups.requests.JoinRequestIntentHandler", str);
                            if (intentA002 != null) {
                                A0H(intentA002, "fb-messenger-secure://join_request");
                                intentA002.putExtra("enforce_scope", true);
                                intentA002.putExtra("access_domains", "[MESSENGER_JOIN_REQUEST]");
                                i2 = 1166;
                                intentA002.putExtra("fragment_type", i2);
                                intentA002.putExtra("access_fbpermissions", "[]");
                                intentA002.putExtra("app_set", "[]");
                                return intentA002;
                            }
                        }
                    }
                    break;
                case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                    if (1 < i) {
                        char c32 = cArr[1];
                        if (c32 != 'e') {
                            if (c32 != 'o') {
                                if (c32 == 's') {
                                    if (2 < i) {
                                        intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.locationsharing.LocationSharingUriIntentHandler", str, cArr, 2);
                                        if (intentA01 != null) {
                                            strA00 = "fb-messenger-secure://ls";
                                            intentA01.putExtra("matched_pattern", strA00);
                                            intentA01.putExtra("access_scope", "SAME_KEY");
                                            intentA01.putExtra("enforce_scope", true);
                                            intentA01.putExtra("access_domains", "[]");
                                            i3 = 1166;
                                            intentA01.putExtra("fragment_type", i3);
                                            intentA01.putExtra("access_fbpermissions", "[]");
                                            intentA01.putExtra("app_set", "[]");
                                            return intentA01;
                                        }
                                    } else {
                                        intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.locationsharing.LocationSharingUriIntentHandler", str);
                                        if (intentA002 != null) {
                                            strA002 = "fb-messenger-secure://ls";
                                            intentA002.putExtra("matched_pattern", strA002);
                                            intentA002.putExtra("access_scope", str13);
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("cale_settings", cArr, 2)) {
                                if (15 < i) {
                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messenger.languages.AndroidLocaleSettingsIntentHandler", str, cArr, 15);
                                    if (intentA01 != null) {
                                        str5 = "fb-messenger-secure://locale_settings";
                                        intentA01.putExtra("matched_pattern", str5);
                                        intentA01.putExtra("access_scope", "SAME_APP");
                                        intentA01.putExtra("enforce_scope", true);
                                        intentA01.putExtra("access_domains", "[]");
                                        i3 = 1166;
                                        intentA01.putExtra("fragment_type", i3);
                                        intentA01.putExtra("access_fbpermissions", "[]");
                                        intentA01.putExtra("app_set", "[]");
                                        return intentA01;
                                    }
                                } else {
                                    str13 = "SAME_APP";
                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messenger.languages.AndroidLocaleSettingsIntentHandler", str);
                                    if (intentA002 != null) {
                                        strA002 = "fb-messenger-secure://locale_settings";
                                        intentA002.putExtra("matched_pattern", strA002);
                                        intentA002.putExtra("access_scope", str13);
                                    }
                                }
                            }
                            intentA002.putExtra("enforce_scope", true);
                            intentA002.putExtra("access_domains", "[]");
                            i2 = 1166;
                            intentA002.putExtra("fragment_type", i2);
                            intentA002.putExtra("access_fbpermissions", "[]");
                            intentA002.putExtra("app_set", "[]");
                            return intentA002;
                        }
                        if (C83593uQ.A08("ad_", cArr, 2) && 5 < i) {
                            char c33 = cArr[5];
                            if (c33 != 'g') {
                                if (c33 == 'i' && C83593uQ.A08("ntent_", cArr, 6) && 12 < i) {
                                    char c34 = cArr[12];
                                    if (c34 != 'a') {
                                        if (c34 == 'd' && C83593uQ.A08("etection", cArr, 13)) {
                                            if (21 < i) {
                                                intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.leadgen.intents.markaslead.LeadIntentDetectionIntentHandler", str, cArr, 21);
                                                if (intentA01 != null) {
                                                    str5 = "fb-messenger-secure://lead_intent_detection";
                                                    intentA01.putExtra("matched_pattern", str5);
                                                    intentA01.putExtra("access_scope", "SAME_APP");
                                                }
                                            } else {
                                                intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.leadgen.intents.markaslead.LeadIntentDetectionIntentHandler", str);
                                                if (intentA002 != null) {
                                                    str4 = "fb-messenger-secure://lead_intent_detection";
                                                    intentA002.putExtra("matched_pattern", str4);
                                                    intentA002.putExtra("access_scope", "SAME_APP");
                                                    intentA002.putExtra("enforce_scope", true);
                                                    intentA002.putExtra("access_domains", "[]");
                                                    i2 = 1166;
                                                    intentA002.putExtra("fragment_type", i2);
                                                    intentA002.putExtra("access_fbpermissions", "[]");
                                                    intentA002.putExtra("app_set", "[]");
                                                    return intentA002;
                                                }
                                            }
                                        }
                                    } else if (C83593uQ.A08("utomatic_mark_as_lead", cArr, 13)) {
                                        if (34 < i) {
                                            intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.leadgen.intents.autoleadsetting.AutomaticMarkAsLeadSettingIntentHandler", str, cArr, 34);
                                            if (intentA01 != null) {
                                                strA00 = "fb-messenger-secure://lead_intent_automatic_mark_as_lead";
                                                intentA01.putExtra("matched_pattern", strA00);
                                                intentA01.putExtra("access_scope", "SAME_KEY");
                                            }
                                        } else {
                                            intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.leadgen.intents.autoleadsetting.AutomaticMarkAsLeadSettingIntentHandler", str);
                                            if (intentA002 != null) {
                                                strA002 = "fb-messenger-secure://lead_intent_automatic_mark_as_lead";
                                                intentA002.putExtra("matched_pattern", strA002);
                                                intentA002.putExtra("access_scope", str13);
                                                intentA002.putExtra("enforce_scope", true);
                                                intentA002.putExtra("access_domains", "[]");
                                                i2 = 1166;
                                                intentA002.putExtra("fragment_type", i2);
                                                intentA002.putExtra("access_fbpermissions", "[]");
                                                intentA002.putExtra("app_set", "[]");
                                                return intentA002;
                                            }
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("en_bulk_outreach", cArr, 6)) {
                                if (22 < i) {
                                    intentA01 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.intentskt.LeadGenBulkOutreachIntentHandler", str, cArr, 22);
                                    if (intentA01 != null) {
                                        strA00 = "fb-messenger-secure://lead_gen_bulk_outreach";
                                        intentA01.putExtra("matched_pattern", strA00);
                                        intentA01.putExtra("access_scope", "SAME_KEY");
                                    }
                                } else {
                                    intentA002 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.LeadGenBulkOutreachIntentHandler", str);
                                    if (intentA002 != null) {
                                        str3 = "fb-messenger-secure://lead_gen_bulk_outreach";
                                        intentA002.putExtra("matched_pattern", str3);
                                        intentA002.putExtra("access_scope", "SAME_KEY");
                                        z = true;
                                        intentA002.putExtra("enforce_scope", z);
                                        intentA002.putExtra("access_domains", "[]");
                                        i2 = 1166;
                                        intentA002.putExtra("fragment_type", i2);
                                        intentA002.putExtra("access_fbpermissions", "[]");
                                        intentA002.putExtra("app_set", "[]");
                                        return intentA002;
                                    }
                                }
                            }
                            intentA01.putExtra("enforce_scope", true);
                            intentA01.putExtra("access_domains", "[]");
                            i3 = 1166;
                            intentA01.putExtra("fragment_type", i3);
                            intentA01.putExtra("access_fbpermissions", "[]");
                            intentA01.putExtra("app_set", "[]");
                            return intentA01;
                        }
                    }
                    break;
            }
        }
        switch (str2.hashCode()) {
            case -803040374:
                if (str2.equals("fb-avatar") && C83593uQ.A08("fb_avatar_editor", cArr, 0)) {
                    return A0A(context, c4uo, str, cArr, i);
                }
                return null;
            case 95945896:
                if (!str2.equals("dummy") || !C83593uQ.A08("pattern", cArr, 0)) {
                    return null;
                }
                if (7 < i) {
                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.crudolib.urimap.runtime.DummyComponentMapActivity", str, cArr, 7);
                    if (intentA00 == null) {
                        return null;
                    }
                } else {
                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.crudolib.urimap.runtime.DummyComponentMapActivity", str);
                    if (intentA00 == null) {
                        return intentA00;
                    }
                }
                intentA00.putExtra("matched_pattern", "dummy://dummy://pattern");
                intentA00.putExtra("access_scope", "PUBLIC");
                intentA00.putExtra("enforce_scope", true);
                intentA00.putExtra("access_domains", "[]");
                A0F(intentA00);
                return intentA00;
            case 951530617:
                if (str2.equals("content") && C83593uQ.A08("com.android.contacts/data/", cArr, 0)) {
                    return A0B(context, c4uo, str, cArr, i);
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:1033:0x0316, code lost:
    
        if (r7 != null) goto L1034;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1036:0x032e, code lost:
    
        if (r7 != null) goto L1034;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1043:0x034a, code lost:
    
        if (r7 != null) goto L1044;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1046:0x0356, code lost:
    
        if (r7 != null) goto L1044;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1053:0x0372, code lost:
    
        if (r7 != null) goto L1054;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1056:0x037e, code lost:
    
        if (r7 != null) goto L1054;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1069:0x03a9, code lost:
    
        if (r7 != null) goto L1070;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1072:0x03b5, code lost:
    
        if (r7 != null) goto L1070;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1079:0x03d1, code lost:
    
        if (r7 != null) goto L1080;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1082:0x03dd, code lost:
    
        if (r7 != null) goto L1080;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1105:0x0426, code lost:
    
        if (r7 != null) goto L1106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1108:0x0432, code lost:
    
        if (r7 != null) goto L1106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1118:0x045e, code lost:
    
        if (r7 != null) goto L1119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1121:0x046a, code lost:
    
        if (r7 != null) goto L1119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1185:0x0562, code lost:
    
        if (r7 != null) goto L1186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1188:0x056e, code lost:
    
        if (r7 != null) goto L1186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1230:0x0620, code lost:
    
        if (r7 != null) goto L1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1233:0x062c, code lost:
    
        if (r7 != null) goto L1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1283:0x06e8, code lost:
    
        if (r7 != null) goto L1284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1286:0x06f4, code lost:
    
        if (r7 != null) goto L1284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1298:0x071c, code lost:
    
        if (r7 != null) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1301:0x0728, code lost:
    
        if (r7 != null) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1316:0x075c, code lost:
    
        if (r7 != null) goto L1317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1319:0x0768, code lost:
    
        if (r7 != null) goto L1317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1326:0x0784, code lost:
    
        if (r7 != null) goto L1327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1330:0x07a1, code lost:
    
        if (r7 != null) goto L1327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1348:0x07de, code lost:
    
        if (r7 != null) goto L1349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1351:0x07ea, code lost:
    
        if (r7 != null) goto L1349;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1361:0x0812, code lost:
    
        if (r7 != null) goto L1362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1364:0x081e, code lost:
    
        if (r7 != null) goto L1362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1387:0x0868, code lost:
    
        if (r7 != null) goto L1388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1390:0x0874, code lost:
    
        if (r7 != null) goto L1388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1397:0x0890, code lost:
    
        if (r7 != null) goto L1398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1400:0x089c, code lost:
    
        if (r7 != null) goto L1398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1431:0x0904, code lost:
    
        if (r7 != null) goto L1432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1436:0x091c, code lost:
    
        if (r7 != null) goto L1432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1443:0x0938, code lost:
    
        if (r7 != null) goto L1444;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1446:0x0943, code lost:
    
        if (r7 != null) goto L1444;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1468:0x0986, code lost:
    
        if (r7 != null) goto L1469;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1472:0x099b, code lost:
    
        if (r7 != null) goto L1469;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1479:0x09b7, code lost:
    
        if (r7 != null) goto L1480;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1482:0x09c2, code lost:
    
        if (r7 != null) goto L1480;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1489:0x09de, code lost:
    
        if (r7 != null) goto L1490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1492:0x09ea, code lost:
    
        if (r7 != null) goto L1490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1531:0x0a96, code lost:
    
        r7.putExtra("matched_pattern", r1);
        r1 = "access_scope";
        r0 = "PUBLIC";
     */
    /* JADX WARN: Code restructure failed: missing block: B:1538:0x0acb, code lost:
    
        if (r7 != null) goto L1539;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1541:0x0ad6, code lost:
    
        if (r7 != null) goto L1539;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1548:0x0af2, code lost:
    
        if (r7 != null) goto L1549;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1552:0x0b07, code lost:
    
        if (r7 != null) goto L1549;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1559:0x0b23, code lost:
    
        if (r7 != null) goto L1560;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1562:0x0b2e, code lost:
    
        if (r7 != null) goto L1560;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1569:0x0b4a, code lost:
    
        if (r7 != null) goto L1570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1577:0x0b7e, code lost:
    
        if (r7 != null) goto L1570;
     */
    /* JADX WARN: Code restructure failed: missing block: B:860:0x0045, code lost:
    
        if (r7 != null) goto L861;
     */
    /* JADX WARN: Code restructure failed: missing block: B:863:0x0051, code lost:
    
        if (r7 != null) goto L861;
     */
    /* JADX WARN: Code restructure failed: missing block: B:874:0x0078, code lost:
    
        if (r7 != null) goto L875;
     */
    /* JADX WARN: Code restructure failed: missing block: B:877:0x0084, code lost:
    
        if (r7 != null) goto L875;
     */
    /* JADX WARN: Code restructure failed: missing block: B:948:0x01bd, code lost:
    
        if (r7 != null) goto L949;
     */
    /* JADX WARN: Code restructure failed: missing block: B:951:0x01c9, code lost:
    
        if (r7 != null) goto L949;
     */
    /* JADX WARN: Code restructure failed: missing block: B:958:0x01e5, code lost:
    
        if (r7 != null) goto L959;
     */
    /* JADX WARN: Code restructure failed: missing block: B:961:0x01f1, code lost:
    
        if (r7 != null) goto L959;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:1506:0x0a26. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:899:0x00e1. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:1500:0x0a04  */
    /* JADX WARN: Removed duplicated region for block: B:1579:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1587:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1614:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1616:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1636:0x04cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1638:0x04c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1675:0x0a34 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1680:0x0a82 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1682:0x0a31 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A09(Context context, C4UO c4uo, String str, char[] cArr, char c, int i) {
        Intent intentA00;
        String str2;
        String strA00;
        int i2;
        int length;
        String str3;
        String strSubstring;
        Bundle bundleA02;
        String str4;
        String str5;
        int i3;
        String strSubstring2;
        int i4;
        String strSubstring3;
        String str6;
        String str7;
        int i5;
        String strSubstring4;
        Bundle bundleA022;
        String str8;
        String str9;
        int i6;
        String strSubstring5;
        Bundle bundleA023;
        int i7;
        String str10;
        int i8;
        String strSubstring6;
        Bundle bundleA024;
        String str11 = "SAME_APP";
        Bundle bundleA0E = null;
        switch (c) {
            case 'n':
                if (1 < i) {
                    char c2 = cArr[1];
                    if (c2 != 'a') {
                        if (c2 == 'o' && C83593uQ.A08("tif_sound_pref", cArr, 2)) {
                            if (16 >= i) {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.messengerprefs.NotificationSoundPreferenceIntentHandler", str);
                                break;
                            } else {
                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.messengerprefs.NotificationSoundPreferenceIntentHandler", str, cArr, 16);
                                break;
                            }
                            str2 = "fb-messenger://notif_sound_pref";
                            intentA00.putExtra("matched_pattern", str2);
                            intentA00.putExtra("access_scope", "SAME_KEY");
                            intentA00.putExtra("enforce_scope", true);
                            intentA00.putExtra("access_domains", "[]");
                            i7 = 1166;
                            intentA00.putExtra("fragment_type", i7);
                            intentA00.putExtra("access_fbpermissions", "[]");
                            intentA00.putExtra("app_set", "[]");
                            break;
                        }
                    } else if (C83593uQ.A08("tive_template_shell", cArr, 2)) {
                        if (21 < i) {
                            char c3 = cArr[21];
                            if (c3 == '/') {
                                i8 = (22 < i && cArr[22] == '?') ? 23 : 22;
                            } else if (c3 != '?') {
                            }
                            int i9 = i - i8;
                            String strA0J = AbstractC76803hP.A0J(cArr, i8, i9);
                            intentA00 = null;
                            Bundle bundle = null;
                            int length2 = 0;
                            int i10 = 0;
                            boolean z = false;
                            while (true) {
                                if (length2 < i9) {
                                    int iA01 = A01(strA0J, length2);
                                    if (iA01 < 0) {
                                        break;
                                    } else {
                                        String strSubstring7 = strA0J.substring(length2, iA01);
                                        int iA00 = A00(strA0J, iA01);
                                        int i11 = iA01 + 1;
                                        if (iA00 > 0) {
                                            strSubstring6 = strA0J.substring(i11, iA00);
                                            length2 = iA00 + 1;
                                        } else {
                                            strSubstring6 = strA0J.substring(i11);
                                            length2 = strA0J.length();
                                        }
                                        int iHashCode = strSubstring7.hashCode();
                                        String strA002 = AbstractC22351AkC.A00(62);
                                        switch (iHashCode) {
                                            case -906336856:
                                                if (strSubstring7.equals("search")) {
                                                    Boolean boolA03 = C83593uQ.A03(strSubstring6);
                                                    if (boolA03 == null) {
                                                        break;
                                                    } else {
                                                        i10 |= 8;
                                                        bundleA0E = A0E(bundleA0E);
                                                        A0K(bundleA0E, boolA03, "search");
                                                    }
                                                } else {
                                                    bundleA024 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                                    if (bundleA024 == null) {
                                                        bundle = bundleA024;
                                                    } else {
                                                        z = true;
                                                    }
                                                }
                                            case 3355:
                                                if (strSubstring7.equals("id")) {
                                                    i10 |= 2;
                                                    bundleA0E = A0E(bundleA0E);
                                                    bundleA0E.putString("id", strSubstring6);
                                                } else {
                                                    bundleA024 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                                    if (bundleA024 == null) {
                                                    }
                                                }
                                                break;
                                            case 3357091:
                                                if (strSubstring7.equals("mode")) {
                                                    i10 |= 4;
                                                    bundleA0E = A0E(bundleA0E);
                                                    bundleA0E.putString("mode", strSubstring6);
                                                } else {
                                                    bundleA024 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                                    if (bundleA024 == null) {
                                                    }
                                                }
                                                break;
                                            case 110371416:
                                                if (strSubstring7.equals("title")) {
                                                    i10 |= 16;
                                                    bundleA0E = A0E(bundleA0E);
                                                    bundleA0E.putString("title", strSubstring6);
                                                } else {
                                                    bundleA024 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                                    if (bundleA024 == null) {
                                                    }
                                                }
                                                break;
                                            case 2104463087:
                                                if (strSubstring7.equals(strA002)) {
                                                    Boolean boolA032 = C83593uQ.A03(strSubstring6);
                                                    if (boolA032 == null) {
                                                        break;
                                                    } else {
                                                        i10 |= 1;
                                                        bundleA0E = A0E(bundleA0E);
                                                        A0K(bundleA0E, boolA032, strA002);
                                                    }
                                                } else {
                                                    bundleA024 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                                    if (bundleA024 == null) {
                                                    }
                                                }
                                                break;
                                            default:
                                                bundleA024 = C83593uQ.A02(strSubstring7, strSubstring6, bundle);
                                                if (bundleA024 == null) {
                                                }
                                                break;
                                        }
                                    }
                                } else {
                                    str10 = (A0L(i10, 0, 31, z) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.nativetemplates.fb.shell.messenger.NativeTemplatesMessengerActivity", str)) != null) ? "fb-messenger://native_template_shell/?id={?id}&search={?!search}&title={?title}&mode={?mode}&hide_title_bar={?!hide_title_bar}" : "fb-messenger://native_template_shell";
                                }
                            }
                        } else {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.nativetemplates.fb.shell.messenger.NativeTemplatesMessengerActivity", str);
                            if (intentA00 != null) {
                                intentA00.putExtra("matched_pattern", str10);
                                str8 = "access_scope";
                                str9 = "SAME_APP";
                            }
                        }
                        intentA00.putExtra(str8, str9);
                        intentA00.putExtra("enforce_scope", true);
                        intentA00.putExtra("access_domains", "[]");
                        i7 = 248;
                        intentA00.putExtra("fragment_type", i7);
                        intentA00.putExtra("access_fbpermissions", "[]");
                        intentA00.putExtra("app_set", "[]");
                    }
                }
                break;
            case 'o':
                if (1 < i) {
                    char c4 = cArr[1];
                    if (c4 == 'a') {
                        if (C83593uQ.A08("uth_account_linking", cArr, 2) && 21 < i) {
                            char c5 = cArr[21];
                            if (c5 == '/') {
                                i6 = (22 < i && cArr[22] == '?') ? 23 : 22;
                            } else if (c5 != '?') {
                            }
                            int i12 = i - i6;
                            String strA0J2 = AbstractC76803hP.A0J(cArr, i6, i12);
                            intentA00 = null;
                            Bundle bundle2 = null;
                            int length3 = 0;
                            int i13 = 0;
                            boolean z2 = false;
                            while (true) {
                                if (length3 < i12) {
                                    int iA012 = A01(strA0J2, length3);
                                    if (iA012 < 0) {
                                        break;
                                    } else {
                                        String strSubstring8 = strA0J2.substring(length3, iA012);
                                        int iA002 = A00(strA0J2, iA012);
                                        int i14 = iA012 + 1;
                                        if (iA002 > 0) {
                                            strSubstring5 = strA0J2.substring(i14, iA002);
                                            length3 = iA002 + 1;
                                        } else {
                                            strSubstring5 = strA0J2.substring(i14);
                                            length3 = strA0J2.length();
                                        }
                                        String str12 = "code";
                                        switch (strSubstring8.hashCode()) {
                                            case 3059181:
                                                if (!strSubstring8.equals("code")) {
                                                    bundleA023 = C83593uQ.A02(strSubstring8, strSubstring5, bundle2);
                                                    if (bundleA023 == null) {
                                                        z2 = true;
                                                        break;
                                                    } else {
                                                        bundle2 = bundleA023;
                                                        break;
                                                    }
                                                } else {
                                                    i13 |= 2;
                                                    bundleA0E = A0E(bundleA0E);
                                                    bundleA0E.putString(str12, strSubstring5);
                                                    break;
                                                }
                                            case 96784904:
                                                if (strSubstring8.equals("error")) {
                                                    i13 |= 1;
                                                    bundleA0E = A0E(bundleA0E);
                                                    bundleA0E.putString("error", strSubstring5);
                                                    break;
                                                } else {
                                                    bundleA023 = C83593uQ.A02(strSubstring8, strSubstring5, bundle2);
                                                    if (bundleA023 == null) {
                                                    }
                                                }
                                                break;
                                            case 109757585:
                                                if (strSubstring8.equals("state")) {
                                                    i13 |= 4;
                                                    bundleA0E = A0E(bundleA0E);
                                                    bundleA0E.putString("state", strSubstring5);
                                                    break;
                                                } else {
                                                    bundleA023 = C83593uQ.A02(strSubstring8, strSubstring5, bundle2);
                                                    if (bundleA023 == null) {
                                                    }
                                                }
                                                break;
                                            case 2009646040:
                                                if (strSubstring8.equals("savetocart")) {
                                                    i13 |= 8;
                                                    bundleA0E = A0E(bundleA0E);
                                                    str12 = "savetocart";
                                                    bundleA0E.putString(str12, strSubstring5);
                                                    break;
                                                } else {
                                                    bundleA023 = C83593uQ.A02(strSubstring8, strSubstring5, bundle2);
                                                    if (bundleA023 == null) {
                                                    }
                                                }
                                                break;
                                            default:
                                                bundleA023 = C83593uQ.A02(strSubstring8, strSubstring5, bundle2);
                                                if (bundleA023 == null) {
                                                }
                                                break;
                                        }
                                    }
                                } else {
                                    Integer num = C0RG.A0C;
                                    if (!C83593uQ.A07(num, i13, 0, 14, z2)) {
                                        if (!C83593uQ.A07(num, i13, 0, 6, z2)) {
                                            if (C83593uQ.A07(num, i13, 0, 1, z2) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.msgroauthaccountlinking.MsgrOAuthAccountLinkingActivity", str)) != null) {
                                                str3 = "fb-messenger://oauth_account_linking/?error={?error}";
                                                break;
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.msgroauthaccountlinking.MsgrOAuthAccountLinkingActivity", str);
                                            if (intentA00 != null) {
                                                str3 = "fb-messenger://oauth_account_linking/?state={?state}&code={?code}";
                                                break;
                                            }
                                        }
                                    } else {
                                        intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.msgroauthaccountlinking.MsgrOAuthAccountLinkingActivity", str);
                                        if (intentA00 != null) {
                                            str3 = "fb-messenger://oauth_account_linking/?state={?state}&code={?code}&savetocart={?savetocart}";
                                            break;
                                        }
                                    }
                                    intentA00.putExtra(str8, str9);
                                    intentA00.putExtra("enforce_scope", true);
                                    intentA00.putExtra("access_domains", "[]");
                                    i7 = 248;
                                    intentA00.putExtra("fragment_type", i7);
                                    intentA00.putExtra("access_fbpermissions", "[]");
                                    intentA00.putExtra("app_set", "[]");
                                }
                            }
                        }
                    } else if (c4 == 'p' && 2 < i) {
                        char c6 = cArr[2];
                        if (c6 != 'e') {
                            if (c6 == 't' && C83593uQ.A08("imistic", cArr, 3)) {
                                if (10 >= i) {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.OptimisticGroupThreadIntentHandler", str);
                                    break;
                                } else {
                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.OptimisticGroupThreadIntentHandler", str, cArr, 10);
                                    break;
                                }
                                str4 = "fb-messenger://optimistic";
                                intentA00.putExtra("matched_pattern", str4);
                                str6 = "access_scope";
                                str7 = str11;
                                intentA00.putExtra(str6, str7);
                                intentA00.putExtra("enforce_scope", true);
                                intentA00.putExtra("access_domains", "[]");
                                i7 = 1166;
                                intentA00.putExtra("fragment_type", i7);
                                intentA00.putExtra("access_fbpermissions", "[]");
                                intentA00.putExtra("app_set", "[]");
                                break;
                            }
                        } else if (C83593uQ.A08("n_notes_creation", cArr, 3)) {
                            if (19 >= i) {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.presence.note.ui.creation.NotesCreationIntentHandler", str);
                                break;
                            } else {
                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.presence.note.ui.creation.NotesCreationIntentHandler", str, cArr, 19);
                                break;
                            }
                            str2 = "fb-messenger://open_notes_creation";
                            intentA00.putExtra("matched_pattern", str2);
                            intentA00.putExtra("access_scope", "SAME_KEY");
                            intentA00.putExtra("enforce_scope", true);
                            intentA00.putExtra("access_domains", "[]");
                            i7 = 1166;
                            intentA00.putExtra("fragment_type", i7);
                            intentA00.putExtra("access_fbpermissions", "[]");
                            intentA00.putExtra("app_set", "[]");
                        }
                    }
                }
                break;
            case 'p':
                if (1 < i) {
                    char c7 = cArr[1];
                    if (c7 != '2') {
                        if (c7 != 'a') {
                            if (c7 != 'e') {
                                if (c7 == 'r' && C83593uQ.A08("o_mode_bm_", cArr, 2) && 12 < i) {
                                    char c8 = cArr[12];
                                    if (c8 != 'a') {
                                        if (c8 == 'f' && C83593uQ.A08("ull_screen_opt_in", cArr, 13)) {
                                            if (30 >= i) {
                                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.professionalmode.businesstools.upsell.deeplink.ProfessionalModeBusinessToolsDeeplinkActivity", str);
                                                break;
                                            } else {
                                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.professionalmode.businesstools.upsell.deeplink.ProfessionalModeBusinessToolsDeeplinkActivity", str, cArr, 30);
                                                break;
                                            }
                                            str4 = "fb-messenger://pro_mode_bm_full_screen_opt_in";
                                            intentA00.putExtra("matched_pattern", str4);
                                            str6 = "access_scope";
                                            str7 = str11;
                                        }
                                    } else if (C83593uQ.A08("ds_creation_opt_in", cArr, 13) && 31 < i) {
                                        char c9 = cArr[31];
                                        if (c9 == '/') {
                                            i4 = (32 < i && cArr[32] == '?') ? 33 : 32;
                                        } else if (c9 != '?') {
                                        }
                                        int i15 = i - i4;
                                        String strA0J3 = AbstractC76803hP.A0J(cArr, i4, i15);
                                        intentA00 = null;
                                        int length4 = 0;
                                        Bundle bundle3 = null;
                                        int i16 = 0;
                                        boolean z3 = false;
                                        while (true) {
                                            if (length4 < i15) {
                                                int iA013 = A01(strA0J3, length4);
                                                if (iA013 < 0) {
                                                    break;
                                                } else {
                                                    String strSubstring9 = strA0J3.substring(length4, iA013);
                                                    int iA003 = A00(strA0J3, iA013);
                                                    int i17 = iA013 + 1;
                                                    if (iA003 > 0) {
                                                        strSubstring3 = strA0J3.substring(i17, iA003);
                                                        length4 = iA003 + 1;
                                                    } else {
                                                        strSubstring3 = strA0J3.substring(i17);
                                                        length4 = strA0J3.length();
                                                    }
                                                    if (strSubstring9.equals("ad_action")) {
                                                        i16 |= 1;
                                                        bundleA0E = A0E(bundleA0E);
                                                        bundleA0E.putString("ad_action", strSubstring3);
                                                    } else {
                                                        String strA003 = AbstractC22351AkC.A00(436);
                                                        if (strSubstring9.equals(strA003)) {
                                                            i16 |= 2;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString(strA003, strSubstring3);
                                                        } else {
                                                            Bundle bundleA025 = C83593uQ.A02(strSubstring9, strSubstring3, bundle3);
                                                            if (bundleA025 != null) {
                                                                bundle3 = bundleA025;
                                                            } else {
                                                                z3 = true;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (C83593uQ.A07(C0RG.A00, i16, 3, 3, z3) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.professionalmode.adscreation.optinflow.ProModeAdsCreationOptInActivity", str)) != null) {
                                                str4 = "fb-messenger://pro_mode_bm_ads_creation_opt_in/?ad_entrypoint={ad_entrypoint}&ad_action={ad_action}";
                                            }
                                        }
                                    }
                                }
                            } else if (C83593uQ.A08("riodic_deprecation_soft_block", cArr, 2)) {
                                if (31 >= i) {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.PeriodicDeprecationSoftBlockIntentHandler", str);
                                    break;
                                } else {
                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.intentskt.PeriodicDeprecationSoftBlockIntentHandler", str, cArr, 31);
                                    break;
                                }
                                str2 = "fb-messenger://periodic_deprecation_soft_block";
                                intentA00.putExtra("matched_pattern", str2);
                                intentA00.putExtra("access_scope", "SAME_KEY");
                            }
                        } else if (C83593uQ.A08("ge_", cArr, 2)) {
                            intentA00 = null;
                            if (5 < i) {
                                char c10 = cArr[5];
                                if (c10 != 'r') {
                                    if (c10 == 's' && C83593uQ.A08("ettings_notification", cArr, 6)) {
                                        if (26 < i) {
                                            char c11 = cArr[26];
                                            if (c11 == '/') {
                                                i3 = (27 < i && cArr[27] == '?') ? 28 : 27;
                                            } else if (c11 != '?') {
                                            }
                                            int i18 = i - i3;
                                            String strA0J4 = AbstractC76803hP.A0J(cArr, i3, i18);
                                            int length5 = 0;
                                            Bundle bundle4 = null;
                                            int i19 = 0;
                                            boolean z4 = false;
                                            while (true) {
                                                if (length5 < i18) {
                                                    int iA014 = A01(strA0J4, length5);
                                                    if (iA014 < 0) {
                                                        break;
                                                    } else {
                                                        String strSubstring10 = strA0J4.substring(length5, iA014);
                                                        int iA004 = A00(strA0J4, iA014);
                                                        int i20 = iA014 + 1;
                                                        if (iA004 > 0) {
                                                            strSubstring2 = strA0J4.substring(i20, iA004);
                                                            length5 = iA004 + 1;
                                                        } else {
                                                            strSubstring2 = strA0J4.substring(i20);
                                                            length5 = strA0J4.length();
                                                        }
                                                        if (strSubstring10.equals("page_id")) {
                                                            i19 = 1;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("page_id", strSubstring2);
                                                        } else {
                                                            Bundle bundleA026 = C83593uQ.A02(strSubstring10, strSubstring2, bundle4);
                                                            if (bundleA026 != null) {
                                                                bundle4 = bundleA026;
                                                            } else {
                                                                z4 = true;
                                                            }
                                                        }
                                                    }
                                                } else if (C83593uQ.A07(C0RG.A0C, i19, 1, 1, z4) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.business.bizrtc.deeplink.PageSettingsNotificationHandler", str)) != null) {
                                                    str5 = "fb-messenger://page_settings_notification/?page_id={page_id}";
                                                }
                                            }
                                        } else {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.bizrtc.deeplink.PageSettingsNotificationHandler", str);
                                            if (intentA00 != null) {
                                                str5 = "fb-messenger://page_settings_notification";
                                                intentA00.putExtra("matched_pattern", str5);
                                                str6 = "access_scope";
                                                str7 = "PUBLIC";
                                            }
                                        }
                                    }
                                } else if (C83593uQ.A08("tc_notification_to_account_switch", cArr, 6)) {
                                    if (39 >= i) {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.bizrtc.handler.PageIncomingCallNotificationIntentHandler", str);
                                        break;
                                    } else {
                                        intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.business.bizrtc.handler.PageIncomingCallNotificationIntentHandler", str, cArr, 39);
                                        break;
                                    }
                                    str2 = "fb-messenger://page_rtc_notification_to_account_switch";
                                    intentA00.putExtra("matched_pattern", str2);
                                    intentA00.putExtra("access_scope", "SAME_KEY");
                                }
                            }
                        }
                        intentA00.putExtra("enforce_scope", true);
                        intentA00.putExtra("access_domains", "[]");
                        i7 = 1166;
                        intentA00.putExtra("fragment_type", i7);
                        intentA00.putExtra("access_fbpermissions", "[]");
                        intentA00.putExtra("app_set", "[]");
                        break;
                    } else if (2 < i) {
                        char c12 = cArr[2];
                        if (c12 != 'b') {
                            if (c12 == 'm' && C83593uQ.A08("_3pp", cArr, 3)) {
                                if (7 >= i) {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.payments.p2m.intents.ThirdPartyPlatformIntentHandler", str);
                                    break;
                                } else {
                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.payments.p2m.intents.ThirdPartyPlatformIntentHandler", str, cArr, 7);
                                    break;
                                }
                                str4 = "fb-messenger://p2m_3pp";
                                intentA00.putExtra("matched_pattern", str4);
                                str6 = "access_scope";
                                str7 = str11;
                            }
                        } else if (C83593uQ.A08("_thread_event_", cArr, 3) && 17 < i) {
                            char c13 = cArr[17];
                            if (c13 != 'a') {
                                if (c13 == 'b' && C83593uQ.A08("loks_controller", cArr, 18)) {
                                    if (33 >= i) {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.shared.deeplink.P2BThreadEventBloksControllerDeeplinkHandler", str);
                                        break;
                                    } else {
                                        intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.business.shared.deeplink.P2BThreadEventBloksControllerDeeplinkHandler", str, cArr, 33);
                                        break;
                                    }
                                    str5 = "fb-messenger://p2b_thread_event_bloks_controller";
                                    intentA00.putExtra("matched_pattern", str5);
                                    str6 = "access_scope";
                                    str7 = "PUBLIC";
                                }
                            } else if (C83593uQ.A08("sync_controller", cArr, 18)) {
                                if (33 >= i) {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.business.shared.deeplink.P2BThreadEventAsyncControllerDeeplinkHandler", str);
                                    break;
                                } else {
                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.business.shared.deeplink.P2BThreadEventAsyncControllerDeeplinkHandler", str, cArr, 33);
                                    break;
                                }
                                intentA00.putExtra("matched_pattern", "fb-messenger://p2b_thread_event_async_controller");
                                intentA00.putExtra("access_scope", "ALL_FAMILY");
                                intentA00.putExtra("enforce_scope", false);
                                intentA00.putExtra("access_domains", "[]");
                                i7 = 1166;
                                intentA00.putExtra("fragment_type", i7);
                                intentA00.putExtra("access_fbpermissions", "[]");
                                intentA00.putExtra("app_set", "[]");
                            }
                        }
                    }
                    intentA00.putExtra(str6, str7);
                    intentA00.putExtra("enforce_scope", true);
                    intentA00.putExtra("access_domains", "[]");
                    i7 = 1166;
                    intentA00.putExtra("fragment_type", i7);
                    intentA00.putExtra("access_fbpermissions", "[]");
                    intentA00.putExtra("app_set", "[]");
                }
                break;
            case 'q':
                if (1 < i) {
                    char c14 = cArr[1];
                    if (c14 != 'p') {
                        if (c14 == 'u' && C83593uQ.A08("icksnap", cArr, 2)) {
                            if (9 >= i) {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.quicksnap.intenthandler.QuicksnapIntentHandler", str);
                                if (intentA00 != null) {
                                    str4 = "fb-messenger://quicksnap";
                                    intentA00.putExtra("matched_pattern", str4);
                                    str6 = "access_scope";
                                    str7 = str11;
                                }
                            } else if (cArr[9] == '_' && C83593uQ.A08("reaction", cArr, 10)) {
                                if (18 >= i) {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.quicksnap.intenthandler.QuicksnapIntentHandler", str);
                                    break;
                                } else {
                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.quicksnap.intenthandler.QuicksnapIntentHandler", str, cArr, 18);
                                    break;
                                }
                                str4 = "fb-messenger://quicksnap_reaction";
                                intentA00.putExtra("matched_pattern", str4);
                                str6 = "access_scope";
                                str7 = str11;
                            }
                        }
                    } else if (C83593uQ.A08("_nudity_protections_default_on_nux", cArr, 2)) {
                        if (36 >= i) {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.wellbeing.ondevicenudity.userconsent.deeplink.NudityProtectionDefaultOnNuxIntentHandler", str);
                            break;
                        } else {
                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.wellbeing.ondevicenudity.userconsent.deeplink.NudityProtectionDefaultOnNuxIntentHandler", str, cArr, 36);
                            break;
                        }
                        str4 = "fb-messenger://qp_nudity_protections_default_on_nux";
                        intentA00.putExtra("matched_pattern", str4);
                        str6 = "access_scope";
                        str7 = str11;
                    }
                    intentA00.putExtra(str6, str7);
                    intentA00.putExtra("enforce_scope", true);
                    intentA00.putExtra("access_domains", "[]");
                    i7 = 1166;
                    intentA00.putExtra("fragment_type", i7);
                    intentA00.putExtra("access_fbpermissions", "[]");
                    intentA00.putExtra("app_set", "[]");
                    break;
                }
                break;
            case 'r':
                if (C83593uQ.A08("es", cArr, 1) && 3 < i) {
                    char c15 = cArr[3];
                    if (c15 == 'h') {
                        str11 = "SAME_KEY";
                        if (C83593uQ.A08("are_hub", cArr, 4)) {
                            if (11 < i) {
                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.stickers.threadview.intent.MessengerReshareHubIntentHandler", str, cArr, 11);
                                if (intentA00 != null) {
                                    str2 = "fb-messenger://reshare_hub";
                                    intentA00.putExtra("matched_pattern", str2);
                                    intentA00.putExtra("access_scope", "SAME_KEY");
                                    intentA00.putExtra("enforce_scope", true);
                                    intentA00.putExtra("access_domains", "[]");
                                    i7 = 1166;
                                    intentA00.putExtra("fragment_type", i7);
                                    intentA00.putExtra("access_fbpermissions", "[]");
                                    intentA00.putExtra("app_set", "[]");
                                }
                            } else {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.stickers.threadview.intent.MessengerReshareHubIntentHandler", str);
                                if (intentA00 != null) {
                                    str4 = "fb-messenger://reshare_hub";
                                    intentA00.putExtra("matched_pattern", str4);
                                    str6 = "access_scope";
                                    str7 = str11;
                                    intentA00.putExtra(str6, str7);
                                    intentA00.putExtra("enforce_scope", true);
                                    intentA00.putExtra("access_domains", "[]");
                                    i7 = 1166;
                                    intentA00.putExtra("fragment_type", i7);
                                    intentA00.putExtra("access_fbpermissions", "[]");
                                    intentA00.putExtra("app_set", "[]");
                                }
                            }
                        }
                    } else if (c15 == 'p' && C83593uQ.A08("onsive_", cArr, 4) && 11 < i) {
                        char c16 = cArr[11];
                        if (c16 != 'g') {
                            if (c16 == 't' && C83593uQ.A08("racker", cArr, 12)) {
                                if (18 >= i) {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.ResponsiveTrackerIntentHandler", str);
                                    break;
                                } else {
                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.ResponsiveTrackerIntentHandler", str, cArr, 18);
                                    break;
                                }
                                str2 = "fb-messenger://responsive_tracker";
                                intentA00.putExtra("matched_pattern", str2);
                                intentA00.putExtra("access_scope", "SAME_KEY");
                                intentA00.putExtra("enforce_scope", true);
                                intentA00.putExtra("access_domains", "[]");
                                i7 = 1166;
                                intentA00.putExtra("fragment_type", i7);
                                intentA00.putExtra("access_fbpermissions", "[]");
                                intentA00.putExtra("app_set", "[]");
                                break;
                            }
                        } else if (C83593uQ.A08("uide", cArr, 12)) {
                            if (16 >= i) {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.ResponsiveGuideIntentHandler", str);
                                break;
                            } else {
                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.ResponsiveGuideIntentHandler", str, cArr, 16);
                                break;
                            }
                            str4 = "fb-messenger://responsive_guide";
                            intentA00.putExtra("matched_pattern", str4);
                            str6 = "access_scope";
                            str7 = str11;
                            intentA00.putExtra(str6, str7);
                            intentA00.putExtra("enforce_scope", true);
                            intentA00.putExtra("access_domains", "[]");
                            i7 = 1166;
                            intentA00.putExtra("fragment_type", i7);
                            intentA00.putExtra("access_fbpermissions", "[]");
                            intentA00.putExtra("app_set", "[]");
                        }
                    }
                }
                break;
            case 's':
                if (1 < i) {
                    char c17 = cArr[1];
                    if (c17 != 'c') {
                        if (c17 != 'e') {
                            if (c17 != 'o') {
                                if (c17 == 'h') {
                                    if (C83593uQ.A08("are", cArr, 2) && 5 < i) {
                                        int i21 = 6;
                                        char c18 = cArr[5];
                                        if (c18 != '/') {
                                            if (c18 == '?') {
                                                i2 = i - i21;
                                                String strA0J5 = AbstractC76803hP.A0J(cArr, i21, i2);
                                                intentA00 = null;
                                                Bundle bundle5 = null;
                                                length = 0;
                                                int i22 = 0;
                                                boolean z5 = false;
                                                while (true) {
                                                    if (length >= i2) {
                                                        if (C83593uQ.A07(C0RG.A00, i22, 15, 15, z5) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.sharing.ShareLauncherActivity", str)) != null) {
                                                            str3 = "fb-messenger://share/?fbid=value={fbid}&share_title={share_title}&share_caption={share_caption}&share_media_url={share_media_url}";
                                                            break;
                                                        }
                                                    } else {
                                                        int iA015 = A01(strA0J5, length);
                                                        if (iA015 < 0) {
                                                            break;
                                                        } else {
                                                            String strSubstring11 = strA0J5.substring(length, iA015);
                                                            int iA005 = A00(strA0J5, iA015);
                                                            int i23 = iA015 + 1;
                                                            if (iA005 > 0) {
                                                                strSubstring = strA0J5.substring(i23, iA005);
                                                                length = iA005 + 1;
                                                            } else {
                                                                strSubstring = strA0J5.substring(i23);
                                                                length = strA0J5.length();
                                                            }
                                                            switch (strSubstring11.hashCode()) {
                                                                case -1528675962:
                                                                    if (strSubstring11.equals("share_caption")) {
                                                                        i22 |= 2;
                                                                        bundleA0E = A0E(bundleA0E);
                                                                        bundleA0E.putString("share_caption", strSubstring);
                                                                    } else {
                                                                        bundleA02 = C83593uQ.A02(strSubstring11, strSubstring, bundle5);
                                                                        if (bundleA02 != null) {
                                                                            bundle5 = bundleA02;
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                    }
                                                                case -780070348:
                                                                    if (strSubstring11.equals("share_media_url")) {
                                                                        i22 |= 4;
                                                                        bundleA0E = A0E(bundleA0E);
                                                                        bundleA0E.putString("share_media_url", strSubstring);
                                                                    } else {
                                                                        bundleA02 = C83593uQ.A02(strSubstring11, strSubstring, bundle5);
                                                                        if (bundleA02 != null) {
                                                                        }
                                                                    }
                                                                    break;
                                                                case 3136215:
                                                                    if (!strSubstring11.equals("fbid")) {
                                                                        bundleA02 = C83593uQ.A02(strSubstring11, strSubstring, bundle5);
                                                                        if (bundleA02 != null) {
                                                                        }
                                                                    } else if (!strSubstring.equals("value={fbid}")) {
                                                                        break;
                                                                    } else {
                                                                        i22 |= 1;
                                                                    }
                                                                    break;
                                                                case 407646712:
                                                                    if (strSubstring11.equals("share_title")) {
                                                                        i22 |= 8;
                                                                        bundleA0E = A0E(bundleA0E);
                                                                        bundleA0E.putString("share_title", strSubstring);
                                                                    } else {
                                                                        bundleA02 = C83593uQ.A02(strSubstring11, strSubstring, bundle5);
                                                                        if (bundleA02 != null) {
                                                                        }
                                                                    }
                                                                    break;
                                                                default:
                                                                    bundleA02 = C83593uQ.A02(strSubstring11, strSubstring, bundle5);
                                                                    if (bundleA02 != null) {
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (c18 == '_' && 6 < i) {
                                                char c19 = cArr[6];
                                                if (c19 != 'c') {
                                                    if (c19 == 'u' && C83593uQ.A08("sername", cArr, 7)) {
                                                        if (14 >= i) {
                                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.invites.intent.MessengerShareUsernameIntentHandler", str);
                                                            break;
                                                        } else {
                                                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.invites.intent.MessengerShareUsernameIntentHandler", str, cArr, 14);
                                                            break;
                                                        }
                                                        str4 = "fb-messenger://share_username";
                                                        intentA00.putExtra("matched_pattern", str4);
                                                        str6 = "access_scope";
                                                        str7 = str11;
                                                    }
                                                } else if (C83593uQ.A08("ontact_invite", cArr, 7)) {
                                                    if (20 >= i) {
                                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.invites.intent.MessengerContactInviteIntentHandler", str);
                                                        break;
                                                    } else {
                                                        intentA00 = C83593uQ.A01(context, c4uo, C0RG.A00, "com.facebook.messaging.invites.intent.MessengerContactInviteIntentHandler", str, cArr, 20);
                                                        break;
                                                    }
                                                    str4 = "fb-messenger://share_contact_invite";
                                                    intentA00.putExtra("matched_pattern", str4);
                                                    str6 = "access_scope";
                                                    str7 = str11;
                                                }
                                                intentA00.putExtra(str6, str7);
                                            }
                                        } else if (6 < i && cArr[6] == '?') {
                                            i21 = 7;
                                            i2 = i - i21;
                                            String strA0J52 = AbstractC76803hP.A0J(cArr, i21, i2);
                                            intentA00 = null;
                                            Bundle bundle52 = null;
                                            length = 0;
                                            int i222 = 0;
                                            boolean z52 = false;
                                            while (true) {
                                                if (length >= i2) {
                                                }
                                            }
                                        }
                                        intentA00.putExtra(str8, str9);
                                        intentA00.putExtra("enforce_scope", true);
                                        intentA00.putExtra("access_domains", "[]");
                                        i7 = 248;
                                        intentA00.putExtra("fragment_type", i7);
                                        intentA00.putExtra("access_fbpermissions", "[]");
                                        intentA00.putExtra("app_set", "[]");
                                        break;
                                    }
                                } else {
                                    if (c17 != 'i') {
                                        if (c17 != 't') {
                                            if (c17 == 'u' && C83593uQ.A08("pporthome", cArr, 2)) {
                                                if (11 >= i) {
                                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.supporthome.SupportHomeControllerDeeplinkHandler", str);
                                                    break;
                                                } else {
                                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.supporthome.SupportHomeControllerDeeplinkHandler", str, cArr, 11);
                                                    break;
                                                }
                                                str5 = "fb-messenger://supporthome";
                                                intentA00.putExtra("matched_pattern", str5);
                                                str6 = "access_scope";
                                                str7 = "PUBLIC";
                                            }
                                        } else if (C83593uQ.A08("ickerstore", cArr, 2)) {
                                            if (12 >= i) {
                                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.stickers.store.StickerStoreIntentHandler", str);
                                                break;
                                            } else {
                                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.stickers.store.StickerStoreIntentHandler", str, cArr, 12);
                                                break;
                                            }
                                            str2 = "fb-messenger://stickerstore";
                                            intentA00.putExtra("matched_pattern", str2);
                                            intentA00.putExtra("access_scope", "SAME_KEY");
                                        }
                                    } else if (C83593uQ.A08("lverstone", cArr, 2)) {
                                        if (11 >= i) {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.aibot.links.MessengerSilverstoneDeeplinkHandler", str);
                                            break;
                                        } else {
                                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.aibot.links.MessengerSilverstoneDeeplinkHandler", str, cArr, 11);
                                            break;
                                        }
                                        str5 = "fb-messenger://silverstone";
                                        intentA00.putExtra("matched_pattern", str5);
                                        str6 = "access_scope";
                                        str7 = "PUBLIC";
                                    }
                                    intentA00.putExtra(str6, str7);
                                }
                            } else if (C83593uQ.A08("cial_channel", cArr, 2)) {
                                if (14 >= i) {
                                    intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.GroupThreadIntentHandler", str);
                                    break;
                                } else {
                                    intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.GroupThreadIntentHandler", str, cArr, 14);
                                    break;
                                }
                                strA00 = "fb-messenger://social_channel";
                                intentA00.putExtra("matched_pattern", strA00);
                                intentA00.putExtra("access_scope", "ALL_FAMILY");
                            }
                        } else if (C83593uQ.A08("ttings/reachabilitysettings", cArr, 2)) {
                            if (29 >= i) {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.deeplink.ReachabilitySettingsIntentHandler", str);
                                break;
                            } else {
                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.deeplink.ReachabilitySettingsIntentHandler", str, cArr, 29);
                                break;
                            }
                            strA00 = "fb-messenger://settings/reachabilitysettings";
                            intentA00.putExtra("matched_pattern", strA00);
                            intentA00.putExtra("access_scope", "ALL_FAMILY");
                        }
                    } else if (C83593uQ.A08("_user_thread", cArr, 2)) {
                        if (14 >= i) {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.SecretConversationUserThreadIntentHandler", str);
                            break;
                        } else {
                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.SecretConversationUserThreadIntentHandler", str, cArr, 14);
                            break;
                        }
                        str2 = "fb-messenger://sc_user_thread";
                        intentA00.putExtra("matched_pattern", str2);
                        intentA00.putExtra("access_scope", "SAME_KEY");
                    }
                    intentA00.putExtra("enforce_scope", true);
                    intentA00.putExtra("access_domains", "[]");
                    i7 = 1166;
                    intentA00.putExtra("fragment_type", i7);
                    intentA00.putExtra("access_fbpermissions", "[]");
                    intentA00.putExtra("app_set", "[]");
                }
                break;
            case 't':
                if (1 < i) {
                    char c20 = cArr[1];
                    if (c20 == 'h') {
                        if (2 < i) {
                            char c21 = cArr[2];
                            if (c21 == 'i') {
                                if (C83593uQ.A08("rd_party_oauth", cArr, 3) && 17 < i) {
                                    char c22 = cArr[17];
                                    if (c22 == '/') {
                                        i5 = (18 < i && cArr[18] == '?') ? 19 : 18;
                                    } else if (c22 != '?') {
                                    }
                                    int i24 = i - i5;
                                    String strA0J6 = AbstractC76803hP.A0J(cArr, i5, i24);
                                    intentA00 = null;
                                    Bundle bundle6 = null;
                                    int length6 = 0;
                                    int i25 = 0;
                                    boolean z6 = false;
                                    while (true) {
                                        if (length6 >= i24) {
                                            if (A0L(i25, 0, 7, z6) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.messaging.fx.thirdpartyoauth.FxMsgrThirdPartyOAuthActivity", str)) != null) {
                                                str3 = "fb-messenger://third_party_oauth?state={?state}&code={?code}&error={?error}";
                                                break;
                                            }
                                        } else {
                                            int iA016 = A01(strA0J6, length6);
                                            if (iA016 < 0) {
                                                break;
                                            } else {
                                                String strSubstring12 = strA0J6.substring(length6, iA016);
                                                int iA006 = A00(strA0J6, iA016);
                                                int i26 = iA016 + 1;
                                                if (iA006 > 0) {
                                                    strSubstring4 = strA0J6.substring(i26, iA006);
                                                    length6 = iA006 + 1;
                                                } else {
                                                    strSubstring4 = strA0J6.substring(i26);
                                                    length6 = strA0J6.length();
                                                }
                                                switch (strSubstring12.hashCode()) {
                                                    case 3059181:
                                                        if (!strSubstring12.equals("code")) {
                                                            bundleA022 = C83593uQ.A02(strSubstring12, strSubstring4, bundle6);
                                                            if (bundleA022 != null) {
                                                                z6 = true;
                                                                break;
                                                            } else {
                                                                bundle6 = bundleA022;
                                                                break;
                                                            }
                                                        } else {
                                                            i25 |= 1;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("code", strSubstring4);
                                                            break;
                                                        }
                                                    case 96784904:
                                                        if (strSubstring12.equals("error")) {
                                                            i25 |= 2;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("error", strSubstring4);
                                                            break;
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring12, strSubstring4, bundle6);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    case 109757585:
                                                        if (strSubstring12.equals("state")) {
                                                            i25 |= 4;
                                                            bundleA0E = A0E(bundleA0E);
                                                            bundleA0E.putString("state", strSubstring4);
                                                            break;
                                                        } else {
                                                            bundleA022 = C83593uQ.A02(strSubstring12, strSubstring4, bundle6);
                                                            if (bundleA022 != null) {
                                                            }
                                                        }
                                                        break;
                                                    default:
                                                        bundleA022 = C83593uQ.A02(strSubstring12, strSubstring4, bundle6);
                                                        if (bundleA022 != null) {
                                                        }
                                                        break;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (c21 == 'r' && C83593uQ.A08("ead", cArr, 3) && 6 < i) {
                                char c23 = cArr[6];
                                if (c23 != 'k') {
                                    if (c23 == 's') {
                                        if (7 >= i) {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.inbox.intent.InboxIntentHandler", str);
                                            if (intentA00 != null) {
                                                strA00 = AbstractC93724aA.A00(80);
                                                intentA00.putExtra("matched_pattern", strA00);
                                                intentA00.putExtra("access_scope", "ALL_FAMILY");
                                            }
                                        } else if (cArr[7] == 'e' && C83593uQ.A08("ttings", cArr, 8)) {
                                            if (14 >= i) {
                                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.neue.threadsettings.ThreadSettingsIntentHandler", str);
                                                break;
                                            } else {
                                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.neue.threadsettings.ThreadSettingsIntentHandler", str, cArr, 14);
                                                break;
                                            }
                                            str4 = "fb-messenger://threadsettings";
                                            intentA00.putExtra("matched_pattern", str4);
                                            str6 = "access_scope";
                                            str7 = str11;
                                            intentA00.putExtra(str6, str7);
                                        }
                                    }
                                } else if (C83593uQ.A08("eystring", cArr, 7)) {
                                    if (15 >= i) {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.ThreadKeyStringIntentHandler", str);
                                        break;
                                    } else {
                                        intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.ThreadKeyStringIntentHandler", str, cArr, 15);
                                        break;
                                    }
                                    str2 = "fb-messenger://threadkeystring";
                                    intentA00.putExtra("matched_pattern", str2);
                                    intentA00.putExtra("access_scope", "SAME_KEY");
                                }
                            }
                        }
                    } else if (c20 != 'o') {
                        if (c20 == 'r' && C83593uQ.A08("ansfer_your_information_redirect", cArr, 2)) {
                            if (34 >= i) {
                                intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.fxcal.transferyourinformation.TYIRedirectUrlHandler", str);
                                break;
                            } else {
                                intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.fxcal.transferyourinformation.TYIRedirectUrlHandler", str, cArr, 34);
                                break;
                            }
                            str5 = "fb-messenger://transfer_your_information_redirect";
                            intentA00.putExtra("matched_pattern", str5);
                            str6 = "access_scope";
                            str7 = "PUBLIC";
                            intentA00.putExtra(str6, str7);
                        }
                    } else if (C83593uQ.A08("p_level_event_creation", cArr, 2)) {
                        if (24 >= i) {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.communitymessaging.events.creation.intent.CommunityMessagingTopLevelEventCreationIntentHandler", str);
                            break;
                        } else {
                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.communitymessaging.events.creation.intent.CommunityMessagingTopLevelEventCreationIntentHandler", str, cArr, 24);
                            break;
                        }
                        str2 = "fb-messenger://top_level_event_creation";
                        intentA00.putExtra("matched_pattern", str2);
                        intentA00.putExtra("access_scope", "SAME_KEY");
                    }
                    intentA00.putExtra("enforce_scope", true);
                    intentA00.putExtra("access_domains", "[]");
                    i7 = 1166;
                    intentA00.putExtra("fragment_type", i7);
                    intentA00.putExtra("access_fbpermissions", "[]");
                    intentA00.putExtra("app_set", "[]");
                    break;
                }
                break;
            case 'u':
                if (1 < i) {
                    char c24 = cArr[1];
                    if (c24 != 'n') {
                        if (c24 == 'p') {
                            intentA00 = null;
                            if (2 < i) {
                                char c25 = cArr[2];
                                if (c25 != 'd') {
                                    if (c25 == 'l' && C83593uQ.A08("oad_contacts_settings", cArr, 3)) {
                                        if (24 >= i) {
                                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.contacts.settings.mesettings.intent.UploadContactsSettingsIntentHandler", str);
                                            break;
                                        } else {
                                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.contacts.settings.mesettings.intent.UploadContactsSettingsIntentHandler", str, cArr, 24);
                                            break;
                                        }
                                        intentA00.putExtra("matched_pattern", "fb-messenger://upload_contacts_settings");
                                        intentA00.putExtra("access_scope", "PUBLIC");
                                        intentA00.putExtra("enforce_scope", false);
                                        intentA00.putExtra("access_domains", "[]");
                                        i7 = 1166;
                                        intentA00.putExtra("fragment_type", i7);
                                        intentA00.putExtra("access_fbpermissions", "[]");
                                        intentA00.putExtra("app_set", "[]");
                                        break;
                                    }
                                } else if (C83593uQ.A08("ate_app", cArr, 3)) {
                                    if (10 >= i) {
                                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threads.intents.intentskt.MessengerUpdateIntentHandler", str);
                                        break;
                                    } else {
                                        intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threads.intents.intentskt.MessengerUpdateIntentHandler", str, cArr, 10);
                                        break;
                                    }
                                    str4 = "fb-messenger://update_app";
                                    intentA00.putExtra("matched_pattern", str4);
                                    str6 = "access_scope";
                                    str7 = str11;
                                    intentA00.putExtra(str6, str7);
                                    intentA00.putExtra("enforce_scope", true);
                                    intentA00.putExtra("access_domains", "[]");
                                    i7 = 1166;
                                    intentA00.putExtra("fragment_type", i7);
                                    intentA00.putExtra("access_fbpermissions", "[]");
                                    intentA00.putExtra("app_set", "[]");
                                }
                            }
                        }
                    } else if (C83593uQ.A08("read_sort_qp_try_it", cArr, 2)) {
                        if (21 >= i) {
                            intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.threadlist.unread.qp.UnreadSortQpTryItIntentHandler", str);
                            break;
                        } else {
                            intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.threadlist.unread.qp.UnreadSortQpTryItIntentHandler", str, cArr, 21);
                            break;
                        }
                        str2 = "fb-messenger://unread_sort_qp_try_it";
                        intentA00.putExtra("matched_pattern", str2);
                        intentA00.putExtra("access_scope", "SAME_KEY");
                        intentA00.putExtra("enforce_scope", true);
                        intentA00.putExtra("access_domains", "[]");
                        i7 = 1166;
                        intentA00.putExtra("fragment_type", i7);
                        intentA00.putExtra("access_fbpermissions", "[]");
                        intentA00.putExtra("app_set", "[]");
                    }
                }
                break;
            case 'v':
                if (C83593uQ.A08("erifyphonenux", cArr, 1)) {
                    if (14 >= i) {
                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.neue.nux.VerifyPhoneNuxIntentHandler", str);
                        break;
                    } else {
                        intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.neue.nux.VerifyPhoneNuxIntentHandler", str, cArr, 14);
                        break;
                    }
                    str2 = "fb-messenger://verifyphonenux";
                    intentA00.putExtra("matched_pattern", str2);
                    intentA00.putExtra("access_scope", "SAME_KEY");
                    intentA00.putExtra("enforce_scope", true);
                    intentA00.putExtra("access_domains", "[]");
                    i7 = 1166;
                    intentA00.putExtra("fragment_type", i7);
                    intentA00.putExtra("access_fbpermissions", "[]");
                    intentA00.putExtra("app_set", "[]");
                    break;
                }
                break;
            case 'y':
                if (C83593uQ.A08("outh_defaults_first_nux", cArr, 1)) {
                    if (24 >= i) {
                        intentA00 = C83593uQ.A00(context, null, c4uo, "com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.nux.YouthDefaultsFirstNuxIntentHandler", str);
                        break;
                    } else {
                        intentA00 = C83593uQ.A01(context, c4uo, C0RG.A0C, "com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.nux.YouthDefaultsFirstNuxIntentHandler", str, cArr, 24);
                        break;
                    }
                    str2 = "fb-messenger://youth_defaults_first_nux";
                    intentA00.putExtra("matched_pattern", str2);
                    intentA00.putExtra("access_scope", "SAME_KEY");
                    intentA00.putExtra("enforce_scope", true);
                    intentA00.putExtra("access_domains", "[]");
                    i7 = 1166;
                    intentA00.putExtra("fragment_type", i7);
                    intentA00.putExtra("access_fbpermissions", "[]");
                    intentA00.putExtra("app_set", "[]");
                    break;
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x0015, code lost:
    
        if (r2 != '?') goto L138;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:151:0x0065. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0070 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent A0A(Context context, C4UO c4uo, String str, char[] cArr, int i) {
        String strSubstring;
        Bundle bundleA02;
        Bundle bundleA0E = null;
        if (16 < i) {
            int i2 = 17;
            char c = cArr[16];
            if (c == '/') {
                if (17 < i && cArr[17] == '?') {
                    i2 = 18;
                    int i3 = i - i2;
                    String strA0J = AbstractC76803hP.A0J(cArr, i2, i3);
                    Intent intentA00 = null;
                    Bundle bundle = null;
                    int length = 0;
                    int i4 = 0;
                    boolean z = false;
                    while (true) {
                        if (length < i3) {
                            int iA01 = A01(strA0J, length);
                            if (iA01 >= 0) {
                                String strSubstring2 = strA0J.substring(length, iA01);
                                int iA00 = A00(strA0J, iA01);
                                int i5 = iA01 + 1;
                                if (iA00 > 0) {
                                    strSubstring = strA0J.substring(i5, iA00);
                                    length = iA00 + 1;
                                } else {
                                    strSubstring = strA0J.substring(i5);
                                    length = strA0J.length();
                                }
                                String str2 = "post_save_share_option";
                                switch (strSubstring2.hashCode()) {
                                    case -1853231955:
                                        if (strSubstring2.equals("surface")) {
                                            i4 |= 1024;
                                            bundleA0E = A0E(bundleA0E);
                                            bundleA0E.putString("surface", strSubstring);
                                        } else {
                                            bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                            if (bundleA02 != null) {
                                                bundle = bundleA02;
                                            } else {
                                                z = true;
                                            }
                                        }
                                    case -1613093687:
                                        if (strSubstring2.equals("on_launch_navigation_data")) {
                                            i4 |= 32;
                                            if (bundleA0E == null) {
                                                bundleA0E = new Bundle(2);
                                            }
                                            bundleA0E.putString("on_launch_navigation_data", strSubstring);
                                        } else {
                                            bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                            if (bundleA02 != null) {
                                            }
                                        }
                                        break;
                                    case -1429847026:
                                        if (strSubstring2.equals("destination")) {
                                            i4 |= 1;
                                            bundleA0E = A0E(bundleA0E);
                                            bundleA0E.putString("destination", strSubstring);
                                        } else {
                                            bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                            if (bundleA02 != null) {
                                            }
                                        }
                                        break;
                                    case -84625186:
                                        if (strSubstring2.equals("source_type")) {
                                            i4 |= 512;
                                            bundleA0E = A0E(bundleA0E);
                                            bundleA0E.putString("source_type", strSubstring);
                                        } else {
                                            bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                            if (bundleA02 != null) {
                                            }
                                        }
                                        break;
                                    case 109457:
                                        if (strSubstring2.equals("nux")) {
                                            Boolean boolA03 = C83593uQ.A03(strSubstring);
                                            if (boolA03 == null) {
                                                break;
                                            } else {
                                                i4 |= 8;
                                                bundleA0E = A0E(bundleA0E);
                                                A0K(bundleA0E, boolA03, "nux");
                                            }
                                        } else {
                                            bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                            if (bundleA02 != null) {
                                            }
                                        }
                                        break;
                                    case 211193821:
                                        if (strSubstring2.equals("on_launch_navigate_to")) {
                                            i4 |= 16;
                                            bundleA0E = A0E(bundleA0E);
                                            bundleA0E.putString("on_launch_navigate_to", strSubstring);
                                        } else {
                                            bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                            if (bundleA02 != null) {
                                            }
                                        }
                                        break;
                                    case 554362209:
                                        if (strSubstring2.equals("target_user_id")) {
                                            i4 |= EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH;
                                            bundleA0E = A0E(bundleA0E);
                                            bundleA0E.putString("target_user_id", strSubstring);
                                        } else {
                                            bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                            if (bundleA02 != null) {
                                            }
                                        }
                                        break;
                                    case 701088376:
                                        if (strSubstring2.equals("post_save_share_option")) {
                                            i4 |= 64;
                                            bundleA0E = A0E(bundleA0E);
                                            bundleA0E.putString(str2, strSubstring);
                                        } else {
                                            bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                            if (bundleA02 != null) {
                                            }
                                        }
                                        break;
                                    case 911550545:
                                        if (strSubstring2.equals("post_save_wait_time_millis")) {
                                            Long lA04 = C83593uQ.A04(strSubstring);
                                            if (lA04 == null) {
                                                break;
                                            } else {
                                                i4 |= 128;
                                                bundleA0E = A0E(bundleA0E);
                                                bundleA0E.putLong("post_save_wait_time_millis", lA04.longValue());
                                            }
                                        } else {
                                            bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                            if (bundleA02 != null) {
                                            }
                                        }
                                        break;
                                    case 951230092:
                                        if (strSubstring2.equals("redirect_url")) {
                                            i4 |= 256;
                                            bundleA0E = A0E(bundleA0E);
                                            str2 = "redirect_url";
                                            bundleA0E.putString(str2, strSubstring);
                                        } else {
                                            bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                            if (bundleA02 != null) {
                                            }
                                        }
                                        break;
                                    case 1225089881:
                                        if (strSubstring2.equals("mechanism")) {
                                            i4 |= 4;
                                            bundleA0E = A0E(bundleA0E);
                                            str2 = "mechanism";
                                            bundleA0E.putString(str2, strSubstring);
                                        } else {
                                            bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                            if (bundleA02 != null) {
                                            }
                                        }
                                        break;
                                    case 1664719745:
                                        if (strSubstring2.equals("initial_category_id")) {
                                            i4 |= 2;
                                            bundleA0E = A0E(bundleA0E);
                                            str2 = "initial_category_id";
                                            bundleA0E.putString(str2, strSubstring);
                                        } else {
                                            bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                            if (bundleA02 != null) {
                                            }
                                        }
                                        break;
                                    default:
                                        bundleA02 = C83593uQ.A02(strSubstring2, strSubstring, bundle);
                                        if (bundleA02 != null) {
                                        }
                                        break;
                                }
                            }
                        } else if (A0L(i4, 0, 4095, z) && (intentA00 = C83593uQ.A00(context, bundleA0E, c4uo, "com.facebook.fbavatar.FbAvatarEditorActivity", str)) != null) {
                            intentA00.putExtra("matched_pattern", "fb-avatar://fb-avatar://fb_avatar_editor?surface={?surface}&mechanism={?mechanism}&nux={?!nux}&source_type={?source_type}&destination={?destination}&post_save_share_option={?post_save_share_option}&post_save_wait_time_millis={?#post_save_wait_time_millis}&initial_category_id={?initial_category_id}&redirect_url={?redirect_url}&on_launch_navigate_to={?on_launch_navigate_to}&on_launch_navigation_data={?on_launch_navigation_data}&target_user_id={?target_user_id}");
                            A0J(intentA00, "ALL_FAMILY");
                        }
                    }
                    return intentA00;
                }
            }
        }
        return null;
    }

    public static Intent A0B(Context context, C4UO c4uo, String str, char[] cArr, int i) {
        Intent intentA00 = null;
        Bundle bundle = new Bundle(2);
        int[] iArrA09 = C83593uQ.A09(bundle, "id", cArr, 26);
        if (iArrA09 != null) {
            int i2 = iArrA09[0];
            int i3 = iArrA09[1];
            if (i3 < 1 || i3 > 3) {
                throw C18O.A0V("Unexpected templateType: ", i3);
            }
            bundle.putString("id", AbstractC76803hP.A0J(cArr, 26, i2 - 26));
            if (i <= i2 && (intentA00 = C83593uQ.A00(context, bundle, c4uo, "com.facebook.messaging.phonebookintegration.contactsrowclickhandler.ContactRowMessengerClickIntentHandler", str)) != null) {
                A0I(intentA00, "content://content://com.android.contacts/data/{id}");
            }
        }
        return intentA00;
    }

    public static Intent A0C(Context context, String str) {
        Intent className = new Intent().setClassName(context, "com.facebook.messenger.neue.MainActivity");
        C24750yX.A0C(className);
        return className.putExtra("key_uri", str).putExtra("key_sanitized_uri", new C0Ha().CtX(str));
    }

    public static Intent A0D(Context context, String str) {
        return A02(context, null, str);
    }

    @NeverInline
    public static Bundle A0E(Bundle bundle) {
        return bundle == null ? new Bundle(2) : bundle;
    }

    @NeverInline
    public static void A0F(Intent intent) {
        intent.putExtra("fragment_type", 248);
        intent.putExtra("access_fbpermissions", "[]");
        intent.putExtra("app_set", "[]");
    }

    public static void A0G(Intent intent) {
        intent.putExtra("fragment_type", 1166);
        intent.putExtra("access_fbpermissions", "[]");
        intent.putExtra("app_set", "[]");
    }

    public static void A0H(Intent intent, String str) {
        intent.putExtra("matched_pattern", str);
        intent.putExtra("access_scope", "ALL_FAMILY");
    }

    public static void A0I(Intent intent, String str) {
        intent.putExtra("matched_pattern", str);
        intent.putExtra("access_scope", "PUBLIC");
        intent.putExtra("enforce_scope", true);
        intent.putExtra("access_domains", "[]");
        intent.putExtra("fragment_type", 1166);
        intent.putExtra("access_fbpermissions", "[]");
        intent.putExtra("app_set", "[]");
    }

    public static void A0J(Intent intent, String str) {
        intent.putExtra("access_scope", str);
        intent.putExtra("enforce_scope", true);
        intent.putExtra("access_domains", "[]");
        intent.putExtra("fragment_type", 248);
        intent.putExtra("access_fbpermissions", "[]");
        intent.putExtra("app_set", "[]");
    }

    public static void A0K(BaseBundle baseBundle, Boolean bool, String str) {
        baseBundle.putBoolean(str, bool.booleanValue());
    }

    @NeverInline
    public static boolean A0L(int i, int i2, int i3, boolean z) {
        return C83593uQ.A07(C0RG.A0C, i, i2, i3, z);
    }
}
