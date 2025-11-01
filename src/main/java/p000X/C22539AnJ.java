package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.ttrc.C0265MC;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;

/* renamed from: X.AnJ */
/* loaded from: classes6.dex */
public final class C22539AnJ {
    public final Context A00 = C18N.A0D();
    public final HashSet A01 = new HashSet(AbstractC16250gj.A1H(CO6.A02, CO6.A05, CO6.A03, CO6.A04));
    public final HashSet A02 = new HashSet(C24750yX.A07(EnumC26023CNx.A02));

    public static C27792D4l A00(C176248Ks c176248Ks) {
        return C176248Ks.A00(c176248Ks).A02(CO6.A01, c176248Ks.A04);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x010d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(CO6 co6, CO3 co3, EnumC26023CNx enumC26023CNx, FbUserSession fbUserSession, C22539AnJ c22539AnJ, Long l, String str, String str2, String str3, Throwable th, long j) throws IllegalAccessException, PackageManager.NameNotFoundException, IllegalArgumentException, InvocationTargetException {
        String str4;
        Object[] objArr;
        String str5;
        PackageInfo packageInfo;
        PackageManager packageManager;
        String str6;
        String str7;
        PackageManager packageManager2;
        PackageInfo packageInfo2;
        AbstractC29061Hl.A06(fbUserSession, 67894);
        if (C18N.A1X(C1CO.A08(), 2342156553976683832L) && (c22539AnJ.A01.contains(co6) || c22539AnJ.A02.contains(enumC26023CNx))) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(C0265MC.android_traffic_qoe.__CONFIG__));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(co6, "event");
            c62112rgA0A.A7f(C18M.A00(55), str);
            c62112rgA0A.A6X(C18M.A00(107), Long.valueOf(j));
            Long lValueOf = null;
            if (str2 != null) {
                try {
                    lValueOf = Long.valueOf(Long.parseLong(str2));
                } catch (NumberFormatException e) {
                    C18960nH.A0N("CoplayEventsLogger", "Failed to Long.parseLong value: %s", str2, e);
                }
            }
            c62112rgA0A.A6X("game_id", lValueOf);
            Long lValueOf2 = null;
            if (str3 != null) {
                try {
                    lValueOf2 = Long.valueOf(Long.parseLong(str3));
                } catch (NumberFormatException e2) {
                    C18960nH.A0N("CoplayEventsLogger", "Failed to Long.parseLong value: %s", str3, e2);
                }
            }
            c62112rgA0A.A6X("match_id", lValueOf2);
            c62112rgA0A.A6X("index_in_game_list", l);
            c62112rgA0A.A5q(enumC26023CNx, "surface");
            c62112rgA0A.A5q(co3, C18M.A00(587));
            if (th != null) {
                c62112rgA0A.A7f("exception_type", AnonymousClass001.A0Y(th));
                c62112rgA0A.A7f("exception_message", th.getMessage());
                c62112rgA0A.A7f(AbstractC93724aA.A00(78), th.getStackTrace().toString());
            }
            Context context = c22539AnJ.A00;
            try {
                Object objInvoke = Class.forName(AnonymousClass000.A00(200)).getMethod(AnonymousClass000.A00(235), null).invoke(null, null);
                C24750yX.A0K(objInvoke, "null cannot be cast to non-null type kotlin.String");
                str7 = (String) objInvoke;
                packageManager2 = context.getPackageManager();
            } catch (Exception e3) {
                str4 = "CoplayEventsLogger";
                objArr = new Object[]{e3};
                str5 = "Failed to get WebView package information";
            }
            if (packageManager2 != null) {
                try {
                    packageInfo2 = packageManager2.getPackageInfo(str7, 0);
                } catch (PackageManager.NameNotFoundException e4) {
                    str4 = "CoplayEventsLogger";
                    objArr = new Object[]{e4};
                    str5 = "Failed to get package info for WebView package";
                    AbstractC19000nL.A04(str4, str5, objArr);
                    try {
                        Object objInvoke2 = Class.forName("androidx.webkit.WebViewCompat").getDeclaredMethod("getCurrentWebViewPackage", Context.class).invoke(null, context);
                        C24750yX.A0K(objInvoke2, "null cannot be cast to non-null type android.content.pm.PackageInfo");
                        packageInfo = (PackageInfo) objInvoke2;
                    } catch (Exception unused) {
                        packageInfo = null;
                    }
                    packageManager = context.getPackageManager();
                    if (packageManager != null) {
                    }
                    if (packageInfo != null) {
                    }
                    c62112rgA0A.Beo();
                }
                if (packageInfo2 != null) {
                    str6 = packageInfo2.versionName;
                } else {
                    Object objInvoke22 = Class.forName("androidx.webkit.WebViewCompat").getDeclaredMethod("getCurrentWebViewPackage", Context.class).invoke(null, context);
                    C24750yX.A0K(objInvoke22, "null cannot be cast to non-null type android.content.pm.PackageInfo");
                    packageInfo = (PackageInfo) objInvoke22;
                    packageManager = context.getPackageManager();
                    if (packageManager != null) {
                        try {
                            packageInfo = packageManager.getPackageInfo("com.google.android.webview", 0);
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                    }
                    if (packageInfo != null) {
                        str6 = packageInfo.versionName;
                    }
                }
                if (str6 != null) {
                    c62112rgA0A.A7f(AnonymousClass000.A00(267), str6);
                }
            }
            c62112rgA0A.Beo();
        }
    }

    @NeverInline
    public final C27792D4l A02(CO6 co6, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return new C27792D4l(co6, fbUserSession, AbstractC29061Hl.A02(fbUserSession, 68169), AbstractC29061Hl.A02(fbUserSession, 68177), AbstractC29061Hl.A02(fbUserSession, 65713), this, this);
    }

    @NeverInline
    public final C27792D4l A03(FbUserSession fbUserSession) {
        return A02(CO6.A0P, fbUserSession);
    }
}
