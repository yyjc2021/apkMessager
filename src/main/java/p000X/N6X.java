package p000X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class N6X {
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
    
        if ("RECOVER_PIN".equalsIgnoreCase(p000X.AbstractC48731NOc.A02(r6, 1)) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
    
        if (p000X.AbstractC48731NOc.A05("FB_ACCESS_TOKEN", r6) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0095, code lost:
    
        throw p000X.AnonymousClass001.A0L("Not supported operation");
     */
    /* JADX WARN: Removed duplicated region for block: B:5:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(Bundle bundle) {
        boolean z;
        if (bundle != null) {
            z = AbstractC48731NOc.A05("PIN", bundle);
        }
        if (!z && (bundle == null || !AbstractC48731NOc.A05("BIO_OR_PIN", bundle))) {
            if (!AbstractC48731NOc.A05("CSC", bundle)) {
                if (!AbstractC48731NOc.A05("PAYPAL_ACCESS_TOKEN", bundle)) {
                    if (!AbstractC48731NOc.A05("IG_ACCESS_TOKEN", bundle)) {
                    }
                }
            }
            return "VERIFY_FACTOR";
        }
        String strA02 = AbstractC48731NOc.A02(bundle, 2);
        String strA022 = AbstractC48731NOc.A02(bundle, 1);
        if (!"CONFIRM_PIN".equalsIgnoreCase(strA02) && !"CONFIRM_PIN".equalsIgnoreCase(strA022)) {
            if (!"VERIFY_PIN".equalsIgnoreCase(AbstractC48731NOc.A02(bundle, 1))) {
            }
            return "VERIFY_FACTOR";
        }
        if (!"CHANGE_PIN_USING_OLD_PIN".equalsIgnoreCase(AbstractC48731NOc.A01(bundle, 1))) {
            return "CREATE_FBPAY_PIN";
        }
        if (bundle != null && (bundle.getBoolean("AUTH_FLOW_UTIL_PIN_LOCKED") || bundle.getBoolean("AUTH_FLOW_UTIL_PIN_FORGOT"))) {
            return "CREATE_FBPAY_PIN";
        }
        return "RESET_FBPAY_PIN";
    }

    public static List A01(Bundle bundle) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String[] stringArray = bundle.getStringArray("PTT_UTIL_CAP_NAMES");
        if (stringArray != null) {
            Collections.addAll(arrayListA0t, stringArray);
        }
        return Collections.unmodifiableList(arrayListA0t);
    }
}
