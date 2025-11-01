package com.facebook.analytics.analyticsmodule;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyManager;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.dextricks.Constants;
import com.facebook.inject.FbInjector;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import p000X.AbstractC10760Rg;
import p000X.AbstractC112905Ra;
import p000X.AbstractC156487Vi;
import p000X.AbstractC19000nL;
import p000X.AbstractC22351AkC;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C063805w;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C1BN;
import p000X.C1D3;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C27801Bb;
import p000X.C28231Dh;
import p000X.C2L6;
import p000X.C2R7;
import p000X.C38941mF;
import p000X.C51Y;
import p000X.C53673QWf;
import p000X.C56952gp;
import p000X.C77173i9;
import p000X.ECE;
import p000X.InterfaceC90234Iy;

/* loaded from: classes4.dex */
public final class DeviceInfoHelper {
    public final TelephonyManager A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final Context A03;
    public final Context A04;
    public final C1D3 A05;
    public final Boolean A06;

    public DeviceInfoHelper() {
        Context contextA00 = FbInjector.A00();
        this.A04 = contextA00;
        Context contextA002 = FbInjector.A00();
        this.A03 = contextA002;
        this.A00 = (TelephonyManager) C28231Dh.A01(contextA002, 131203);
        this.A05 = (C1D3) C272118f.A01(16469);
        this.A06 = (Boolean) C28231Dh.A01(contextA00, 49502);
        this.A01 = C271818c.A00(49585);
        this.A02 = new C27801Bb(contextA00, 49242);
    }

    public static C51Y A00(C0M4 c0m4, C2L6 c2l6, String str, String str2) {
        c2l6.A0r(str, str2);
        return (C51Y) c0m4.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:315:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2R7 A01(String str, long j) throws PackageManager.NameNotFoundException {
        Object obj;
        String strA01;
        String line1Number;
        String strA012;
        String string;
        String str2;
        C2R7 c2r7 = new C2R7(AnonymousClass000.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS));
        c2r7.A01 = j;
        C38941mF c38941mF = C38941mF.A00;
        C77173i9 c77173i9 = new C77173i9(c38941mF);
        int i = 0;
        do {
            String strA00 = ECE.A00(3);
            C0M4 c0m4 = this.A02;
            C51Y c51y = (C51Y) c0m4.get();
            if (AbstractC156487Vi.A00()) {
                try {
                    throw AbstractC93744aC.A0i();
                } catch (IllegalAccessError | RuntimeException e) {
                    C18960nH.A0H("FbTelephonyManager", "Error attempting to get SIM card state from MediaTek API.", e);
                }
            }
            AbstractC93744aC.A17(c51y.A01);
            int simState = 0;
            if (C51Y.A00(c51y, i) == null) {
                C56952gp c56952gp = c51y.A02;
                if (c56952gp != null && i == 0) {
                    simState = c56952gp.A00.getSimState();
                } else if (C51Y.A01(c51y).A02) {
                }
                if (simState != -1) {
                }
            } else if (simState != -1) {
                C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                c2l6A0w.A0n("index", i);
                C51Y c51yA00 = A00(c0m4, c2l6A0w, "state", simState != 1 ? simState != 2 ? simState != 3 ? simState != 4 ? simState != 5 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "READY" : "NETWORK_LOCKED" : "PUK_REQUIRED" : "PIN_REQUIRED" : "ABSENT");
                if (AbstractC156487Vi.A00()) {
                    try {
                        throw AbstractC93744aC.A0i();
                    } catch (IllegalAccessError | RuntimeException e2) {
                        C18960nH.A0H("FbTelephonyManager", "Error attempting to get network operator name from MediaTek API.", e2);
                    }
                }
                C51Y.A03(c51yA00);
                SubscriptionInfo subscriptionInfoA00 = C51Y.A00(c51yA00, i);
                String string2 = (subscriptionInfoA00 == null || subscriptionInfoA00.getCarrierName() == null) ? null : subscriptionInfoA00.getCarrierName().toString();
                if (AbstractC29281Ij.A0A(string2)) {
                    C56952gp c56952gp2 = c51yA00.A02;
                    string2 = (c56952gp2 == null || i != 0) ? null : c56952gp2.A00.getNetworkOperatorName();
                }
                C51Y c51yA002 = A00(c0m4, c2l6A0w, "carrier", string2);
                C51Y.A03(c51yA002);
                SubscriptionInfo subscriptionInfoA002 = C51Y.A00(c51yA002, i);
                String string3 = (subscriptionInfoA002 == null || subscriptionInfoA002.getCarrierName() == null) ? null : subscriptionInfoA002.getCarrierName().toString();
                if (AbstractC29281Ij.A0A(string3)) {
                    string3 = null;
                }
                C51Y c51yA003 = A00(c0m4, c2l6A0w, "sim_carrier_name", string3);
                C51Y.A03(c51yA003);
                SubscriptionInfo subscriptionInfoA003 = C51Y.A00(c51yA003, i);
                String string4 = (subscriptionInfoA003 == null || subscriptionInfoA003.getDisplayName() == null) ? null : subscriptionInfoA003.getDisplayName().toString();
                if (AbstractC29281Ij.A0A(string4)) {
                    string4 = null;
                }
                C51Y c51yA004 = A00(c0m4, c2l6A0w, "sim_display_name", string4);
                if (AbstractC156487Vi.A00()) {
                    try {
                        throw AbstractC93744aC.A0i();
                    } catch (IllegalAccessError | RuntimeException e3) {
                        C18960nH.A0H("FbTelephonyManager", "Error attempting to get network country iso from MediaTek API.", e3);
                    }
                }
                C56952gp c56952gp3 = c51yA004.A02;
                Integer numA06 = A00(c0m4, c2l6A0w, "carrier_country_iso", (c56952gp3 == null || i != 0) ? null : c56952gp3.A00.getNetworkCountryIso()).A06(i);
                if (numA06 != null) {
                    c2l6A0w.A0j(numA06, "sim_carrier_id");
                }
                C56952gp c56952gp4 = ((C51Y) c0m4.get()).A02;
                if (c56952gp4 != null) {
                    TelephonyManager telephonyManager = c56952gp4.A00;
                    if (telephonyManager.getSimCarrierIdName() != null && (string = telephonyManager.getSimCarrierIdName().toString()) != null) {
                        c2l6A0w.A0r("sim_carrier_id_name", string);
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    Integer numA05 = ((C51Y) c0m4.get()).A05();
                    if (numA05 != null) {
                        c2l6A0w.A0j(numA05, "sim_specific_carrier_id");
                    }
                    Boolean boolA04 = ((C51Y) c0m4.get()).A04();
                    if (boolA04 != null) {
                        c2l6A0w.A0p("is_data_roaming_enabled", boolA04);
                    }
                }
                C51Y c51y2 = (C51Y) c0m4.get();
                if (AbstractC156487Vi.A00()) {
                    try {
                        throw AbstractC93744aC.A0i();
                    } catch (IllegalAccessError | RuntimeException e4) {
                        C18960nH.A0H("FbTelephonyManager", "Error attempting to get network type from MediaTek API.", e4);
                    }
                }
                C56952gp c56952gp5 = c51y2.A02;
                C51Y c51yA005 = A00(c0m4, c2l6A0w, TraceFieldType.NetworkType, AbstractC112905Ra.A00((c56952gp5 == null || i != 0) ? -1 : c56952gp5.A05()));
                if (AbstractC156487Vi.A00()) {
                    try {
                        throw AbstractC93744aC.A0i();
                    } catch (IllegalAccessError | RuntimeException e5) {
                        C18960nH.A0H("FbTelephonyManager", "Error attempting to get phone type from MediaTek API.", e5);
                    }
                }
                C56952gp c56952gp6 = c51yA005.A02;
                int phoneType = -1;
                if (c56952gp6 != null && i == 0) {
                    try {
                        phoneType = c56952gp6.A00.getPhoneType();
                    } catch (Resources.NotFoundException e6) {
                        AbstractC19000nL.A04("FbTelephonyManager", "Failed to get phone type from SafeTelephonyManager", e6);
                    }
                }
                C51Y c51yA006 = A00(c0m4, c2l6A0w, "phone_type", phoneType != 0 ? phoneType != 1 ? phoneType != 2 ? phoneType != 3 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "SIP" : "CDMA" : "GSM" : "NONE");
                if (AbstractC156487Vi.A00()) {
                    try {
                        throw AbstractC93744aC.A0i();
                    } catch (IllegalAccessError | RuntimeException e7) {
                        C18960nH.A0H("FbTelephonyManager", "Error attempting to get sim country iso from MediaTek API.", e7);
                    }
                }
                C51Y.A03(c51yA006);
                SubscriptionInfo subscriptionInfoA004 = C51Y.A00(c51yA006, i);
                String countryIso = subscriptionInfoA004 != null ? subscriptionInfoA004.getCountryIso() : null;
                if (AbstractC29281Ij.A0A(countryIso)) {
                    C56952gp c56952gp7 = c51yA006.A02;
                    countryIso = (c56952gp7 == null || i != 0) ? null : c56952gp7.A00.getSimCountryIso();
                }
                c2l6A0w.A0r("country_iso", countryIso);
                if (simState == 5) {
                    C51Y c51y3 = (C51Y) c0m4.get();
                    if (AbstractC156487Vi.A00()) {
                        try {
                            throw AbstractC93744aC.A0i();
                        } catch (IllegalAccessError | RuntimeException e8) {
                            C18960nH.A0H("FbTelephonyManager", "Error attempting to get sim operator from MediaTek API.", e8);
                        }
                    }
                    C51Y.A03(c51y3);
                    SubscriptionInfo subscriptionInfoA005 = C51Y.A00(c51y3, i);
                    String strA0Z = subscriptionInfoA005 != null ? AbstractC10760Rg.A0Z(String.valueOf(subscriptionInfoA005.getMcc()), String.valueOf(subscriptionInfoA005.getMnc())) : null;
                    if (AbstractC29281Ij.A0A(strA0Z)) {
                        C56952gp c56952gp8 = c51y3.A02;
                        strA0Z = (c56952gp8 == null || i != 0) ? null : c56952gp8.A00.getSimOperator();
                    }
                    c2l6A0w.A0r("operator", strA0Z);
                    c2l6A0w.A0r("sim_operator_name", this.A00.getSimOperatorName());
                }
                if (!AbstractC29281Ij.A0D(str)) {
                    try {
                        c2l6A0w.A0r(strA00, ((C51Y) c0m4.get()).A09(i, "OMNI_PURPOSE"));
                    } catch (SecurityException e9) {
                        C18960nH.A0H("DeviceInfoHelper", "Error attempting to get phone number from telephony manager.", e9);
                        c2l6A0w.A0r(strA00, AnonymousClass000.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1));
                    }
                    try {
                        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
                        C51Y c51y4 = (C51Y) c0m4.get();
                        String str3 = null;
                        Context context = c51y4.A01;
                        if ("com.facebook.workchat".equalsIgnoreCase(context.getPackageName())) {
                            C18960nH.A0G("FbTelephonyManager", "Workchat number access");
                        } else {
                            HashMap mapA0w = AnonymousClass001.A0w();
                            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
                            if (c51y4.A04.A08("android.permission.READ_PHONE_STATE")) {
                                SubscriptionInfo subscriptionInfoA006 = C51Y.A00(c51y4, i);
                                String number = subscriptionInfoA006 != null ? subscriptionInfoA006.getNumber() : null;
                                C56952gp c56952gp9 = c51y4.A02;
                                if (c56952gp9 == null || i != 0) {
                                    line1Number = null;
                                } else {
                                    try {
                                        line1Number = c56952gp9.A00.getLine1Number();
                                    } catch (SecurityException unused) {
                                        line1Number = null;
                                    }
                                }
                                if (AbstractC156487Vi.A00()) {
                                    try {
                                        throw AbstractC93744aC.A0i();
                                    } catch (IllegalAccessError | RuntimeException e10) {
                                        C18960nH.A0H("FbTelephonyManager", "Error attempting to get phone number from MediaTek API.", e10);
                                    }
                                }
                                strA01 = C53673QWf.A01(C51Y.A01(c51y4), "getLine1Number", i);
                                obj = null;
                                str3 = number;
                            } else {
                                obj = null;
                                strA01 = null;
                                line1Number = null;
                            }
                            mapA0w.put("android_subscription_manager", str3);
                            mapA0w.put("android_telephony_manager", line1Number);
                            mapA0w.put("mediatek", obj);
                            mapA0w.put("java_reflection", strA01);
                            Iterator itA10 = AnonymousClass001.A10(mapA0w);
                            while (itA10.hasNext()) {
                                AbstractC93764aE.A11(c2l6A0w2, itA10);
                            }
                        }
                        c2l6A0w.A0i(c2l6A0w2, "phone_number_by_library");
                    } catch (IllegalArgumentException e11) {
                        C18960nH.A0H("DeviceInfoHelper", "Error attempting to convert phone number Map to ObjectNode.", e11);
                    }
                }
                C51Y c51yA007 = A00(c0m4, c2l6A0w, "serial_number", ((C51Y) c0m4.get()).A08(i));
                C51Y.A03(c51yA007);
                if (c51yA007.A04.A08("android.permission.READ_PHONE_STATE")) {
                    if (AbstractC156487Vi.A00()) {
                        try {
                            throw AbstractC93744aC.A0i();
                        } catch (IllegalAccessError | RuntimeException e12) {
                            C18960nH.A0H("FbTelephonyManager", "Error attempting to get subscriber ID from MediaTek API.", e12);
                        }
                    }
                    C56952gp c56952gp10 = c51yA007.A02;
                    if (c56952gp10 == null || i != 0) {
                        strA012 = C53673QWf.A01(C51Y.A01(c51yA007), "getSubscriberId", i);
                    } else {
                        try {
                            strA012 = c56952gp10.A00.getSubscriberId();
                        } catch (SecurityException unused2) {
                            strA012 = null;
                        }
                    }
                } else {
                    strA012 = null;
                }
                c2l6A0w.A0r(AbstractC22351AkC.A00(750), strA012);
                c77173i9.A0h(c2l6A0w);
            }
            i++;
        } while (i < 2);
        c2r7.A09(c77173i9, "sim_info");
        C1D3 c1d3 = this.A05;
        HashMap mapA0w2 = AnonymousClass001.A0w();
        if (c1d3 != null) {
            mapA0w2.put(C18M.A00(43), Locale.getDefault());
            mapA0w2.put("app_locale", c1d3.A01());
        }
        C2R7.A03(c2r7, mapA0w2, false);
        Context context2 = this.A04;
        C24750yX.A0G(context2, 0);
        HashMap mapA0w3 = AnonymousClass001.A0w();
        mapA0w3.put("os_type", "Android");
        mapA0w3.put("os_ver", Build.VERSION.RELEASE);
        mapA0w3.put("os_sdk", Integer.valueOf(Build.VERSION.SDK_INT));
        mapA0w3.put("os_build", Build.ID);
        mapA0w3.put("device_type", Build.MODEL);
        mapA0w3.put("brand", Build.BRAND);
        mapA0w3.put("manufacturer", Build.MANUFACTURER);
        mapA0w3.put("year_class", Integer.valueOf(C063805w.A00(context2)));
        PackageManager packageManager = context2.getPackageManager();
        if (packageManager == null) {
            throw AnonymousClass001.A0O();
        }
        mapA0w3.put("ram_low_feature", Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.ram.low")));
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context2.getPackageName(), 0);
            C24750yX.A0C(applicationInfo);
            str2 = (applicationInfo.flags & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0 ? "sdcard" : "internal_storage";
        } catch (PackageManager.NameNotFoundException unused3) {
            str2 = XplatRemoteAsset.UNKNOWN;
        }
        mapA0w3.put("install_location", str2);
        mapA0w3.put("android_strongbox_available", Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.strongbox_keystore")));
        if (Build.VERSION.SDK_INT >= 31) {
            mapA0w3.put("android_tee_available", Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.hardware_keystore")));
        }
        C2R7.A03(c2r7, mapA0w3, false);
        c2r7.A0A(this.A06, "is_tablet");
        c2r7.A0E("pigeon_reserved_keyword_module", "device");
        return c2r7;
    }
}
