package p000X;

/* renamed from: X.Jbv */
/* loaded from: classes8.dex */
public final class C41086Jbv {
    public static void A00(Integer num, Integer num2, boolean z) {
        String str;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "android_ls_login_nux_filtering");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("loginNuxName", num.intValue() != 0 ? "BG_RES_NUX" : "LS_RES_NUX");
            switch (num2.intValue()) {
                case 0:
                    str = "SERVER_CHECK";
                    break;
                case 1:
                    str = "FIRST_TIME_SEEN_CHECK";
                    break;
                case 2:
                    str = "DEVICE_ID_CHECK";
                    break;
                case 3:
                    str = "OS_SETTINGS_CHECK";
                    break;
                case 4:
                    str = "OS_OR_DEVICE_ELIGIBILITY_CHECK";
                    break;
                case 5:
                    str = "UNIFIED_CONSENT_FLOW_CHECK";
                    break;
                case 6:
                    str = "UNIFIED_CONSENT_TEMP_LS_CHECK";
                    break;
                default:
                    str = "ALL_CHECKS";
                    break;
            }
            c62112rgA0A.A7f("loginNuxFilteringStep", str);
            c62112rgA0A.A5N("passesStep", Boolean.valueOf(z));
            c62112rgA0A.Beo();
        }
    }
}
