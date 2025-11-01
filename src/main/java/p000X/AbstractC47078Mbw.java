package p000X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.common.util.StringLocaleUtil;
import java.util.Iterator;

/* renamed from: X.Mbw */
/* loaded from: classes9.dex */
public abstract class AbstractC47078Mbw {
    /* JADX WARN: Removed duplicated region for block: B:105:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00a5 A[PHI: r1
      0x00a5: PHI (r1v13 boolean) = (r1v12 boolean), (r1v11 boolean) binds: [B:133:0x00ca, B:128:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(NDP ndp, String str, String str2, boolean z) {
        Object[] objArr;
        String str3;
        Uri uriA04;
        String strSubstring;
        String strSubstring2;
        if (ndp != null) {
            String str4 = ndp.A00;
            if (str4 != null) {
                boolean z2 = ndp.A01.isEmpty() ? false : true;
                if (z2 && !TextUtils.isEmpty(str)) {
                    try {
                        uriA04 = C0C4.A04(str);
                    } catch (SecurityException e) {
                        objArr = new Object[]{e};
                        str3 = "URL parsing threw security exception: %s";
                        NBY.A00("IABStickyUTMParamsDecorator", str3, objArr);
                        uriA04 = null;
                        if (uriA04 != null) {
                        }
                        return str;
                    } catch (Exception e2) {
                        objArr = new Object[]{e2};
                        str3 = "URL parsing threw exception: %s";
                        NBY.A00("IABStickyUTMParamsDecorator", str3, objArr);
                        uriA04 = null;
                        if (uriA04 != null) {
                        }
                        return str;
                    }
                    if (!uriA04.isHierarchical()) {
                        uriA04 = null;
                    }
                    if (uriA04 != null) {
                        String lowerCaseLocaleSafe = StringLocaleUtil.toLowerCaseLocaleSafe(uriA04.getAuthority());
                        String lowerCaseLocaleSafe2 = StringLocaleUtil.toLowerCaseLocaleSafe(str4);
                        boolean z3 = false;
                        if (lowerCaseLocaleSafe2 != null && lowerCaseLocaleSafe != null) {
                            if (lowerCaseLocaleSafe2.startsWith("www") || lowerCaseLocaleSafe2.startsWith("ww1")) {
                                strSubstring = lowerCaseLocaleSafe2.substring(4);
                                if (!lowerCaseLocaleSafe.startsWith("www") || lowerCaseLocaleSafe.startsWith("ww1")) {
                                    strSubstring2 = lowerCaseLocaleSafe.substring(4);
                                    if (!AbstractC57752iI.A00(strSubstring2, "www.facebook.com")) {
                                        boolean zA00 = true;
                                        if (TextUtils.isEmpty(str2) || str2 == null || !AbstractC44812L6r.A1C(str2).contains(str4)) {
                                            zA00 = AbstractC57752iI.A00(strSubstring, strSubstring2);
                                            if (!z) {
                                                z3 = zA00;
                                            } else if (zA00 || strSubstring2.contains(strSubstring) || strSubstring.contains(strSubstring2)) {
                                                z3 = true;
                                            }
                                        }
                                    }
                                } else {
                                    boolean zStartsWith = lowerCaseLocaleSafe.startsWith("ww2");
                                    strSubstring2 = lowerCaseLocaleSafe;
                                    if (zStartsWith) {
                                    }
                                    if (!AbstractC57752iI.A00(strSubstring2, "www.facebook.com")) {
                                    }
                                }
                            } else {
                                boolean zStartsWith2 = lowerCaseLocaleSafe2.startsWith("ww2");
                                strSubstring = lowerCaseLocaleSafe2;
                                if (zStartsWith2) {
                                }
                                if (lowerCaseLocaleSafe.startsWith("www")) {
                                    strSubstring2 = lowerCaseLocaleSafe.substring(4);
                                    if (!AbstractC57752iI.A00(strSubstring2, "www.facebook.com")) {
                                    }
                                }
                            }
                        }
                        if (z3) {
                            Uri.Builder builderPath = new Uri.Builder().scheme(uriA04.getScheme()).authority(uriA04.getAuthority()).path(uriA04.getPath());
                            try {
                                Iterator<String> it = uriA04.getQueryParameterNames().iterator();
                                while (it.hasNext()) {
                                    String strA0h = AnonymousClass001.A0h(it);
                                    builderPath.appendQueryParameter(strA0h, uriA04.getQueryParameter(strA0h));
                                }
                                for (Pair pair : ndp.A01) {
                                    if (uriA04.getQueryParameter((String) pair.first) == null) {
                                        builderPath.appendQueryParameter((String) pair.first, (String) pair.second);
                                    }
                                }
                                return AbstractC44811L6q.A0U(builderPath);
                            } catch (UnsupportedOperationException e3) {
                                NBY.A00("IABStickyUTMParamsDecorator", "URL parsing threw unsupported operation exception: %s", e3);
                                return uriA04.toString();
                            }
                        }
                    }
                }
            }
        }
        return str;
    }
}
