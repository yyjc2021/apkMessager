package p000X;

import android.content.Context;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.inject.FbInjector;

/* renamed from: X.51Y */
/* loaded from: classes4.dex */
public final class C51Y {
    public C53673QWf A00;
    public final Context A01;
    public final C56952gp A02;
    public final L77 A04;
    public final C0M4 A06;
    public final C0M4 A05 = new C271918d(115421);
    public final C0M4 A03 = new C271818c(16661);

    public C51Y() {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A02 = (C56952gp) C272118f.A01(131193);
        this.A04 = (L77) C272118f.A01(65777);
        this.A06 = new C0M4() { // from class: X.51Z
            @Override // p000X.C0M4, p000X.InterfaceC12750aj
            public /* bridge */ /* synthetic */ Object get() {
                return SubscriptionManager.from(this.A00.A01);
            }
        };
    }

    public static SubscriptionInfo A00(C51Y c51y, int i) {
        SubscriptionManager subscriptionManager;
        if (!c51y.A04.A08("android.permission.READ_PHONE_STATE") || (subscriptionManager = (SubscriptionManager) c51y.A06.get()) == null) {
            return null;
        }
        return subscriptionManager.getActiveSubscriptionInfoForSimSlotIndex(i);
    }

    public static C53673QWf A01(C51Y c51y) {
        C53673QWf c53673QWf = c51y.A00;
        if (c53673QWf != null) {
            return c53673QWf;
        }
        C53673QWf c53673QWf2 = (C53673QWf) AbstractC272018e.A07(c51y.A01, 132729);
        c51y.A00 = c53673QWf2;
        return c53673QWf2;
    }

    private Integer A02(int i) {
        SubscriptionInfo subscriptionInfoA00 = A00(this, i);
        if (subscriptionInfoA00 != null) {
            return Integer.valueOf(subscriptionInfoA00.getCarrierId());
        }
        return null;
    }

    public static void A03(C51Y c51y) {
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(c51y.A01, 65552));
    }

    public Boolean A04() {
        C56952gp c56952gp;
        AbstractC93744aC.A17(this.A01);
        L77 l77 = this.A04;
        if ((l77.A08("android.permission.READ_PHONE_STATE") || l77.A08("android.permission.ACCESS_NETWORK_STATE")) && (c56952gp = this.A02) != null) {
            return Boolean.valueOf(c56952gp.A0E());
        }
        return null;
    }

    public Integer A05() {
        C56952gp c56952gp = this.A02;
        if (c56952gp != null) {
            return Integer.valueOf(c56952gp.A06());
        }
        return null;
    }

    public Integer A06(int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC93744aC.A17(this.A01);
            Integer numA02 = A02(i);
            if (numA02 != null && -1 != numA02.intValue()) {
                return numA02;
            }
        }
        C56952gp c56952gp = this.A02;
        if (c56952gp != null) {
            return Integer.valueOf(c56952gp.A00.getSimCarrierId());
        }
        return null;
    }

    public String A07(int i) {
        String number = null;
        Context context = this.A01;
        if ("com.facebook.workchat".equalsIgnoreCase(context.getPackageName())) {
            C18960nH.A0G("FbTelephonyManager", "Workchat number access");
        } else if (this.A04.A08("android.permission.READ_PHONE_STATE")) {
            if (AbstractC156487Vi.A00()) {
                try {
                    throw AbstractC93744aC.A0i();
                } catch (IllegalAccessError | RuntimeException e) {
                    C18960nH.A0H("FbTelephonyManager", "Error attempting to get phone number from MediaTek API.", e);
                }
            }
            SubscriptionInfo subscriptionInfoA00 = A00(this, i);
            number = subscriptionInfoA00 != null ? subscriptionInfoA00.getNumber() : null;
            if (AbstractC29281Ij.A0A(number)) {
                C56952gp c56952gp = this.A02;
                if (c56952gp == null || i != 0 || !MaV.A00(context)) {
                    return C53673QWf.A01(A01(this), "getLine1Number", i);
                }
                try {
                    return c56952gp.A00.getLine1Number();
                } catch (SecurityException unused) {
                    return null;
                }
            }
        }
        return number;
    }

    public String A08(int i) {
        String iccId = null;
        Context context = this.A01;
        if ("com.facebook.workchat".equalsIgnoreCase(context.getPackageName())) {
            C18960nH.A0G("FbTelephonyManager", "Workchat Sim serial number access");
        } else {
            AbstractC93744aC.A17(context);
            if (this.A04.A08("android.permission.READ_PHONE_STATE")) {
                if (AbstractC156487Vi.A00()) {
                    try {
                        throw AbstractC93744aC.A0i();
                    } catch (IllegalAccessError | RuntimeException e) {
                        C18960nH.A0H("FbTelephonyManager", "Error attempting to get SIM card serial number from MediaTek API.", e);
                    }
                }
                SubscriptionInfo subscriptionInfoA00 = A00(this, i);
                iccId = subscriptionInfoA00 != null ? subscriptionInfoA00.getIccId() : null;
                if (AbstractC29281Ij.A0A(iccId)) {
                    C56952gp c56952gp = this.A02;
                    if (c56952gp == null || i != 0) {
                        return C53673QWf.A01(A01(this), "getIccSerialNumber", i);
                    }
                    try {
                        return c56952gp.A00.getSimSerialNumber();
                    } catch (SecurityException unused) {
                        return null;
                    }
                }
            }
        }
        return iccId;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A09(int i, String str) {
        Context context = this.A01;
        if ("com.facebook.workchat".equalsIgnoreCase(context.getPackageName())) {
            C18960nH.A0G("FbTelephonyManager", "Workchat number access");
        } else {
            AbstractC93744aC.A17(context);
            String strA07 = A07(i);
            if (strA07 != null) {
                StringLocaleUtil.A00("enable_sim_api_consent_flow_v3 = %s", AnonymousClass001.A0K());
                if (!str.equals("OMNI_PURPOSE")) {
                    boolean z = ((C48656NEv) this.A05.get()).A00(strA07, str);
                    StringLocaleUtil.A00("isConsented = %s", AbstractC93744aC.A1a(z));
                    ((C35261ff) this.A03.get()).A00(StringLocaleUtil.A00("%s.%s", z ? "tnc_sim_api_enforcement_v3.return_number" : "tnc_sim_api_enforcement_v3.filter_number", str));
                    if (z) {
                        return strA07;
                    }
                }
            }
        }
        return null;
    }
}
