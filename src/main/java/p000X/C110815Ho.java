package p000X;

import android.text.TextUtils;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.5Ho */
/* loaded from: classes4.dex */
public final class C110815Ho {
    public static int A0A;
    public static final String A0B = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, Arrays.asList("use_for_fos", "use_for_login", "clear", "remove_keys", "next_cursor", "cooldown_on_success", "cooldown_on_failure", TraceFieldType.Uri, "transparency_content", "transparency_content_type", "carrier_name", "carrier_id", "consent_required", "transparency_design", "client_header_params", "headwind_program", "headwind_storage", "headwind_immediate", "headwind_action", "user_signal_required", "use_server_optin_state", "wifi_banner_config", "is_opted_out", "enabled_use_cases"));
    public final InterfaceC17960lN A00;
    public final C110785Hl A02;
    public final C110775Hk A03;
    public final C5Hb A04;
    public final C110705Hd A05;
    public final C110745Hh A06;
    public final C110835Hq A01 = new C110835Hq();
    public final Object A08 = new Object();
    public final HashSet A09 = new HashSet();
    public final C0M4 A07 = new C271818c(65663);

    public C110815Ho(InterfaceC17960lN interfaceC17960lN, C110785Hl c110785Hl, C110775Hk c110775Hk, C5Hb c5Hb, C110705Hd c110705Hd, C110745Hh c110745Hh) {
        this.A02 = c110785Hl;
        this.A04 = c5Hb;
        this.A00 = interfaceC17960lN;
        this.A03 = c110775Hk;
        this.A05 = c110705Hd;
        this.A06 = c110745Hh;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0040 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(C110815Ho c110815Ho) {
        boolean z;
        boolean z2;
        String str;
        int i;
        boolean z3;
        C110705Hd c110705Hd = c110815Ho.A05;
        if (((C57422hk) c110705Hd.A0B.get()).A02().equals("wifi")) {
            if (c110705Hd.A00() || !C18P.A1Q(98823)) {
                z3 = true;
                if (!z3) {
                    return "disabled_on_wifi";
                }
            } else {
                z3 = false;
                if (C18N.A0Q(c110705Hd.A02).Ac7(C18N.A0T(C18O.A0N().A01), false)) {
                }
                if (!z3) {
                }
            }
        }
        if (AbstractC93754aD.A1W(c110705Hd.A05)) {
            if (AbstractC93734aB.A0t(c110705Hd.A08).A05("enable_logged_in_headers")) {
                return null;
            }
            return "user_logged_in_and_feature_not_enabled";
        }
        C40920JXz c40920JXz = (C40920JXz) c110705Hd.A03.get();
        C0M4 c0m4 = c110705Hd.A0A;
        C110795Hm c110795HmA00 = C110765Hj.A00(c0m4);
        synchronized (c110795HmA00) {
            z = c110795HmA00.A0G;
        }
        C110795Hm c110795HmA002 = C110765Hj.A00(c0m4);
        synchronized (c110795HmA002) {
            z2 = c110795HmA002.A0H;
        }
        C110795Hm c110795HmA003 = C110765Hj.A00(c0m4);
        synchronized (c110795HmA003) {
            str = c110795HmA003.A07;
        }
        if (str == null) {
            str = "";
        }
        C110795Hm c110795HmA004 = C110765Hj.A00(c0m4);
        synchronized (c110795HmA004) {
            i = c110795HmA004.A01;
        }
        ((C110765Hj) c0m4.get()).A03();
        return c40920JXz.A00(str, i, ((C110765Hj) c0m4.get()).A01(), z, z2);
    }

    public static void A01(C110815Ho c110815Ho) {
        HashSet hashSetA0y;
        HashSet hashSet = c110815Ho.A09;
        synchronized (hashSet) {
            hashSetA0y = C18N.A0y(hashSet);
        }
        Iterator it = hashSetA0y.iterator();
        while (it.hasNext()) {
            ((C47990Mrf) it.next()).A00.A00();
        }
    }

    public static void A02(C110815Ho c110815Ho) {
        HashSet hashSetA0y;
        HashSet hashSet = c110815Ho.A09;
        synchronized (hashSet) {
            hashSetA0y = C18N.A0y(hashSet);
        }
        Iterator it = hashSetA0y.iterator();
        while (it.hasNext()) {
            ((C47990Mrf) it.next()).A00.A00();
        }
    }

    public static void A03(C110815Ho c110815Ho) {
        C0M4 c0m4 = c110815Ho.A07;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        C28051Cd c28051Cd = C5K7.A00;
        String strBGI = fbSharedPreferences.BGI(c28051Cd, "");
        C48c c48cEdit = ((FbSharedPreferences) c0m4.get()).edit();
        c48cEdit.CkF(c28051Cd, "");
        c48cEdit.commit();
        C48c c48cEdit2 = ((FbSharedPreferences) c0m4.get()).edit();
        c48cEdit2.CkF(C5K7.A01, strBGI);
        c48cEdit2.commit();
    }

    public static void A04(C110815Ho c110815Ho, String str, String str2) {
        String str3;
        C110705Hd c110705Hd = c110815Ho.A05;
        boolean zA06 = ((C4BJ) c110705Hd.A05.get()).BYw() ? ((C40691qE) c110705Hd.A08.get()).A06("enable_logged_in_headers") : true;
        C110775Hk c110775Hk = c110815Ho.A03;
        C110725Hf c110725Hf = c110775Hk.A00;
        if (!zA06) {
            Integer num = C0RG.A01;
            Integer num2 = C0RG.A00;
            c110725Hf.A01(num, str2, "not_allowed");
            C110715He c110715He = c110775Hk.A01;
            c110715He.A04("config_fetch_not_allowed");
            c110715He.A00(num2);
            A03(c110815Ho);
            return;
        }
        c110725Hf.A01(C0RG.A0C, str2, str);
        c110775Hk.A01.A04("config_fetch_started");
        synchronized (c110815Ho.A08) {
            C58916Tew c58916Tew = new C58916Tew(c110815Ho, str2);
            C110835Hq c110835Hq = c110815Ho.A01;
            c110835Hq.A01 = c58916Tew;
            c110835Hq.A00 = c110815Ho.A00.now();
            C110745Hh c110745Hh = c110815Ho.A06;
            String strA03 = ((C30851Pw) c110705Hd.A07.get()).A03();
            C110795Hm c110795Hm = c110815Ho.A02.A01;
            synchronized (c110795Hm) {
                str3 = c110795Hm.A08;
            }
            String strA02 = ((C57422hk) c110705Hd.A0B.get()).A02();
            String str4 = A0B;
            boolean zA00 = c110705Hd.A00();
            AbstractC93764aE.A0g();
            boolean zA01 = ((C97454hG) c110705Hd.A04.get()).A01();
            C0M4 c0m4 = c110705Hd.A02;
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
            c110745Hh.A01(c58916Tew, strA03, str3, strA02, str4, str, TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, AbstractC41983JtE.A00(C18N.A0I(c110705Hd.A01), C18N.A0Q(c0m4), JK7.A01)), str2, zA00, zA01, !AbstractC41983JtE.A00(C18N.A0I(r2), fbSharedPreferencesA0Q, JK7.A02).isEmpty(), C18N.A1W(C18N.A0Q(c0m4), JK7.A0A));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C110815Ho c110815Ho) {
        boolean z;
        synchronized (c110815Ho.A08) {
            C110835Hq c110835Hq = c110815Ho.A01;
            if (c110835Hq.A01 != null) {
                z = c110815Ho.A00.now() - c110835Hq.A00 < 120000;
            }
        }
        return z;
    }

    public void A06(String str) {
        String strA0e = C18O.A0e();
        C48c c48cA0V = C18P.A0V(this.A07);
        c48cA0V.CkF(C5K7.A00, strA0e);
        c48cA0V.commit();
        C110775Hk c110775Hk = this.A03;
        String strA0Z = AbstractC10760Rg.A0Z("force:", str);
        C110725Hf c110725Hf = c110775Hk.A00;
        Integer num = C0RG.A00;
        c110725Hf.A01(num, strA0e, strA0Z);
        C110715He c110715He = c110775Hk.A01;
        c110715He.A02(num);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("trigger_reason", strA0Z);
        c110715He.A05("trigger_reason", mapA0w);
        C110705Hd c110705Hd = this.A05;
        if (C02P.A0Q != c110705Hd.A00 || !C18N.A1X(C18N.A0N(c110705Hd.A06), 18299906460492137L)) {
            A04(this, str, strA0e);
            return;
        }
        c110725Hf.A01(C0RG.A01, strA0e, "disabled");
        c110715He.A04("headers_disabled");
        c110715He.A00(num);
        A03(this);
    }
}
