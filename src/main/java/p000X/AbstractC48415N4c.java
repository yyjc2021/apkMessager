package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.N4c, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48415N4c {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "control";
            case 1:
                return "never_suppress_email_only";
            case 2:
                return "never_suppress_form_containing_password_field";
            default:
                return "never_suppress_email_only_and_show_meta_sk";
        }
    }

    public static boolean A01(C99424kh c99424kh) {
        String strBGD = ((MobileConfigUnsafeContext) c99424kh.A00).BGD(36874677958803879L);
        C24750yX.A0F(strBGD);
        return C24750yX.areEqual(strBGD, A00(C0RG.A0N));
    }
}
