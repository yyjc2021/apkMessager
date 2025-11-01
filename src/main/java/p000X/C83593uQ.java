package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3uQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83593uQ {
    public static final C83593uQ A00 = new C83593uQ();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Intent A00(Context context, Bundle bundle, C4UO c4uo, String str, String str2) {
        String strA00;
        C0M4 c0m4;
        C4T5 c4t5;
        Intent className = new Intent().setClassName(context, str);
        C24750yX.A0C(className);
        if (bundle != null) {
            className.putExtras(bundle);
        }
        Intent intentPutExtra = className.putExtra("key_uri", str2).putExtra("key_sanitized_uri", new C0Ha().CtX(str2));
        if (intentPutExtra != null && c4uo != null) {
            String str3 = str;
            C0M4 c0m42 = c4uo.A08;
            String strA002 = ((C41654JlD) c0m42.get()).A00(str);
            if (strA002 != null) {
                str3 = strA002;
            }
            String str4 = "com.facebook.zero.settings.MobileCenterURLHandler";
            switch (str3.hashCode()) {
                case -1542294190:
                    if (str3.equals("com.facebook.zero.settings.MobileCenterURLHandler")) {
                        if (AbstractC066707j.A1B(str4) != null) {
                            return intentPutExtra.putExtra("component_helper_name", str4);
                        }
                    }
                    strA00 = ((C41654JlD) c0m42.get()).A00(str);
                    if (strA00 != null) {
                        str = strA00;
                    }
                    switch (str.hashCode()) {
                        case -1542294190:
                            if (str.equals("com.facebook.zero.settings.MobileCenterURLHandler")) {
                                c0m4 = c4uo.A06;
                                break;
                            }
                            break;
                        case 121066537:
                            if (str.equals("com.facebook.growth.attribution.AttributionUriMapper")) {
                                c0m4 = c4uo.A00;
                                break;
                            }
                            break;
                        case 139068275:
                            if (str.equals("com.facebook.account.login.annotations.LoginViaBrowserComponentHelper")) {
                                c0m4 = c4uo.A05;
                                break;
                            }
                            break;
                        case 317377758:
                            if (str.equals("com.facebook.payments.receipt.PaymentsReceiptActivity")) {
                                c0m4 = c4uo.A07;
                                break;
                            }
                            break;
                        case 621389955:
                            if (str.equals("com.facebook.silverstone.deeplink.FbSilverstoneUriHandler")) {
                                c0m4 = c4uo.A03;
                                break;
                            }
                            break;
                        case 1472071437:
                            if (str.equals("com.facebook.payments.chromecustomtabs.CustomTabMainActivity")) {
                                c0m4 = c4uo.A02;
                                break;
                            }
                            break;
                        case 2121142962:
                            if (str.equals("com.facebook.platform.PlatformCanonicalProfileIdActivity")) {
                                c0m4 = c4uo.A09;
                                break;
                            }
                            break;
                    }
                    c4t5 = (C4T5) c0m4.get();
                    if (c4t5 != null) {
                        if (c4t5.A01()) {
                            return c4t5.A00(context, intentPutExtra);
                        }
                        return null;
                    }
                    break;
                case 121066537:
                    if (str3.equals("com.facebook.growth.attribution.AttributionUriMapper")) {
                        str4 = "com.facebook.growth.attribution.AttributionUriMapper";
                        if (AbstractC066707j.A1B(str4) != null) {
                        }
                    }
                    strA00 = ((C41654JlD) c0m42.get()).A00(str);
                    if (strA00 != null) {
                    }
                    switch (str.hashCode()) {
                        case -1542294190:
                            break;
                        case 121066537:
                            break;
                        case 139068275:
                            break;
                        case 317377758:
                            break;
                        case 621389955:
                            break;
                        case 1472071437:
                            break;
                        case 2121142962:
                            break;
                    }
                    c4t5 = (C4T5) c0m4.get();
                    if (c4t5 != null) {
                    }
                    break;
                case 139068275:
                    if (str3.equals("com.facebook.account.login.annotations.LoginViaBrowserComponentHelper")) {
                        str4 = "com.facebook.account.login.annotations.LoginViaBrowserComponentHelper";
                        if (AbstractC066707j.A1B(str4) != null) {
                        }
                    }
                    strA00 = ((C41654JlD) c0m42.get()).A00(str);
                    if (strA00 != null) {
                    }
                    switch (str.hashCode()) {
                        case -1542294190:
                            break;
                        case 121066537:
                            break;
                        case 139068275:
                            break;
                        case 317377758:
                            break;
                        case 621389955:
                            break;
                        case 1472071437:
                            break;
                        case 2121142962:
                            break;
                    }
                    c4t5 = (C4T5) c0m4.get();
                    if (c4t5 != null) {
                    }
                    break;
                case 317377758:
                    if (str3.equals("com.facebook.payments.receipt.PaymentsReceiptActivity")) {
                        str4 = "com.facebook.payments.receipt.PaymentsReceiptActivityComponentHelper";
                        if (AbstractC066707j.A1B(str4) != null) {
                        }
                    }
                    strA00 = ((C41654JlD) c0m42.get()).A00(str);
                    if (strA00 != null) {
                    }
                    switch (str.hashCode()) {
                        case -1542294190:
                            break;
                        case 121066537:
                            break;
                        case 139068275:
                            break;
                        case 317377758:
                            break;
                        case 621389955:
                            break;
                        case 1472071437:
                            break;
                        case 2121142962:
                            break;
                    }
                    c4t5 = (C4T5) c0m4.get();
                    if (c4t5 != null) {
                    }
                    break;
                case 621389955:
                    if (str3.equals("com.facebook.silverstone.deeplink.FbSilverstoneUriHandler")) {
                        str4 = "com.facebook.silverstone.deeplink.FbSilverstoneUriHandler";
                        if (AbstractC066707j.A1B(str4) != null) {
                        }
                    }
                    strA00 = ((C41654JlD) c0m42.get()).A00(str);
                    if (strA00 != null) {
                    }
                    switch (str.hashCode()) {
                        case -1542294190:
                            break;
                        case 121066537:
                            break;
                        case 139068275:
                            break;
                        case 317377758:
                            break;
                        case 621389955:
                            break;
                        case 1472071437:
                            break;
                        case 2121142962:
                            break;
                    }
                    c4t5 = (C4T5) c0m4.get();
                    if (c4t5 != null) {
                    }
                    break;
                case 1472071437:
                    if (str3.equals("com.facebook.payments.chromecustomtabs.CustomTabMainActivity")) {
                        str4 = "com.facebook.payments.chromecustomtabs.CustomTabMainActivityComponentHelper";
                        if (AbstractC066707j.A1B(str4) != null) {
                        }
                    }
                    strA00 = ((C41654JlD) c0m42.get()).A00(str);
                    if (strA00 != null) {
                    }
                    switch (str.hashCode()) {
                        case -1542294190:
                            break;
                        case 121066537:
                            break;
                        case 139068275:
                            break;
                        case 317377758:
                            break;
                        case 621389955:
                            break;
                        case 1472071437:
                            break;
                        case 2121142962:
                            break;
                    }
                    c4t5 = (C4T5) c0m4.get();
                    if (c4t5 != null) {
                    }
                    break;
                case 2121142962:
                    if (str3.equals("com.facebook.platform.PlatformCanonicalProfileIdActivity")) {
                        str4 = "com.facebook.timeline.componenthelper.TimelineUriMapHelper";
                        if (AbstractC066707j.A1B(str4) != null) {
                        }
                    }
                    strA00 = ((C41654JlD) c0m42.get()).A00(str);
                    if (strA00 != null) {
                    }
                    switch (str.hashCode()) {
                        case -1542294190:
                            break;
                        case 121066537:
                            break;
                        case 139068275:
                            break;
                        case 317377758:
                            break;
                        case 621389955:
                            break;
                        case 1472071437:
                            break;
                        case 2121142962:
                            break;
                    }
                    c4t5 = (C4T5) c0m4.get();
                    if (c4t5 != null) {
                    }
                    break;
                default:
                    strA00 = ((C41654JlD) c0m42.get()).A00(str);
                    if (strA00 != null) {
                    }
                    switch (str.hashCode()) {
                        case -1542294190:
                            break;
                        case 121066537:
                            break;
                        case 139068275:
                            break;
                        case 317377758:
                            break;
                        case 621389955:
                            break;
                        case 1472071437:
                            break;
                        case 2121142962:
                            break;
                    }
                    c4t5 = (C4T5) c0m4.get();
                    if (c4t5 != null) {
                    }
                    break;
            }
        }
        return intentPutExtra;
    }

    @NeverInline
    public static final Intent A01(Context context, C4UO c4uo, Integer num, String str, String str2, char[] cArr, int i) {
        C24750yX.A0G(num, 6);
        Boolean bool = false;
        if (bool.equals(A00.A05(num, cArr, i))) {
            return null;
        }
        return A00(context, null, c4uo, str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Bundle A02(String str, String str2, Bundle bundle) {
        String str3;
        switch (str.hashCode()) {
            case -1483898950:
                str3 = "__tn__";
                if (!str.equals(str3)) {
                    return null;
                }
                if (bundle == null) {
                    bundle = new Bundle(2);
                }
                bundle.putString(str, str2);
                return bundle;
            case -983972142:
                str3 = "pn_ref";
                if (!str.equals(str3)) {
                }
                if (bundle == null) {
                }
                bundle.putString(str, str2);
                return bundle;
            case 2931858:
                if (!str.equals("_ft_")) {
                    return null;
                }
                if (bundle == null) {
                }
                bundle.putString(str, str2);
                return bundle;
            case 3151469:
                str3 = "fref";
                if (!str.equals(str3)) {
                }
                if (bundle == null) {
                }
                bundle.putString(str, str2);
                return bundle;
            default:
                return null;
        }
    }

    public static final Boolean A03(String str) {
        if (str == null) {
            return null;
        }
        boolean z = true;
        if (!str.equalsIgnoreCase("true") && !str.equals(ConstantsKt.CAMERA_ID_BACK)) {
            if (!str.equalsIgnoreCase("false") && !str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                return null;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Long A04(String str) {
        Long lValueOf = null;
        if (str == null) {
            return null;
        }
        try {
            lValueOf = Long.valueOf(Long.parseLong(str));
            return lValueOf;
        } catch (NumberFormatException e) {
            AbstractC19000nL.A04("UriMapHelper", "Failed to parse template string to number", e);
            return lValueOf;
        }
    }

    private final Object A05(Integer num, char[] cArr, int i) {
        String strSubstring;
        int i2 = i + 1;
        int length = cArr.length;
        if (i2 < length && cArr[i] == '/' && cArr[i2] == '?') {
            i2 = i + 2;
        } else if (i >= length || cArr[i] != '?') {
            i2 = -1;
        }
        int length2 = 0;
        if (i2 >= 0) {
            int i3 = length - i2;
            String strA0J = AbstractC76803hP.A0J(cArr, i2, i3);
            Bundle bundle = null;
            boolean z = false;
            while (length2 < i3) {
                int iA04 = AbstractC18130li.A04(strA0J, '=', length2);
                if (iA04 >= 0) {
                    String strSubstring2 = strA0J.substring(length2, iA04);
                    C24750yX.A0C(strSubstring2);
                    int iA042 = AbstractC18130li.A04(strA0J, '&', iA04);
                    int i4 = iA04 + 1;
                    if (iA042 > 0) {
                        strSubstring = strA0J.substring(i4, iA042);
                        C24750yX.A0C(strSubstring);
                        length2 = iA042 + 1;
                    } else {
                        strSubstring = strA0J.substring(i4);
                        C24750yX.A0C(strSubstring);
                        length2 = strA0J.length();
                    }
                    Bundle bundleA02 = A02(strSubstring2, strSubstring, bundle);
                    if (bundleA02 != null) {
                        bundle = bundleA02;
                    } else {
                        z = true;
                    }
                }
            }
            if (!z || num.intValue() == 2) {
                return bundle;
            }
            return false;
        }
        return false;
    }

    public static final void A06(Integer num, char[] cArr, int i, int i2) {
        C24750yX.A0G(num, 7);
        Boolean bool = false;
        if (bool.equals(A00.A05(num, cArr, i2))) {
            return;
        }
        C18960nH.A0P("UriMapHelper", "ComponentMap.getNameForType(%d) returned null", AnonymousClass001.A1Z(i));
    }

    @NeverInline
    public static final boolean A07(Integer num, int i, int i2, int i3, boolean z) {
        C24750yX.A0G(num, 4);
        if ((i2 | i) != i) {
            return false;
        }
        if (num.intValue() != 2) {
            return (i3 & i) == i && !z;
        }
        return true;
    }

    public static final boolean A08(String str, char[] cArr, int i) {
        int length = cArr.length;
        int length2 = str.length();
        if (length <= i) {
            return false;
        }
        int i2 = 0;
        while (i < length && i2 < length2) {
            if (cArr[i] != str.charAt(i2)) {
                return false;
            }
            i++;
            i2++;
        }
        return length2 <= i2;
    }

    public static final int[] A09(Bundle bundle, String str, char[] cArr, int i) {
        int length = cArr.length;
        for (int i2 = i; length > i2; i2++) {
            char c = cArr[i2];
            if (c == '/' || c == '?') {
                if (i2 == -1) {
                    return null;
                }
                bundle.putString(str, AbstractC76803hP.A0J(cArr, i, i2 - i));
                return new int[]{i2, 3};
            }
        }
        bundle.putString(str, AbstractC76803hP.A0J(cArr, i, i2 - i));
        return new int[]{i2, 3};
    }
}
