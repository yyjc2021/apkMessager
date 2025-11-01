package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public final class O1V implements InterfaceC50543OXt {
    public static final Set A04;
    public Bundle A00;
    public LLs A01;
    public C45044LLm A02;
    public C48643NDz A03;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add("CONNECT_FROM_CHECKOUT_PIN_VERIFICATION");
        hashSetA0x.add("CONNECT_FROM_CHECKOUT_CVV_VERIFICATION");
        hashSetA0x.add("CONNECT_FROM_CHECKOUT_PAYPAL_VERIFICATION");
        hashSetA0x.add("CONNECT_FROM_HUB_PIN_VERIFICATION");
        hashSetA0x.add("CONNECT_FROM_HUB_CVV_VERIFICATION");
        hashSetA0x.add("CONNECT_FROM_HUB_PAYPAL_VERIFICATION");
        A04 = Collections.unmodifiableSet(hashSetA0x);
    }

    public static void A00(O1V o1v, MPZ mpz) {
        Bundle bundle;
        String str;
        String str2;
        String str3 = mpz.A00;
        if ("ACTIVE".equalsIgnoreCase(str3) || "DISABLED".equalsIgnoreCase(str3)) {
            bundle = o1v.A00;
            AbstractC48731NOc.A04("VERIFY_PIN", bundle);
            str = "verify_pin_display";
        } else if ("LOCKED".equalsIgnoreCase(str3)) {
            Bundle bundle2 = o1v.A00;
            String strA01 = AbstractC48731NOc.A01(bundle2, 1);
            if (!"VERIFY_PIN_TO_PAY".equalsIgnoreCase(strA01)) {
                str2 = ("VERIFY_PIN_TO_DISABLE_BIO_HUB".equalsIgnoreCase(strA01) || "VERIFY_PIN_TO_DISABLE_PIN_HUB".equalsIgnoreCase(strA01) || "VERIFY_PIN_TO_ENABLE_BIO_HUB".equalsIgnoreCase(strA01) || "VERIFY_PIN_TO_ENABLE_PIN_HUB".equalsIgnoreCase(strA01)) ? "LOCKED_PIN_RECOVER_WITH_PASSWORD_HUB" : "LOCKED_PIN_RECOVER_WITH_PASSWORD_TO_PAY";
                bundle = o1v.A00;
                bundle.putBoolean("AUTH_FLOW_UTIL_PIN_LOCKED", true);
                AbstractC48731NOc.A04("RECOVER_PIN", bundle);
                str = "forget_pin_display";
            }
            AbstractC48731NOc.A03(str2, bundle2);
            bundle = o1v.A00;
            bundle.putBoolean("AUTH_FLOW_UTIL_PIN_LOCKED", true);
            AbstractC48731NOc.A04("RECOVER_PIN", bundle);
            str = "forget_pin_display";
        } else {
            if (!"DELETED".equalsIgnoreCase(str3)) {
                throw AnonymousClass001.A0T("Should not be called");
            }
            bundle = o1v.A00;
            AbstractC48731NOc.A04("CREATE_PIN", bundle);
            String[] strArr = {"CREATE_AUTH_TICKET_BASED_FACTOR"};
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String[] stringArray = bundle.getStringArray("PTT_UTIL_CAP_NAMES");
            if (stringArray != null) {
                Collections.addAll(hashSetA0x, stringArray);
            }
            Collections.addAll(hashSetA0x, strArr);
            bundle.putStringArray("PTT_UTIL_CAP_NAMES", AbstractC44811L6q.A1b(hashSetA0x, 0));
            bundle.putBoolean("AUTH_FLOW_UTIL_ASKED_FOR_BIO_SETUP", C18N.A1X(NOo.A00(), 36310512529375638L));
            str = "create_pin_display";
        }
        bundle.putString("FBPAY_AUTH_STEP_SCREEN_DISPLAY_LOG", str);
        ND8.A00(o1v.A02.A00, new C82663sU("AUTH_EDIT_TEXT_SCREEN", new Bundle(o1v.A00)));
    }

    @Override // p000X.InterfaceC50543OXt
    public C48643NDz Avb() {
        return this.A03;
    }

    @Override // p000X.InterfaceC50543OXt
    public void C6M(Bundle bundle, C48643NDz c48643NDz) {
        String str;
        String str2;
        String str3;
        Object okg;
        MutableLiveData mutableLiveData;
        String str4;
        Bundle bundle2 = this.A00;
        if (!TextUtils.isEmpty(AbstractC48731NOc.A01(bundle2, 2))) {
            Bundle bundle3 = this.A00;
            String strA02 = AbstractC48731NOc.A02(bundle3, 2);
            str = "AUTH_EDIT_TEXT_SCREEN";
            if ("RECOVER_PIN".equalsIgnoreCase(strA02)) {
                AbstractC44814L6t.A14(bundle3, "AUTH_FLOW_UTIL_AUTH_STEP", "CREATE_PIN", 2);
                C06D.A02(bundle);
                bundle3.putString("AUTH_FLOW_UTIL_PASSWORD_ENTERED", AbstractC44810L6p.A0h(bundle, "AUTH_FLOW_UTIL_PASSWORD_ENTERED"));
                str4 = "reset_pin_screen_display";
            } else if ("CREATE_PIN".equalsIgnoreCase(strA02)) {
                C06D.A02(bundle);
                String strA0h = AbstractC44810L6p.A0h(bundle, "AUTH_FLOW_UTIL_PIN_ENTERED");
                C06D.A02(strA0h);
                bundle3.putString("AUTH_FLOW_UTIL_PIN_ENTERED", strA0h);
                AbstractC44814L6t.A14(bundle3, "AUTH_FLOW_UTIL_AUTH_STEP", "CONFIRM_PIN", 2);
                str4 = "reset_pin_confirm_display";
            } else {
                if (!"CONFIRM_PIN".equalsIgnoreCase(strA02)) {
                    return;
                }
                C06D.A02(c48643NDz);
                mutableLiveData = this.A02.A02;
                okg = new C82663sU(c48643NDz, null);
            }
            bundle3.putString("FBPAY_AUTH_STEP_SCREEN_DISPLAY_LOG", str4);
            ND8.A00(this.A02.A00, new C82663sU(str, new Bundle(this.A00)));
            return;
        }
        String strA022 = AbstractC48731NOc.A02(bundle2, 1);
        C06D.A02(strA022);
        str = "AUTH_EDIT_TEXT_SCREEN";
        if (strA022.equalsIgnoreCase("CREATE_PIN")) {
            C06D.A02(bundle);
            String strA0h2 = AbstractC44810L6p.A0h(bundle, "AUTH_FLOW_UTIL_PIN_ENTERED");
            C06D.A02(strA0h2);
            bundle2.putString("AUTH_FLOW_UTIL_PIN_ENTERED", strA0h2);
            AbstractC48731NOc.A04("CONFIRM_PIN", bundle2);
            str2 = "confirm_pin_display";
        } else {
            if (strA022.equalsIgnoreCase("CONFIRM_PIN") || "CONFIRM_PIN".equalsIgnoreCase(AbstractC48731NOc.A02(bundle2, 2))) {
                C06D.A02(c48643NDz);
                if (C18N.A1X(NOo.A00(), 36310512529375638L) && bundle2 != null && bundle2.getBoolean("AUTH_FLOW_UTIL_ASKED_FOR_BIO_SETUP", false)) {
                    LLs lLs = this.A01;
                    NPO.A04(lLs.A03, new C48897Nct(c48643NDz, this, 7));
                    lLs.A01(bundle2, c48643NDz, "SETUP_PIN_TO_CREATE_BIO_HUB", AbstractC44810L6p.A0h(bundle2, "PAYMENT_TYPE"));
                    return;
                }
            } else {
                str2 = "reset_pin_screen_display";
                if (strA022.equalsIgnoreCase("VERIFY_PIN")) {
                    if (c48643NDz == null) {
                        str2 = "forget_pin_display";
                        if (bundle == null) {
                            return;
                        }
                        if (bundle.getBoolean("AUTH_FLOW_UTIL_PIN_LOCKED")) {
                            if (!A04.contains(AbstractC48731NOc.A01(this.A00, 1))) {
                                bundle2.putBoolean("AUTH_FLOW_UTIL_PIN_LOCKED", true);
                                str3 = "PIN_LOCKED";
                            } else {
                                C45044LLm c45044LLm = this.A02;
                                okg = new OKG();
                                mutableLiveData = c45044LLm.A01;
                            }
                        } else {
                            if (!bundle.getBoolean("AUTH_FLOW_UTIL_PIN_FORGOT")) {
                                return;
                            }
                            bundle2.putBoolean("AUTH_FLOW_UTIL_PIN_FORGOT", true);
                            str3 = "FORGOT_PIN";
                        }
                        bundle2.putString(AbstractC10760Rg.A0h("AUTH_FLOW_UTIL_AUTH_FLOW", "#", 2), str3);
                        bundle2.putString(AbstractC10760Rg.A0h("AUTH_FLOW_UTIL_AUTH_STEP", "#", 2), "RECOVER_PIN");
                    } else if ("CHANGE_PIN_USING_OLD_PIN".equalsIgnoreCase(AbstractC48731NOc.A01(bundle2, 1))) {
                        this.A03 = c48643NDz;
                        String[] strArr = {c48643NDz.A03};
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        String[] stringArray = bundle2.getStringArray("PTT_UTIL_AUTH_AT_ALIASES");
                        if (stringArray != null) {
                            Collections.addAll(hashSetA0x, stringArray);
                        }
                        Collections.addAll(hashSetA0x, strArr);
                        bundle2.putStringArray("PTT_UTIL_AUTH_AT_ALIASES", AbstractC44811L6q.A1b(hashSetA0x, 0));
                        AbstractC48731NOc.A04("CREATE_PIN", bundle2);
                        bundle2.putString("FBPAY_AUTH_STEP_SCREEN_DISPLAY_LOG", "reset_pin_screen_display");
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        String[] stringArray2 = bundle2.getStringArray("PTT_UTIL_CAP_NAMES");
                        if (stringArray2 != null) {
                            Collections.addAll(arrayListA0t, stringArray2);
                        }
                        arrayListA0t.remove("RESET_FBPAY_PIN");
                        bundle2.putStringArray("PTT_UTIL_CAP_NAMES", C18O.A1b(arrayListA0t, 0));
                        String[] strArr2 = {"CREATE_FBPAY_PIN"};
                        HashSet hashSetA0x2 = AnonymousClass001.A0x();
                        String[] stringArray3 = bundle2.getStringArray("PTT_UTIL_CAP_NAMES");
                        if (stringArray3 != null) {
                            Collections.addAll(hashSetA0x2, stringArray3);
                        }
                        Collections.addAll(hashSetA0x2, strArr2);
                        bundle2.putStringArray("PTT_UTIL_CAP_NAMES", AbstractC44811L6q.A1b(hashSetA0x2, 0));
                        ND8.A00(this.A02.A00, new C82663sU(str, new Bundle(this.A00)));
                        return;
                    }
                } else {
                    if (!strA022.equalsIgnoreCase("RECOVER_PIN")) {
                        return;
                    }
                    AbstractC48731NOc.A04("CREATE_PIN", bundle2);
                    C06D.A02(bundle);
                    bundle2.putString("AUTH_FLOW_UTIL_PASSWORD_ENTERED", AbstractC44810L6p.A0h(bundle, "AUTH_FLOW_UTIL_PASSWORD_ENTERED"));
                }
            }
            mutableLiveData = this.A02.A02;
            okg = new C82663sU(c48643NDz, null);
        }
        bundle2.putString("FBPAY_AUTH_STEP_SCREEN_DISPLAY_LOG", str2);
        ND8.A00(this.A02.A00, new C82663sU(str, new Bundle(this.A00)));
        return;
        ND8.A00(mutableLiveData, okg);
    }

    @Override // p000X.InterfaceC50543OXt
    public void C6N(Throwable th) {
        throw AnonymousClass001.A0T(AnonymousClass000.A00(101));
    }
}
