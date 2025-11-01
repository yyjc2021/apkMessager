package p000X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.intentlogger.BumpUpLogEndpointMobileConfigListener;
import com.facebook.secure.intentlogger.IntentLoggerMobileConfigListener;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.099, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass099 {
    public final C0M4 A01 = C272118f.A00(65727);
    public final C0M4 A02 = C272118f.A00(275);
    public final C0M4 A00 = C272118f.A00(274);

    public static C56332fO A00(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "android_security_fb4a_intent_with_redirect_uri"), 6);
    }

    public static C56332fO A01(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "android_security_fb4a_intent_logging"), 4);
    }

    public static void A03(Activity activity, JSONObject jSONObject) {
        if (jSONObject != null) {
            C56332fO c56332fOA01 = A01(AbstractC187008qz.A00());
            if (C0JZ.A00(c56332fOA01)) {
                c56332fOA01.A0C("activity_name", AnonymousClass001.A0Y(activity));
                c56332fOA01.A0C("intent", jSONObject.toString());
                C0H5 c0h5A00 = AbstractC07730Ca.A00(activity, activity.getIntent());
                c56332fOA01.A0C("caller_identity", c0h5A00 != null ? c0h5A00.toString() : StrictModeDI.empty);
                c56332fOA01.Beo();
            }
        }
    }

    public C08800Hc A06(Activity activity) {
        int i;
        C02M.A05("IntentLogger.onIncomingIntent", 1708527333);
        try {
            if (((MobileConfigUnsafeContext) C1CO.A07()).Ac4(36310843226588742L)) {
                Intent intent = activity.getIntent();
                C02M.A05("IntentLogger.parseIntent", -252683762);
                try {
                    try {
                        C0M4 c0m4 = this.A02;
                        C08800Hc c08800HcA00 = C0HZ.A00(intent, ((IntentLoggerMobileConfigListener) c0m4.get()).A07(), ((IntentLoggerMobileConfigListener) c0m4.get()).A06());
                        C02M.A00(-1587685195);
                        if (c08800HcA00 != null) {
                            A02(activity, intent, c08800HcA00, c08800HcA00.A01);
                            C02M.A00(-78645587);
                            return c08800HcA00;
                        }
                    } catch (JSONException e) {
                        ((C0NH) this.A01.get()).softReport("IntentLogger", "Error parsing incoming intent.", e);
                        C02M.A00(-1009581671);
                    }
                    i = -219009592;
                } catch (Throwable th) {
                    C02M.A00(-907505301);
                    throw th;
                }
            } else {
                i = -822911615;
            }
            C02M.A00(i);
            return null;
        } catch (Throwable th2) {
            C02M.A00(2067997581);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[LOOP:2: B:29:0x008f->B:77:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02(Activity activity, Intent intent, C08800Hc c08800Hc, JSONObject jSONObject) {
        boolean zMatches;
        Boolean boolValueOf;
        String strA00;
        List list;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A07();
        if (mobileConfigUnsafeContext.Ac4(2342155136635310537L)) {
            Set setA02 = ((BumpUpLogEndpointMobileConfigListener) this.A00.get()).A02();
            if (Boolean.valueOf(setA02 == null ? false : setA02.contains(AnonymousClass001.A0Y(activity))).booleanValue()) {
            }
        } else {
            C0Q5 c0q5A05 = ((IntentLoggerMobileConfigListener) this.A02.get()).A05();
            if (c0q5A05 != null) {
                List list2 = c0q5A05.A00;
                Boolean bool = false;
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        List list3 = (List) it.next();
                        Boolean boolA0K = AnonymousClass001.A0K();
                        Iterator it2 = list3.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            C0Q4 c0q4 = (C0Q4) it2.next();
                            Pattern pattern = c0q4.A01;
                            if (pattern == null || pattern.toString().equals("_null_")) {
                                String strA002 = C0Q4.A00(intent, c0q4);
                                if (strA002 != null) {
                                    boolean zIsEmpty = strA002.isEmpty();
                                    zMatches = false;
                                    if (zIsEmpty) {
                                        zMatches = true;
                                    }
                                }
                            } else if (pattern.toString().equals("_any_")) {
                                String strA003 = C0Q4.A00(intent, c0q4);
                                if (strA003 != null) {
                                    boolean z = strA003.isEmpty();
                                    zMatches = !Boolean.valueOf(z).booleanValue();
                                }
                            } else {
                                Pattern pattern2 = c0q4.A01;
                                boolValueOf = bool;
                                if (pattern2 != null && (strA00 = C0Q4.A00(intent, c0q4)) != null) {
                                    zMatches = pattern2.matcher(strA00).matches();
                                }
                                if (boolValueOf.booleanValue()) {
                                    boolA0K = bool;
                                    break;
                                }
                            }
                            boolValueOf = Boolean.valueOf(zMatches);
                            if (boolValueOf.booleanValue()) {
                            }
                        }
                        if (boolA0K.booleanValue()) {
                            bool = boolA0K;
                            break;
                        }
                    }
                }
                boolean z2 = bool.booleanValue() ? false : true;
                if (mobileConfigUnsafeContext.Ac4(Boolean.valueOf(z2).booleanValue() ? 36310843226457668L : 2342153852440544839L)) {
                    A03(activity, jSONObject);
                }
            }
        }
        if (!mobileConfigUnsafeContext.Ac4(36310843226523205L) || (list = c08800Hc.A00) == null || list.isEmpty()) {
            return;
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            A04((Uri) it3.next());
        }
    }

    private void A04(Uri uri) {
        int i;
        String scheme;
        String scheme2 = uri.getScheme();
        if (scheme2 == null || scheme2.equalsIgnoreCase("http") || scheme2.equalsIgnoreCase("https")) {
            return;
        }
        for (String str : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null && queryParameter.contains(":")) {
                String strSubstring = queryParameter.substring(0, queryParameter.indexOf(":"));
                if (!strSubstring.isEmpty() && Character.isLetter(strSubstring.charAt(0))) {
                    while (true) {
                        if (i < strSubstring.length()) {
                            char cCharAt = strSubstring.charAt(i);
                            i = (Character.isLetterOrDigit(cCharAt) || cCharAt == '+' || cCharAt == '-' || cCharAt == '.') ? i + 1 : 1;
                        } else {
                            Uri uriA03 = C0C4.A03(new C83953vD((C0NH) this.A01.get(), "SecureUriParser"), queryParameter, true);
                            if (uriA03 != null && (scheme = uriA03.getScheme()) != null && !scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https")) {
                                A05(uri, uriA03, str, scheme2, scheme);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void A05(Uri uri, Uri uri2, String str, String str2, String str3) {
        C56332fO c56332fOA00 = A00(AbstractC187008qz.A00());
        if (C0JZ.A00(c56332fOA00)) {
            c56332fOA00.A0C("param_name_with_redirect_uri", str);
            c56332fOA00.A0C("uri_scheme", str2);
            c56332fOA00.A0C("uri_authority", uri.getAuthority());
            c56332fOA00.A0C("redirect_uri_scheme", str3);
            c56332fOA00.A0C("redirect_uri_authority", uri2.getAuthority());
            C0Ha c0Ha = new C0Ha();
            C0HY c0hy = AnonymousClass089.A04;
            c56332fOA00.A00.A7X(c0Ha.A03(uri, c0hy), "sanitized_uri");
            c56332fOA00.A00.A7X(new C0Ha().A03(uri2, c0hy), "sanitized_redirect_uri");
            c56332fOA00.Beo();
        }
    }
}
