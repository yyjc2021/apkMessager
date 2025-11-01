package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Parcelable;
import com.facebook.media.attachment.Kaleidoscope;
import com.google.common.base.Preconditions;

/* renamed from: X.GPs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34403GPs {
    public Context A00;
    public Boolean A01;
    public Boolean A02;
    public Integer A03;
    public Integer A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;

    public static Intent A00(C34403GPs c34403GPs) throws PackageManager.NameNotFoundException {
        Intent intentA03;
        Context context = c34403GPs.A00;
        if (new C60002nv(context, context.getPackageManager()).A01(14)) {
            intentA03 = AbstractC76803hP.A03();
            intentA03.setClassName("com.facebook.appmanager", "com.facebook.oxygen.appmanager.appupdate.AppUpdateRequestRedirectActivity");
            intentA03.putExtra("package_name", c34403GPs.A05).putExtra("fallback_intent", (Parcelable) null);
            if (A02(c34403GPs)) {
                C072409y c072409y = new C072409y();
                c072409y.A0D = true;
                intentA03.putExtra("intent_sender", c072409y.A01(context, 0, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING).getIntentSender());
            }
            Boolean bool = c34403GPs.A02;
            if (bool != null) {
                intentA03.putExtra("should_show_back_navigation", bool);
            }
            String str = c34403GPs.A06;
            if (str != null) {
                intentA03.putExtra("referrer", str);
            }
            String str2 = c34403GPs.A0B;
            if (str2 != null) {
                intentA03.putExtra("utm_source", str2);
            }
            String str3 = c34403GPs.A0A;
            if (str3 != null) {
                intentA03.putExtra("utm_medium", str3);
            }
            String str4 = c34403GPs.A07;
            if (str4 != null) {
                intentA03.putExtra("utm_campaign", str4);
            }
            String str5 = c34403GPs.A08;
            if (str5 != null) {
                intentA03.putExtra("utm_content", str5);
            }
            String str6 = c34403GPs.A0C;
            if (str6 != null) {
                intentA03.putExtra("utm_term", str6);
            }
            String str7 = c34403GPs.A09;
            if (str7 != null) {
                intentA03.putExtra("utm_id", str7);
            }
            Boolean bool2 = c34403GPs.A01;
            if (bool2 != null) {
                intentA03.putExtra("autostart", bool2);
            }
            Integer num = c34403GPs.A03;
            if (num != null) {
                intentA03.setFlags(num.intValue());
            }
            String str8 = c34403GPs.A0D;
            if (str8 != null) {
                intentA03.putExtra("flow_id", str8);
            }
            Integer num2 = c34403GPs.A04;
            if (num2 != null) {
                intentA03.putExtra("override_app_detail_ui_type", num2);
                return intentA03;
            }
        } else {
            PackageManager packageManager = context.getPackageManager();
            boolean z = false;
            try {
                Preconditions.checkNotNull(packageManager);
                packageManager.getPackageInfo(c34403GPs.A05, 0);
                z = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            String str9 = c34403GPs.A05;
            IntentSender intentSender = null;
            if (str9 == null) {
                throw AnonymousClass001.A0L("The package to be installed cannot be null.");
            }
            if (A02(c34403GPs)) {
                C072409y c072409y2 = new C072409y();
                c072409y2.A0D = true;
                intentSender = c072409y2.A01(context, 0, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING).getIntentSender();
            }
            Boolean bool3 = c34403GPs.A01;
            Boolean bool4 = bool3 != null ? bool3 : null;
            String str10 = c34403GPs.A06;
            String str11 = str10 != null ? str10 : null;
            Boolean bool5 = c34403GPs.A02;
            Boolean bool6 = bool5 != null ? bool5 : null;
            String str12 = c34403GPs.A0D;
            String str13 = str12 != null ? str12 : null;
            Integer num3 = c34403GPs.A04;
            Integer num4 = num3 != null ? num3 : null;
            Boolean boolValueOf = Boolean.valueOf(z);
            intentA03 = AbstractC76803hP.A03();
            intentA03.setClassName("com.facebook.appmanager", "com.facebook.oxygen.appmanager.ui.landing.StubInstallActivity");
            intentA03.putExtra("package_name", str9);
            intentA03.putExtra("method_type", "internal_or_cross_install");
            if (boolValueOf != null) {
                intentA03.putExtra("update_flow", boolValueOf.booleanValue());
            }
            if (bool4 != null) {
                intentA03.putExtra("auto_start_install", bool4.booleanValue());
                if (intentSender != null) {
                    intentA03.putExtra("intent_sender", intentSender);
                }
            }
            if (str11 != null) {
                intentA03.putExtra("referrer", str11);
            }
            if (bool6 != null) {
                intentA03.putExtra("show_back_navigation", bool6);
            }
            if (str13 != null) {
                intentA03.putExtra("xapp_flow_id", str13);
            }
            if (num4 != null) {
                intentA03.putExtra("override_app_detail_ui_type", num4);
            }
            Integer num5 = c34403GPs.A03;
            if (num5 != null) {
                intentA03.setFlags(num5.intValue());
            }
        }
        return intentA03;
    }

    public static void A01(C34403GPs c34403GPs) {
        c34403GPs.A04 = 0;
        AbstractC10200Or.A08(c34403GPs.A00, A00(c34403GPs));
    }

    public static boolean A02(C34403GPs c34403GPs) {
        String str;
        int length;
        PackageManager packageManager = c34403GPs.A00.getPackageManager();
        try {
            Preconditions.checkNotNull(packageManager);
            Signature[] signatureArr = packageManager.getPackageInfo("com.facebook.appmanager", 64).signatures;
            if (signatureArr == null || (length = signatureArr.length) == 0) {
                str = "AppManager has no signature.";
            } else if (length > 1) {
                str = "AppManager has multiple signatures.";
            } else {
                Signature signature = signatureArr[0];
                if (AbstractC60092o4.A00.equals(signature) || AbstractC60092o4.A01.equals(signature)) {
                    return true;
                }
                str = "AppManager does not have trusted Oxygen preload signature.";
            }
            C18960nH.A0F("OxygenAppUpdateRequest", str);
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            C18960nH.A0I("OxygenAppUpdateRequest", "Failed to get AppManager info.", e);
            return false;
        }
    }
}
