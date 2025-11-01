package p000X;

import android.os.Bundle;

/* renamed from: X.NOc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48731NOc {
    public static String A00(Bundle bundle) {
        C06D.A02(bundle);
        return AbstractC44810L6p.A0h(bundle, "AUTH_METHOD_TYPE");
    }

    public static String A01(Bundle bundle, int i) {
        return bundle.getString(AbstractC10760Rg.A0h("AUTH_FLOW_UTIL_AUTH_FLOW", "#", i));
    }

    public static String A02(Bundle bundle, int i) {
        return bundle.getString(AbstractC10760Rg.A0h("AUTH_FLOW_UTIL_AUTH_STEP", "#", i));
    }

    public static void A03(String str, Bundle bundle) {
        AbstractC44814L6t.A14(bundle, "AUTH_FLOW_UTIL_AUTH_FLOW", str, 1);
    }

    public static void A04(String str, Bundle bundle) {
        AbstractC44814L6t.A14(bundle, "AUTH_FLOW_UTIL_AUTH_STEP", str, 1);
    }

    public static boolean A05(String str, Bundle bundle) {
        return str.equalsIgnoreCase(A00(bundle));
    }
}
